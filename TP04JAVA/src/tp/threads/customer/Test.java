package tp.threads.customer;

public class Test {
	public static void main(String[] args) {
		final Customer c = new Customer();

		Thread tWithdraw = new Thread(() -> c.withdraw(15000), "WithdrawThread");
		Thread tDeposit = new Thread(() -> c.deposit(10000), "DepositThread");

		tWithdraw.start();
		tDeposit.start();
	}
}
