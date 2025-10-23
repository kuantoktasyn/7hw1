import java.util.*;

interface Mediator {
    void sendMessage(String message, User user);
    void registerUser(User user);
}

class ChatRoom implements Mediator {
    private List<User> users = new ArrayList<>();

    public void registerUser(User user) {
        users.add(user);
        user.setMediator(this);
        System.out.println("[System] " + user.getName() + " присоединился к чату.");
    }

    public void sendMessage(String message, User sender) {
        for (User u : users) {
            if (u != sender) {
                u.receive(message, sender);
            }
        }
    }
}

abstract class User {
    protected Mediator mediator;
    protected String name;

    public User(String name) {
        this.name = name;
    }

    public void setMediator(Mediator mediator) {
        this.mediator = mediator;
    }

    public String getName() {
        return name;
    }

    public abstract void send(String message);
    public abstract void receive(String message, User sender);
}

class ChatUser extends User {
    public ChatUser(String name) {
        super(name);
    }

    public void send(String message) {
        if (mediator == null) {
            System.out.println(name + " не в чате!");
            return;
        }
        System.out.println(name + " отправляет: " + message);
        mediator.sendMessage(message, this);
    }

    public void receive(String message, User sender) {
        System.out.println(name + " получает от " + sender.getName() + ": " + message);
    }
}

public class MediatorPatternDemo {
    public static void main(String[] args) {
        ChatRoom chat = new ChatRoom();

        User alice = new ChatUser("Алиса");
        User bob = new ChatUser("Боб");
        User charlie = new ChatUser("Чарли");

        chat.registerUser(alice);
        chat.registerUser(bob);
        chat.registerUser(charlie);

        alice.send("Привет всем!");
        bob.send("Привет, Алиса!");
    }
}
