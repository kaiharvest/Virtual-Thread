package belajar.vusual.thread;

import java.time.Duration;

public class PlatformThreadApp {
    public static void main(String[] args) {

        //

        for (int i = 0; i < 100; i++) {
            Thread thread = Thread.ofPlatform().name("indra-" + i).daemon(false).unstarted(() -> {
                try {
                    Thread.sleep(Duration.ofSeconds(2));
                    System.out.println("Hello " + Thread.currentThread() + "!");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });

            thread.start();
        }

    }
}
