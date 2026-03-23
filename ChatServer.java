import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

public class ChatServer extends UnicastRemoteObject implements ChatInterface {

    private List<ChatClientInterface> clients;

    protected ChatServer() throws RemoteException {
        super();
        clients = new ArrayList<>();
    }

    @Override
    public void registerClient(ChatClientInterface client) throws RemoteException {
        clients.add(client);
        System.out.println("New client connected.");
    }

    @Override
    public void sendMessage(String message) throws RemoteException {
        System.out.println("Broadcasting: " + message);

        for (ChatClientInterface client : clients) {
            client.receiveMessage(message);
        }
    }

    public static void main(String[] args) {
        try {

            ChatServer server = new ChatServer();

            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("ChatService", server);

            System.out.println("Server ready...");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}