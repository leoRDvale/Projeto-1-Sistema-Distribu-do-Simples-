import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class Node {

    private int nodeId;
    private int port;
    private List<Integer> otherPorts;

    public Node(int nodeId, int port, List<Integer> otherPorts) {
        this.nodeId = nodeId;
        this.port = port;
        this.otherPorts = otherPorts;
    }

    public void start() throws IOException {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        executor.submit(this::startServer);

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Enviar mensagem síncrona");
            System.out.println("2 - Enviar mensagem assíncrona");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: sendMessage(true); break;
                case 2: sendMessage(false); break;
                case 0: System.exit(0);
            }
        }
    }

    private void startServer() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Nó " + nodeId + " escutando na porta " + port);
            while (true) {
                Socket client = serverSocket.accept();
                new Thread(() -> handleClient(client)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleClient(Socket client) {
        try (ObjectInputStream in = new ObjectInputStream(client.getInputStream());
             ObjectOutputStream out = new ObjectOutputStream(client.getOutputStream())) {
            Message msg = (Message) in.readObject();
            System.out.println("Recebido de porta " + client.getPort() + ": " + msg);
            
            if (msg.getType() == Message.Type.SYNC) {
                out.writeObject("ACK");
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void sendMessage(boolean sync) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite sua mensagem: ");
        String text = scanner.nextLine();

        for (int targetPort : otherPorts) {
            if (sync) {
                sendMessageSync(targetPort, new Message(Message.Type.SYNC, text));
            } else {
                sendMessageAsync(targetPort, new Message(Message.Type.ASYNC, text));
            }
        }
    }

    private void sendMessageSync(int targetPort, Message msg) {
        try (Socket socket = new Socket("localhost", targetPort);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {
            out.writeObject(msg);
            
            if (msg.getType() == Message.Type.SYNC) {
                String ack = (String) in.readObject();
                System.out.println("Mensagem síncrona confirmada para porta " + targetPort + " (" + ack + ")");
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao enviar mensagem para porta " + targetPort);
        }
    }

    private void sendMessageAsync(int targetPort, Message msg) {
        new Thread(() -> sendMessageSync(targetPort, msg)).start();
        System.out.println("Mensagem assíncrona enviada para porta " + targetPort);
    }

    public static void main(String[] args) throws IOException {
        if (args.length < 2) {
            System.out.println("Uso: java Node <nodeId> <porta> [outras portas]");
            System.exit(0);
        }

        int nodeId = Integer.parseInt(args[0]);
        int port = Integer.parseInt(args[1]);
        List<Integer> otherPorts = new ArrayList<>();
        for (int i = 2; i < args.length; i++) {
            otherPorts.add(Integer.parseInt(args[i]));
        }

        Node node = new Node(nodeId, port, otherPorts);
        node.start();
    }
}
