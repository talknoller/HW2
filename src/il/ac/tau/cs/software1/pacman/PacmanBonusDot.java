package il.ac.tau.cs.software1.pacman;

import il.ac.tau.cs.software1.components.*;

public class PacmanBonusDot extends PacmanBonus {

	public PacmanBonusDot(PacmanGridComponent initialPosition) {
		super(initialPosition);
		this.imageComponent = new ImageComponent("bonus-dot");
		this.bonusScore = 10;
	}

	float weight = 1.0f;
	float price = 12.0f;

	@Override
	public float getWeight() {
		return weight;
	}

	@Override
	public float getPrice() {
		return price;
	}
}
