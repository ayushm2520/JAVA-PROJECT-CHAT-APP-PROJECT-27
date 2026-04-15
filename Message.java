public class Message {
    User sender;
    String content;
    String timestamp;

    public Message(User sender, String content, String timestamp) {
        this.sender = sender;
        this.content = content;
        this.timestamp = timestamp;
    }

    public void displayMessage() {
        System.out.println("[" + timestamp + "] " + sender.username + ": " + content);
    }
}
