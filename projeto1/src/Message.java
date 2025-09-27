import java.io.Serializable;

public class Message implements Serializable {
    public enum Type { SYNC, ASYNC }

    private Type type;
    private String content;

    public Message(Type type, String content) {
        this.type = type;
        this.content = content;
    }

    public Type getType() { return type; }
    public String getContent() { return content; }

    @Override
    public String toString() {
        return "Message{" + "type=" + type + ", content='" + content + '\'' + '}';
    }
}
