package tp.threads.parking;

import java.util.Random;

public class CarPark {

	private final int maxCapacity;
	private int capacity;
	private int carsInside;

	public CarPark(int capacity) {
		this.maxCapacity = capacity;
		this.capacity = capacity;
		this.carsInside = 0;
	}

	public synchronized void arrive() {
		System.out.println(Thread.currentThread().getName() + " arrive");

		while (capacity == 0) {
			System.out.println(Thread.currentThread().getName() + " attend...");
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return;
			}
		}

		capacity--;
		carsInside++;
		System.out.println(Thread.currentThread().getName() + " entre dans le parking [places libres = " + capacity
				+ ", voitures dedans = " + carsInside + "/" + maxCapacity + "]");
	}

	public synchronized void depart() {
		System.out.println(Thread.currentThread().getName() + " repart");
		capacity++;
		carsInside--;
		System.out.println("Une place s'est libérée [places libres = " + capacity + ", voitures dedans = " + carsInside
				+ "/" + maxCapacity + "]");
		notifyAll();
	}

	public static void main(String[] args) {
		CarPark carpark = new CarPark(4);
		Random r = new Random();

		for (int i = 0; i < 100; i++) {
			try {
				Thread.sleep(r.nextInt(5) * 1000);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return;
			}
			new Thread(new Cars("voiture" + i, carpark)).start();
		}
	}
}