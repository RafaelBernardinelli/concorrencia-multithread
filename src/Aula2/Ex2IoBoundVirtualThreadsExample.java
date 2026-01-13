package Aula2;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

public class Ex2IoBoundVirtualThreadsExample {
    public static void main(String[] args) {
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()){
            var ini = System.currentTimeMillis();
            System.out.println("Ini: " + ini);
            IntStream.range(0, 10_000).forEach(i -> {

                executor.submit(() -> {
                    try {
                        System.out.println("Iniciando tarefa I/O-bound " + i + " em " + Thread.currentThread());
                        Thread.sleep(1000);
                        System.out.println("Tarefa I/O-bound " + i + " concluída.");
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });

            });
            var fim = System.currentTimeMillis();
            System.out.println("Fim: " + fim);
            System.out.println("Total: " + (fim - ini));

        }
    }
}