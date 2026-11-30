package tp.threads.runnable;

public class AlphabetRunnable implements Runnable {

    private final boolean showThreadName;
    private final long delayMs;

    public AlphabetRunnable() {
        this(false, 10);
    }

    public AlphabetRunnable(boolean showThreadName, long delayMs) {
        this.showThreadName = showThreadName;
        this.delayMs = delayMs;
    }

    @Override
    public void run() {
        for (char a = 'A'; a <= 'Z'; a++) {
            if (showThreadName) {
                System.out.print(Thread.currentThread().getName() + ":" + a + " ");
            } else {
                System.out.print(a);
            }

            try {
                Thread.sleep(delayMs);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println();
    }
}