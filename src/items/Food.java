package items;

import characters.Hero;

public class Food extends Item {
	private int healPoints;

	public Food(String name, String description, int volume, int healPoints) {
		super(name, description, volume);
		this.healPoints = healPoints;
	}

	public int getHealPoints() {
		return this.healPoints;
	}

	@Override 
	public boolean use(Hero h, Item target) {
		h.heal(this.healPoints);
		h.getBackpack().remove(this);
		System.out.println("You eat the " + this.getName() + " and heal " + this.healPoints + " HP.");
		return true;
	}
}