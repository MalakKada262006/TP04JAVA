package tp.threads.runnable;

public class TestAlphabetRunnable {

	public static void main(String[] args) {
		Runnable task1 = new AlphabetRunnable(true, 10);
		Runnable task2 = new AlphabetRunnable(true, 10);
		Runnable task3 = new AlphabetRunnable(true, 10);

		Thread t1 = new Thread(task1, "Alpha1");
		Thread t2 = new Thread(task2, "Alpha2");
		Thread t3 = new Thread(task3, "Alpha3");

		t1.start();
		t2.start();
		t3.start();
	}
}