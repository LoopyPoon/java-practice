package com.iholin.patterns.singleton;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DatabasePoolTest {

    public static void main(String[] args) throws InterruptedException {
        int numberOfThreads = 100;

        // Создаем пул потоков
        ExecutorService executorService = Executors.newFixedThreadPool(numberOfThreads);

        // Стартовый замок: удерживает потоки, пока все 100 не будут готовы
        CountDownLatch startLatch = new CountDownLatch(1);

        // Финишный замок: ждет, пока все 100 потоков завершат работу
        CountDownLatch finishLatch = new CountDownLatch(numberOfThreads);

        // Коллекция для хранения хэш-кодов полученных объектов (синхронизированная)
        Set<Integer> hashCodes = Collections.synchronizedSet(new HashSet<>());

        for (int i = 0; i < numberOfThreads; i++) {
            executorService.submit(() -> {
                try {
                    // Каждый поток встает в очередь и ждет сигнала "старт"
                    startLatch.await();

                    // Одновременный вызов синглтона всеми потоками
                    DatabasePool pool = DatabasePool.getInstance();

                    // Сохраняем хэш-код объекта
                    hashCodes.add(pool.hashCode());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    // Поток завершил работу
                    finishLatch.countDown();
                }
            });
        }

        System.out.println("Готовим потоки к одновременному запуску...");
        Thread.sleep(500); // Даем время потокам инициализироваться

        // Даем команду "СТАРТ!" всем потокам одновременно
        startLatch.countDown();

        // Ждем, пока все потоки отработают
        finishLatch.await();

        // Завершаем работу пула потоков
        executorService.shutdown();

        // Проверяем результаты
        System.out.println("\n--- РЕЗУЛЬТАТЫ ТЕСТА ---");
        System.out.println("Количество созданных уникальных объектов: " + hashCodes.size());

        if (hashCodes.size() == 1) {
            System.out.println("УСПЕХ: Синглтон работает корректно в многопоточной среде!");
        } else {
            System.out.println("ОШИБКА: Паттерн сломан! Создано несколько разных объектов!");
        }
    }
}