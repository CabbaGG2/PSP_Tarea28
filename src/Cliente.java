import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {
        InetSocketAddress dir = new InetSocketAddress("localhost", 7080);

        try {
            Socket socket = new Socket();
            socket.connect(dir);

            Scanner sc = new Scanner(System.in);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            System.out.println("Conectando al servidor...");
            System.out.println("Escribe un mensaje o 'adios' para cerrar la comunicación...");

            while (true) {
                String mensaje = sc.nextLine();
                System.out.print("-> ");

                out.println(mensaje);

                if (mensaje.equalsIgnoreCase("adios")) {
                    System.out.println("Desconectando al servidor...");
                    break;
                }

                String respuesta = in.readLine();
                System.out.println(respuesta);
            }

            socket.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}