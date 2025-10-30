package clientPackage;
import java.io.*;
import java.net.*;
import java.util.Scanner;
public class client {
    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 1234;

    public static void main(String[] args) {
        try {
            Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            System.out.println("Connecté au serveur " + SERVER_ADDRESS + ":" + SERVER_PORT);
           // Afficher le message de bienvenue du serveur
            System.out.println("Serveur: " + in.readLine());
            Scanner sc = new Scanner(System.in);
            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
            System.out.print("Entrez le premier opérande : ");
            double op1 = sc.nextDouble();
            System.out.print("Entrez l’opérateur (+, -, *, /) : ");
            String operateur = sc.next();
            System.out.print("Entrez le deuxième opérande : ");
            double op2 = sc.nextDouble();
            Objet operation = new Objet(op1, operateur, op2);
            oos.writeObject(operation); // envoi de l’objet
            String response = (String) ois.readObject();
            System.out.println("Réponse du serveur : " + response);
        } catch (UnknownHostException e) {
            System.err.println("Hôte inconnu: " + SERVER_ADDRESS);
        } catch (IOException e) {
            System.err.println("Erreur I/O: " + e.getMessage());
        } catch (ClassNotFoundException e) {
        	e.printStackTrace();
        }
    }
}

