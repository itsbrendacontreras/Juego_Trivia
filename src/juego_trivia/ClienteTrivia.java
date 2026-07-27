package juego_trivia;

import java.io.*;
import java.net.*;

public class ClienteTrivia {

    public static void main(String[] args) throws IOException {

        Socket socket = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true);

        BufferedReader teclado = new BufferedReader(
                new InputStreamReader(System.in));

        System.out.print("Ingrese su nombre: ");

        String nombre = teclado.readLine();

        out.println(nombre);

        System.out.println(in.readLine());

        for (int i = 0; i < 5; i++) {

            System.out.println();
            System.out.println(in.readLine());
            System.out.println(in.readLine());
            System.out.println(in.readLine());
            System.out.println(in.readLine());
            System.out.println(in.readLine());

            System.out.print("Respuesta: ");

            String respuesta = teclado.readLine();

            out.println(respuesta);

            System.out.println(in.readLine());

        }

        System.out.println(in.readLine());

        System.out.println(in.readLine());

        socket.close();

    }

}