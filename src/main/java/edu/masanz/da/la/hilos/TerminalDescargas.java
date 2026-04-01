package edu.masanz.da.la.hilos;


import java.util.Scanner;

public class TerminalDescargas {

    private static int num = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("command> ");
            String cmd = sc.nextLine();

            if (cmd.equals("down")) {

                num++;

                Thread t = new Thread(() -> {
                    int n = num;
                    for (int i = 1; i <= 5; i++) {
                        System.out.println("Downloading " + n + "... " + (i * 20) + "%");
                        try {
                            Thread.sleep(2000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    System.out.println("Descarga " + n + " completada");
                });

                t.start();
            }

            if (cmd.equals("salir"))
                break;
        }
    }


}