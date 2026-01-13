package Aula2;

import java.time.LocalTime;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Ex3ScheduledTasksExample {
    public static void main(String[] args) {
        try (ScheduledExecutorService executor = Executors.newScheduledThreadPool(2)){
            //Tarefa 1: Executar uma vez após um atraso de 3 segundos

            executor.schedule(() -> {
                System.out.println("Tarefa de execução única executada ás " + LocalTime.now());
            }, 3, TimeUnit.SECONDS);

            //Tarefa 2: Executar a cada 5 segundos, com um atraso inicial  de 1 segundo.
            //scheduleAtFixedRate inicia a proxima execução no tempo previsto,
            //mesmo que a execução anterior tenha atrasado.
            executor.scheduleAtFixedRate(() -> {
                System.out.println("Tarefa periódica (fixed rate) executada ás " + LocalTime.now());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, 1, 10, TimeUnit.SECONDS);

            //Tarefa 3: Executar com um atraso fixo de 5 segundos entrw o fim de uma execução e o inicio da proxima
            executor.scheduleWithFixedDelay(() -> {
                System.out.println("Tarefa periódica (fixed delay) executada ás " + LocalTime.now());
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, 1, 5, TimeUnit.SECONDS);

            Thread.sleep(20000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}