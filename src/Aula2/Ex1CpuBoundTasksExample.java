package Aula2;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Ex1CpuBoundTasksExample {
    public static void main(String[] args) {
        int coreCount = Runtime.getRuntime().availableProcessors() - 4;
        System.out.println(coreCount);

        try (ExecutorService executor = Executors.newFixedThreadPool(coreCount)){
            for (int i = 0; i < coreCount * 4; i++) {
                final int taskNumber = i;

                executor.submit(() -> {
                    System.out.println("Iniciando tarefa CPU-bound " + taskNumber + " em " + Thread.currentThread().getName());
                    long result = performIntensiveCalculation();
                    System.out.println("Tarefa " + taskNumber + " concluida com resultado " + result + " em " + Thread.currentThread().getName());
                });
            }

        }
    }

    private static long performIntensiveCalculation() {
        long sum = 0;
        for (int i = 0; i < 1_000_000_000; i++) {
            sum += i;
        }

        return sum;
    }
}