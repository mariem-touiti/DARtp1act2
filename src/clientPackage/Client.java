package clientPackage;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {
        try {
            System.out.println("Je suis un client pas encore connecté…");
            Socket socket = new Socket("localhost", 1234);
            System.out.println("je suis un client connecté");

            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            DataInputStream in = new DataInputStream(socket.getInputStream());
            Scanner clavier = new Scanner(System.in);

            while (true) {
                // a) le client tape un entier x
                System.out.print("Donner un entier x (0 pour quitter) : ");
                int x = clavier.nextInt();

                // b) envoi de x au serveur
                out.writeInt(x);
                out.flush();

                // si x = 0 : arrêt
                if (x == 0) {
                    System.out.println("Fin de la communication.");
                    break;
                }

                // f) réception et affichage du résultat
                int resultat = in.readInt();
                System.out.println("Résultat reçu : " + x + " * 5 = " + resultat);
            }

            // Fermeture propre
            in.close();
            out.close();
            socket.close();
            clavier.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}