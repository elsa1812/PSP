package Tema2.ejercicios._02Tarea;

public class T2Cuenta {
    static final int CAJEROS = 4;
    static final int INGRESOS = 100_000;

    static class Cuenta {
        private int saldo = 0;

        //TODO 5 -->Añadir synchronized
        public synchronized void ingresar(int cantidad) {
            int actual = saldo;
            Thread.yield();

            saldo = actual + cantidad;
        }

        public synchronized int getSaldo() {
            return saldo;
        }
    }

    static class Cajero implements Runnable {
        private final Cuenta cuenta;

        Cajero(Cuenta cuenta) {
            this.cuenta = cuenta;
        }

        @Override
        public void run() {
            for (int i = 0; i < INGRESOS; i++) {
                cuenta.ingresar(1);
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        for (int prueba = 1; prueba <= 3; prueba++) {
            Cuenta cuenta = new Cuenta();
            Thread[] cajeros = new Thread[CAJEROS];
            for (int i = 0; i < CAJEROS; i++) {
                //TODO 1
                cajeros[i] = new Thread(new Cajero(cuenta), "Cajero-" + (i + 1));
                //
                //TODO 2
                cajeros[i].start();
                //
            }
            for (int i = 0; i < CAJEROS; i++) {
                //TODO 3
                cajeros[i].join();
                //
            }
            int esperado = CAJEROS * INGRESOS;
            int real = cuenta.getSaldo();
            System.out.print("Prueba " + prueba + ": saldo " + real + " (esperado " + esperado + ") -> ");
            //TODO 4
            if (real == esperado) {
                System.out.println("CORRECTO");
            } else {
                System.out.println("INCORRECTO: se han perdido " + (esperado - real) + " euros");
            }
            //
        }
    }
}