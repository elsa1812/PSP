package Tema2.ejercicios._03Tarea;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

public class T3Descargas {
    static final String[] FICHEROS = { "tema1.pdf", "tema2.pdf", "video.mp4",
            "fotos.zip", "musica.mp3", "apuntes.docx" };
    static final int[] MEGAS = { 2, 3, 8, 5, 4, 2 };
    static final int MS_POR_MEGA = 250;

    static AtomicInteger terminadas = new AtomicInteger(0);

    static class Descarga implements Callable<Integer> {
        private final String fichero;
        private final int megas;

        Descarga(String fichero, int megas) {
            this.fichero = fichero;
            this.megas = megas;
        }

        @Override
        public Integer call() throws InterruptedException {
            String hilo = Thread.currentThread().getName();
            System.out.println(" [" + hilo + "] empieza " + fichero + " (" +
                    megas + " MB)");
            Thread.sleep(megas * MS_POR_MEGA);
            System.out.println(" [" + hilo + "] termina " + fichero);
            //TODO EXTRA +1
            int n = terminadas.incrementAndGet();
            System.out.println("  (" + n + " de " + FICHEROS.length + " terminadas)");
            //
            return megas;
        }
    }

    static long descargarTodo(int numHilos) throws InterruptedException,
            ExecutionException {
        System.out.println("===== POOL DE " + numHilos + " HILO(S) =====");
        long inicio = System.currentTimeMillis();
        //TODO 1
        ExecutorService pool = Executors.newFixedThreadPool(numHilos);
        //
        List<Future<Integer>> resultados = new ArrayList<>();
        for (int i = 0; i < FICHEROS.length; i++) {
            //TODO 2
            resultados.add(pool.submit(new Descarga(FICHEROS[i], MEGAS[i])));
            //
        }

        int total = 0;
        for (Future<Integer> f : resultados) {
            //TODO 3
            total += f.get();
            //
        }
        //TODO 4
        pool.shutdown();
        //
        long tiempo = System.currentTimeMillis() - inicio;
        System.out.println("Descargados " + total + " MB en " + tiempo + "ms\n");
        return tiempo;
    }

    public static void main(String[] args) throws InterruptedException,
            ExecutionException {
        long t1 = descargarTodo(1);
        terminadas.set(0);
        long t3 = descargarTodo(3);
        //TODO 5
        System.out.printf("Con 3 hilos ha sido %.1f veces más rápido%n", (double) t1 / t3);
        //
    }
}
