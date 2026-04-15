public class Main {
    public static void main(String[] args) {

        User u1 = new User("Alice");
        User u2 = new User("Bob");

        ChatRoom room = new ChatRoom("General", 10);

        room.sendMessage(u1, "Hello!", "10:00 AM");
        room.sendMessage(u2, "Hi!", "10:01 AM");

        room.displayChat();
    }
}