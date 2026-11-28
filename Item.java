public class Item implements Bewitchable {
	private String name;
	private String description;
	private int volume;
	public Location unnamed_Location_;
	public Bag unnamed_Bag_;

	public Item(String name, String description, int volume) {
		throw new UnsupportedOperationException();
	}

	public String getName() {
		return this.name;
	}

	public String getDescription() {
		return this.description;
	}

	public int getVolume() {
		return this.volume;
	}

	public boolean use(Hero h, Item target) {
		throw new UnsupportedOperationException();
	}

	public void applySpell(Spell s) {
		throw new UnsupportedOperationException();
	}

	public String toString() {
		throw new UnsupportedOperationException();
	}

	public void applySpell(Spell s) {
		throw new UnsupportedOperationException();
	}
}