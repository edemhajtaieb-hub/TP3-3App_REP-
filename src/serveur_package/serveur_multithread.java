package serveur_package;
import java.io.*;
import java.net.*;
import java.util.concurrent.atomic.AtomicInteger;
import clientPackage.Objet;
public class serveur_multithread {
	    private static final int PORT = 1234;
	    private static AtomicInteger clientCounter = new AtomicInteger(0);
	    private static AtomicInteger c = new AtomicInteger(0);
	    public static void main(String[] args) {
	        try  {
	        	ServerSocket serverSocket = new ServerSocket(PORT);
	            System.out.println("Serveur démarré sur le port " + PORT);
	            while (true) {
	                Socket clientSocket = serverSocket.accept();
	                new ClientProcess(clientSocket, clientCounter.incrementAndGet()).start();}
	        } catch (IOException e) {System.err.println("Erreur du serveur: " + e.getMessage());}
	    }
	    private static class ClientProcess extends Thread {
	        private Socket clientSocket;
	        private int clientNumber;
	        public ClientProcess( Socket socket, int clientNumber) {
	            this.clientSocket = socket;
	            this.clientNumber = clientNumber;}
	        public void run() {
	            InetAddress clientAddress = clientSocket.getInetAddress();
	            System.out.println("Nouveau client connecté:\n" +
	                "  Adresse IP: " + clientAddress.getHostAddress() + "\n" +
	                "  Numéro d'ordre: Client n°" + clientNumber);
	            try {// envoi le message de bienvenue du serveur
	            	PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
	                out.println("Bienvenue ! Vous êtes le client n°" + clientNumber);
	                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
	                ObjectInputStream ois = new ObjectInputStream(clientSocket.getInputStream());
	                ObjectOutputStream oos = new ObjectOutputStream( clientSocket.getOutputStream());
	                Objet op = (Objet) ois.readObject();
	                System.out.println("Objet reçu : " + op.getOp1() + " " + op.getOperateur() + " " + op.getOp2());
	                double result = 0;
	                switch (op.getOperateur()) {
	                    case "+": result = op.getOp1() + op.getOp2(); break;
	                    case "-": result = op.getOp1() - op.getOp2(); break;
	                    case "*": result = op.getOp1() * op.getOp2(); break;
	                    case "/": result = op.getOp2() != 0 ? op.getOp1() / op.getOp2() : Double.NaN; break;
	                    default: System.out.println("Opérateur invalide !");
	                }
	                oos.writeObject("Résultat = " + result);
	                System.out.println("Résultat envoyé : " + result);
	                int totalOps =c.incrementAndGet();
	                System.out.println("Nombre total d’opérations traitées : " + totalOps);}
	            catch (IOException e) {System.err.println("Erreur avec le client " + clientNumber + ": " +
	                e.getMessage());} 
	            catch (ClassNotFoundException e) {
					e.printStackTrace();
				} 
	            finally {
	                try {
	                clientSocket.close();
	                } catch (IOException e) { System.err.println("Erreur fermeture socket: " + e.getMessage());}
	                System.out.println("Client n°" + clientNumber + " déconnecté.");}}} }



