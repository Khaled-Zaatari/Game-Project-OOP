public class Monster extends GameCharacter {
	private int damage;

	public Monster(String name, int healthPoints, int damage) {
		throw new UnsupportedOperationException();
	}

	public int getDamage() {
		return this.damage;
	}

	public void attack(GameCharacter c) {
		throw new UnsupportedOperationException();
	}

	public void applySpell(Spell s) {
		throw new UnsupportedOperationException();
	}
}