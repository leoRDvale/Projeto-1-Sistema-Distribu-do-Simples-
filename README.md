# Projeto-1-Sistema-Distribu-do-Simples-

# Sistema Distribuído de Troca de Mensagens em Java

Este projeto implementa um sistema distribuído básico de **troca de mensagens entre nós (processos)** utilizando **Java Sockets**. Ele serve como base para estudos de **comunicação síncrona e assíncrona**, fundamentos de **sistemas distribuídos** e **concorrência** entre processos.

---

## 📌 Objetivos

- Permitir a **comunicação entre dois ou mais nós** em rede.
- Implementar **envio de mensagens síncrono** (bloqueante) e **assíncrono** (não bloqueante).
- Demonstrar o uso de **sockets TCP** e **serialização de objetos** em Java.
- Criar uma base simples para expansão futura com coordenação, eleição de líder ou controle de acesso.

---

## 📁 Estrutura do Projeto

```bash
MessagingSystem/
├── Message.java     # Classe de mensagem (tipo + conteúdo)
├── Node.java        # Implementação do nó: servidor, cliente e menu
└── README.md        # Este arquivo


Tecnologias Utilizadas

Java 8+

java.net.Socket / ServerSocket

Threads (concorrência com Runnable)

Serialização (Serializable)

Execução via linha de comando

🛠️ Construção do Código
1. Message.java

Define o objeto de mensagem que será enviado entre os nós. Implementa Serializable para que a mensagem possa ser transmitida via socket.

public enum Type { SYNC, ASYNC }

private Type type;
private String content;


A mensagem pode ser do tipo:

SYNC: mensagem síncrona

ASYNC: mensagem assíncrona

2. Node.java

Cada nó executa as seguintes tarefas:

🖥️ Iniciar servidor (escuta de mensagens)
ServerSocket serverSocket = new ServerSocket(port);


O servidor aceita conexões em uma porta definida na inicialização.

Cada conexão recebida é tratada em uma nova Thread.

As mensagens são deserializadas e exibidas no console.

📤 Enviar mensagens

O envio pode ser síncrono (aguarda cada envio) ou assíncrono (envia em threads paralelas).

A escolha do modo é feita através de um menu interativo via terminal.

// Síncrono
sendMessageSync(targetPort, message);

// Assíncrono
new Thread(() -> sendMessageSync(targetPort, message)).start();

📋 Menu interativo (console)

O usuário pode:

Enviar mensagem síncrona

Enviar mensagem assíncrona

Encerrar

▶️ Como Compilar e Executar
1. Compile os arquivos Java
javac *.java

2. Execute dois ou mais nós

Cada nó deve ter:

Um ID numérico

Uma porta própria de escuta

A(s) porta(s) dos outros nós com os quais deseja se comunicar

Exemplo com dois nós:
# Terminal 1: Nó 1 escuta na porta 5000 e envia para 5001
java Node 1 5000 5001

# Terminal 2: Nó 2 escuta na porta 5001 e envia para 5000
java Node 2 5001 5000


📌 IMPORTANTE: Cada nó precisa conhecer as portas dos demais para que a comunicação funcione corretamente.

💬 Troca de Mensagens

Síncrono: o envio para cada nó ocorre sequencialmente, bloqueando o menu até a conclusão.

Assíncrono: cada envio é feito em uma thread separada, permitindo envio simultâneo sem bloqueio.

✅ Funcionalidades Implementadas

 Comunicação TCP entre nós

 Envio e recepção de objetos via sockets

 Serialização/deserialização de mensagens

 Menu interativo para testes

 Execução paralela com múltiplos nós

🧪 Testes
Cenário de Teste Básico

Inicie dois terminais.

Execute um nó em cada terminal com portas distintas e configuradas entre si.

Envie mensagens de um para o outro usando o menu.

Verifique que as mensagens aparecem no console do nó receptor.
