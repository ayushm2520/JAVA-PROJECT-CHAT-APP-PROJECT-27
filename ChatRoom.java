public class ChatRoom {
    String roomName;
    Message[] messages;
    int count;

    public ChatRoom(String roomName, int size) {
        this.roomName = roomName;
        messages = new Message[size];
        count = 0;
    }

    public void sendMessage(User user, String text, String time) {
        messages[count] = new Message(user, text, time);
        count++;
    }

    public void displayChat() {
        System.out.println("\nChat Room: " + roomName);
        for (int i = 0; i < count; i++) {
            messages[i].displayMessage();
        }
    }
}
