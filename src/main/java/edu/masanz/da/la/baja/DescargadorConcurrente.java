package edu.masanz.da.la.baja;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class DescargadorConcurrente {

    // https://cvc.cervantes.es/literatura/lee/coleccion/pdf/quijote.pdf
    // https://www.brandonsanderson.com/wp-content/uploads/2020/02/warbreaker4.2.pdf

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce URLs para descargar (exit para salir)");

        while (true) {
            System.out.print("> ");
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("exit") ||
                    input.equalsIgnoreCase("salir")) {
                System.out.println("Cerrando programa...");
                break;
            }

            if (input.isEmpty())
                continue;

            // Lambda -> Runnable
            Thread t = new Thread(() -> descargarArchivo(input));
            t.start();
        }
    }

    private static void descargarArchivo(String urlStr) {

        try {
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            int size = conn.getContentLength();

            String fileName = urlStr.substring(urlStr.lastIndexOf("/") + 1);
            if (fileName.isEmpty())
                fileName = "archivo_" + System.currentTimeMillis();

            InputStream in = conn.getInputStream();
            FileOutputStream out = new FileOutputStream(fileName);

            byte[] buffer = new byte[4096];
            int bytesRead;
            int totalRead = 0;

            int nextProgress = 0;

            System.out.println(fileName + " -> 0%");

            while ((bytesRead = in.read(buffer)) != -1) {

                out.write(buffer, 0, bytesRead);
                totalRead += bytesRead;

                if (size > 0) {
                    int percent = (int) ((totalRead * 100.0) / size);

                    if (percent >= nextProgress) {
                        System.out.println(fileName + " -> " + percent + "%");
                        nextProgress += 25;
                    }
                }
            }

            out.close();
            in.close();

            System.out.println(fileName + " -> 100% COMPLETADO");

        } catch (Exception e) {
            System.out.println("Error descargando " + urlStr);
            e.printStackTrace();
        }
    }
}