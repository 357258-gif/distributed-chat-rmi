import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.Scanner;

public class ChatClient extends UnicastRemoteObject implements ChatClientInterface {

    protected ChatClient() throws Exception {
        super();
    }

    @Override
    public void receiveMessage(String message) {
        System.out.println(message);
    }

    public static void main(String[] args) {
        try {

            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            ChatInterface server = (ChatInterface) registry.lookup("ChatService");

            ChatClient client = new ChatClient();

            // registration
            server.registerClient(client);

            Scanner scanner = new Scanner(System.in);

            System.out.println("Enter your username:");
            String username = scanner.nextLine();

            while (true) {

    System.out.println("Type your message:");
    String message = scanner.nextLine();

    if (message.equalsIgnoreCase("exit")) {
        break;
    }

    server.sendMessage(username + ": " + message);
}

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
