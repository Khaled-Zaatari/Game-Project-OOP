package items;

public class Weapon extends Item {
	private int damage;

	public Weapon(String name, String description, int volume, int damage) {
		super(name, description, volume);
		this.damage = damage;
	}

	public int getDamage() {
		return this.damage;
	}
}