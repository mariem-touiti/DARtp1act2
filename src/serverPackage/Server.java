package serverPackage;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(1234);
            System.out.println("Je suis un serveur en attente la connexion d'un client ");

            Socket socket = serverSocket.accept();
            System.out.println("un client est connecté");

            // DataInputStream / DataOutputStream : gèrent bien les entiers négatifs
            DataInputStream in = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            while (true) {
                // c) le serveur reçoit l'entier x
                int x = in.readInt();

                // si x = 0 : arrêt de la communication
                if (x == 0) {
                    System.out.println("Le client a envoyé 0 : fin de la communication.");
                    break;
                }

                // d) calcul du produit x * 5
                int resultat = x * 5;
                System.out.println("Reçu : " + x + "  ->  Résultat envoyé : " + resultat);

                // e) envoi du résultat au client
                out.writeInt(resultat);
                out.flush();
            }

            // Fermeture propre
            in.close();
            out.close();
            socket.close();
            serverSocket.close();
            System.out.println("Serveur arrêté.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}