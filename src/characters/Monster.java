package characters;

public class Monster extends GameCharacter {
	private int damage;

	public Monster(String name, int healthPoints, int damage) {
		super(name, healthPoints);
		this.damage = damage;
	}

	public int getDamage() {
		return this.damage;
	}

	@Override 
	public void attack(GameCharacter c) {
		System.out.println(this.getName() + " attacks " + c.getName() + " for " + this.damage + " damage.");
		c.takeDamage(this.damage);
	}
}