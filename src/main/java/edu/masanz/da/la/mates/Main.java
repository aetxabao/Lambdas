package edu.masanz.da.la.mates;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        Restar restar = new Restar();

        Operacion dividir = new Operacion() {
            @Override
            public int aplicar(int a, int b) {
                if (b != 0) {
                    return a / b;
                } else {
                    return a < 0 ?  Integer.MIN_VALUE : Integer.MAX_VALUE;
                }
            }
        };

        Operacion sumar = (a, b) -> a + b;

        Operacion multiplicar = (a, b) -> a * b;

        int[] a = {1, -2, 4, 0, -3};
        int[] b = {5, -3, 2, 3, 0 };

        List<Operacion> ops = List.of(sumar, restar, multiplicar, dividir);

        for (Operacion op : ops) {
            System.out.println(op.getClass().getSimpleName()); // Atención a los nombres !!!
            for (int i = 0; i < a.length; i++) {
                for (int j = 0; j < b.length; j++) {
                    int res = op.aplicar(a[i], b[j]);
                    System.out.println(a[i] + " . " + b[j] + " = " + res);
                }
            }
        }


    }
}
