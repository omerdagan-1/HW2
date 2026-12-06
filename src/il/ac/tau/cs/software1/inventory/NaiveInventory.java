package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;
	private Collectible[] collectibles;
	private int storedCollect;

	public NaiveInventory() {
		collectibles  = new Collectible[INITIAL_CAPACITY];
		storedCollect = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		// Double the capacity when full, preserving collection order.
		if (storedCollect == collectibles.length) {
			Collectible[] tempArr = new Collectible[2 * collectibles.length];
			for (int i = 0; i < collectibles.length; i++) {
				tempArr[i] = collectibles[i];
			}
			collectibles = tempArr;
		}
		collectibles[storedCollect] = collectible;
		storedCollect += 1;
	}

	@Override
	public float getTotalWeight() {
		float weight = 0.f;
		// Only the first storedCollect entries contain collected items.
		for (int i = 0; i < storedCollect; i++) {
			weight += collectibles[i].getWeight();
		}
		return weight;
	}

	@Override
	public int getCurrentCount() {
		return storedCollect;
	}
	
	// Return the backing array itself, as required by the assignment.
	public Collectible[] getCollArr() {
		return collectibles;
	}
}
