package tp.threads.customer;

class Customer {
	private int amount = 10000;

	public synchronized void withdraw(int amount) {
		System.out.println(Thread.currentThread().getName() + " : going to withdraw " + amount + "...");

		while (this.amount < amount) {
			System.out.println(
					Thread.currentThread().getName() + " : Less balance (" + this.amount + "); waiting for deposit...");
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return;
			}
		}

		this.amount -= amount;
		System.out.println(Thread.currentThread().getName() + " : withdraw completed... (solde = " + this.amount + ")");
	}

	public synchronized void deposit(int amount) {
		System.out.println(Thread.currentThread().getName() + " : going to deposit " + amount + "...");
		this.amount += amount;
		System.out.println(Thread.currentThread().getName() + " : deposit completed... (solde = " + this.amount + ")");
		notifyAll();
	}
}

