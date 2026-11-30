package tp.threads.runnable;

public class TwoTask implements Runnable {

	private final String message;

	public TwoTask(String message) {
		this.message = message;
	}

	@Override
	public void run() {
		for (int i = 1; i <= 5; i++) {
			String threadName = Thread.currentThread().getName();
			System.out.println(threadName + " : " + message + " (" + i + ")");
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return;
			}
		}
	}
}