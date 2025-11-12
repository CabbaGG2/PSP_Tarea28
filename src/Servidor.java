import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) throws IOException {
        InetSocketAddress dir =  new InetSocketAddress("localhost", 7080);

        ServerSocket servidor = new ServerSocket();
        try {
            servidor.bind(dir);
        } catch (IOException e) {
            System.out.println("Error intentando poner en marcha el servidor: " + e.getMessage());
        }
        System.out.println("Servidor multihilos esperando clientes...");

        while (true){
            Socket cliente = null;
            try {
                cliente = servidor.accept();
            } catch (IOException e) {
                System.out.println("Error intentando conectar al cliente: " + e.getMessage());
            }
            System.out.println("Cliente conectado!");
            if(cliente == null) {
                break;
            }
            GestorClientes hilo = new GestorClientes(cliente,"Hola");
            hilo.start();
        }

        try {
            servidor.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Servidor cerrado");
    }

}