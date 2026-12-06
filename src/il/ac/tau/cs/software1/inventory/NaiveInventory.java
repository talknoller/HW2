package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	Collectible[] collectibles = new Collectible[INITIAL_CAPACITY];
	int currentCount;
	public NaiveInventory() {
		currentCount = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (currentCount == collectibles.length) {
			Collectible[] newCollectibles = new Collectible[collectibles.length * 2];
			for (int i = 0; i < collectibles.length; i++) {
				newCollectibles[i] = collectibles[i];
			}
			collectibles = newCollectibles;
		}
		collectibles[currentCount] = collectible;
		currentCount++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0.f;
		for(Collectible collectible : collectibles) {
			if(collectible != null) {
				totalWeight += collectible.getWeight();
			}
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return currentCount;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return collectibles;
	}
}
