import java.util.concurrent.*;

public class Love {
    private static final String RESET = "\u001B[0m";
    private static final String YELLOW = "\u001B[33m";
    private static final String GREEN = "\u001B[32m";

    public static void main(String[] args) throws InterruptedException {
        System.out.println(GREEN + " Konsensya by IV OF SPADES" + RESET);
        Thread.sleep(1000);
        System.out.println();

        String[] lyrics = {
            "Kitain mo na ako, tapos na ba kayo, Diyos ko?",
            "(Tapos na ba kayo, Diyos ko? Tapos na ba kayo, Diyos ko?)",
            "Wala na bang natirang konsensiya tuwing natutukso?",
            "(Konsensiya tuwing natutukso)"
        };

        int[] delays = {0, 3, 6, 9};

        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        for (int i = 0; i < lyrics.length; i++) {
            int index = i;
            scheduler.schedule(() -> {
                String color = YELLOW;
                System.out.println(color + lyrics[index] + RESET);
            }, delays[i], TimeUnit.SECONDS);
        }

        scheduler.schedule(() -> {
            System.out.println(GREEN + "\nEnd of song. Thank you for listening!" + RESET);
            scheduler.shutdown();
        }, delays[delays.length - 1] + 3, TimeUnit.SECONDS);
    }
}
