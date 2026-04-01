package edu.masanz.da.la.chat;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Comandos {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<String, Runnable> comandos = new HashMap<>();

        comandos.put("hola", () -> System.out.println("Hola humano"));
        comandos.put("hora", () -> System.out.println(LocalTime.now()));
        comandos.put("log", () -> {
            try (FileWriter fw = new FileWriter("log.txt", true);
                 BufferedWriter bw = new BufferedWriter(fw)) {

                bw.write(LocalTime.now().toString() + "\n");

            } catch (IOException e) {
                System.err.println("Error al escribir en el archivo: " + e.getMessage());
            }
        });

        while (true) {
            System.out.print("comando> ");
            String cmd = sc.nextLine();

            if (cmd.equals("salir")){
                break;
            }

            Runnable r = comandos.get(cmd);
            if (r != null) {
                r.run();
            }

        }

        System.out.println("FIN");
    }

}
