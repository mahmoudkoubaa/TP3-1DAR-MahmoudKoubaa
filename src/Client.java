import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {

    public static void main(String[] args) {
        // Arguments : <host> <port>
        if (args.length < 2) {
            System.out.println("Usage: java Client <host> <port>");
            System.out.println("Exemple local : java Client localhost 1234");
            return;
        }

        String host = args[0];
        int port = Integer.parseInt(args[1]);

        // Option : montrer comment utiliser InetSocketAddress pour les tests en réseau local
        // Socket socket = new Socket();
        // socket.connect(new InetSocketAddress(host, port), 5000);

        try (Socket socket = new Socket(host, port);
            BufferedReader socketIn = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter socketOut = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader console = new BufferedReader(new InputStreamReader(System.in))) {

            System.out.println("Connexion au serveur " + socket.getRemoteSocketAddress() + " etablie.");

            // Affiche les 2 premières lignes envoyées par le serveur (welcome + instructions)
            for (int i = 0; i < 2; i++) {
                String serverLine = socketIn.readLine();
                if (serverLine == null) break;
                System.out.println(serverLine);
            }

            // Boucle de saisie utilisateur -> envoi au serveur
            String userInput;
            System.out.println("Saisissez du texte a envoyer au serveur (tapez 'exit' pour quitter) :");
            while ((userInput = console.readLine()) != null) {
                socketOut.println(userInput);
                if ("exit".equalsIgnoreCase(userInput.trim())) {
                    // Attendre la réponse d'au revoir puis sortir
                    String reply = socketIn.readLine();
                    if (reply != null) System.out.println(reply);
                    break;
                }
                // Lire et afficher la réponse du serveur
                String response = socketIn.readLine();
                if (response == null) break;
                System.out.println(response);
            }

            System.out.println("Client termine.");
        } catch (IOException e) {
            System.err.println("Erreur client : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
