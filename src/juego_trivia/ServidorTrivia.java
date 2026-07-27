package juego_trivia;

import java.io.*;
import java.net.*;
import java.util.*;

public class ServidorTrivia {

    static ArrayList<Pregunta> preguntas = new ArrayList<>();

    public static void main(String[] args) throws IOException {

        preguntas.add(new Pregunta(
                "Capital de Colombia",
                "A. Cali",
                "B. Bogota",
                "C. Medellin",
                "D. Cartagena",
                "B"));

        preguntas.add(new Pregunta(
                "8 x 7",
                "A. 54",
                "B. 56",
                "C. 64",
                "D. 48",
                "B"));

        preguntas.add(new Pregunta(
                "Lenguaje usado en este proyecto",
                "A. Python",
                "B. Java",
                "C. PHP",
                "D. C++",
                "B"));

        preguntas.add(new Pregunta(
                "Cuantos dias tiene una semana",
                "A. 5",
                "B. 6",
                "C. 7",
                "D. 8",
                "C"));

        preguntas.add(new Pregunta(
                "Color del cielo normalmente",
                "A. Azul",
                "B. Verde",
                "C. Rojo",
                "D. Negro",
                "A"));

        ServerSocket servidor = new ServerSocket(5000);

        System.out.println("Servidor iniciado en el puerto 5000");

        while (true) {

            Socket cliente = servidor.accept();

            System.out.println("Nuevo cliente conectado.");

            new Thread(() -> {

                try {

                    BufferedReader in = new BufferedReader(
                            new InputStreamReader(cliente.getInputStream()));

                    PrintWriter out = new PrintWriter(
                            cliente.getOutputStream(), true);

                    String nombre = in.readLine();

                    System.out.println("Jugador: " + nombre);

                    out.println("Bienvenido " + nombre);

                    int puntaje = 0;

                    for (Pregunta p : preguntas) {

                        out.println(p.getEnunciado());
                        out.println(p.getOpcionA());
                        out.println(p.getOpcionB());
                        out.println(p.getOpcionC());
                        out.println(p.getOpcionD());

                        String respuesta = in.readLine();

                        if (respuesta.equalsIgnoreCase(p.getRespuesta())) {

                            out.println("Correcto");

                            puntaje++;

                        } else {

                            out.println("Incorrecto. Respuesta correcta: "
                                    + p.getRespuesta());

                        }

                    }

                    out.println("FIN");

                    out.println("Puntaje: " + puntaje + " de " + preguntas.size());

                    System.out.println(nombre + " obtuvo "
                            + puntaje + " puntos.");

                    cliente.close();

                } catch (IOException e) {

                    e.printStackTrace();

                }

            }).start();

        }

    }

}