package de.lubowiecki.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class SchedulerServiceTest {

    public static void main(String[] args) {

        // ThreadPool für sich wiederholende Aufgaben

        Server email = new Server("email");
        Server message = new Server("message");
    }
}

class Server {

    private ScheduledExecutorService service = new ScheduledThreadPoolExecutor(1);

    private final String name;

    public Server(String name) {
        this.name = name;
        service.scheduleAtFixedRate(() -> getData(), 0, 2, TimeUnit.SECONDS);
    }

    void getData() {
        System.out.println(name + ": Daten werden geholt...");
        System.out.println(name + ": Daten werden verarbeitet...");
    }
}