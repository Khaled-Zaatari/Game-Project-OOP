public class Food extends Item {
	private int healPoints;

	public Food(String name, String description, int volume, int healPoints) {
		throw new UnsupportedOperationException();
	}

	public int getHealPoints() {
		return this.healPoints;
	}

	public boolean use(Hero h, Item target) {
		throw new UnsupportedOperationException();
	}
}