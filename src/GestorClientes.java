import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class GestorClientes extends Thread{

    private Socket socket;
    private String mensaje;

    public GestorClientes(Socket socket, String mensaje) {
        this.socket = socket;
        this.mensaje = mensaje;
    }

    @Override
    public void run() {
        try(BufferedReader lector = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter escritor = new PrintWriter(socket.getOutputStream(),true)){

            while ((mensaje = lector.readLine()) != null) {
                System.out.println("Cliente escribe: " + mensaje);

                if (mensaje.equals("adios")) {
                    System.out.println("cliente ha cerrado la conexión");
                    break;
                }

                escritor.println("ECO: " + mensaje);
            }

        } catch (IOException e) {
            System.out.println("Error intentando la conexión: " + e.getMessage());;
        } finally {
            try {
                socket.close();
                System.out.println("Cliente desconectado");
            } catch (IOException e) {
                System.out.println("Error cerrando la conexión del cliente: " + e.getMessage());
            }
        }
        System.out.println("Esperando nuevos clientes...");
    }
}
