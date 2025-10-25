import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {

    private final Socket socket;
    private final int clientNumber;

    public ClientHandler(Socket socket, int clientNumber) {
        this.socket = socket;
        this.clientNumber = clientNumber;
    }

    @Override
    public void run() {
        System.out.println("Handler démarré pour Client n " + clientNumber);
        try (
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        ) {
            // Envoi du message initial au client (numéro d'ordre)
            out.println("Vous etes le client numero : " + clientNumber);
            out.println("Tapez 'exit' pour fermer la connexion.");

            // Boucle de lecture : echo des lignes reçues
            String line;
            while ((line = in.readLine()) != null) {
                // Si le client envoie "exit", on termine
                if ("exit".equalsIgnoreCase(line.trim())) {
                    out.println("Au revoir, Client n " + clientNumber + ".");
                    break;
                }
                // Affiche cote serveur la commande reçue (utile pour debug)
                System.out.println("Reçu de Client n " + clientNumber + " : " + line);

                // Echo back au client
                out.println("Serveur (echo) : " + line);
            }
        } catch (IOException e) {
            System.err.println("Erreur avec Client n " + clientNumber + " : " + e.getMessage());
        } finally {
            try {
                System.out.println("Fermeture de la socket du Client n " + clientNumber);
                socket.close();
            } catch (IOException e) {
                System.err.println("Erreur lors de la fermeture de la socket : " + e.getMessage());
            }
        }
    }
}
