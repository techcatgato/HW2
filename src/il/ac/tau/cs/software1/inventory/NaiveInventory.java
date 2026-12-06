package il.ac.tau.cs.software1.inventory;

import java.util.Arrays;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;


	private Collectible[] items;
	private int actuallyStored;

	public NaiveInventory() {
		items = new Collectible[INITIAL_CAPACITY];
		actuallyStored = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		int currentCapacity = items.length;
		if (actuallyStored == currentCapacity) {
			items = Arrays.copyOf(items, currentCapacity * 2);
		}
		items[actuallyStored] = collectible;
		actuallyStored++;
	}

	@Override
	public float getTotalWeight() {
		float total = 0;
		for (int i = 0; i < actuallyStored; i++) {
			total += items[i].getWeight();
		}
		return total;
	}

	@Override
	public int getCurrentCount() {
		return actuallyStored;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return items;
	}
}
