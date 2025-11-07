import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClienteEco {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Socket socket = new Socket("localhost", 5000);
            System.out.println("Conectado al servidor.");

            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

            while (true) {
                System.out.print("Escribe mensaje: ");
                String texto = sc.nextLine();

                salida.println(texto);

                if (texto.equalsIgnoreCase("adios")) {
                    System.out.println("Cerrando cliente...");
                    break;
                }

                String respuesta = entrada.readLine();
                System.out.println("Servidor respondió: " + respuesta);
            }

            socket.close();
            sc.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
