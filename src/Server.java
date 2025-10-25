import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

public class Server {

    // Port d'écoute
    public static final int PORT = 1234;

    // Compteur atomique pour numéroter les clients (client n°1, n°2, ...)
    private static final AtomicInteger clientCounter = new AtomicInteger(0);

    public static void main(String[] args) {
        System.out.println("Serveur multi-thread demarre. En ecoute sur le port " + PORT + "...");
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                // Bloque jusqu'a connexion d'un client
                Socket clientSocket = serverSocket.accept();

                // Attribue un numero d'ordre au client
                int clientNumber = clientCounter.incrementAndGet();

                // Affiche les infos cote serveur : adresse IP et numero d'ordre
                System.out.println("Nouveau client connecte : " + clientSocket.getRemoteSocketAddress() +
                                ", Client n " + clientNumber);

                // Cree et démarre un thread pour gérer ce client
                ClientHandler handler = new ClientHandler(clientSocket, clientNumber);
                Thread t = new Thread(handler);
                t.start();
            }
        } catch (IOException e) {
            System.err.println("Erreur du serveur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
