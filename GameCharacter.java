public abstract class GameCharacter implements Bewitchable {
	protected String name;
	protected int healthPoints;
	public Location unnamed_Location_;

	public GameCharacter(String name, int healthPoints) {
		throw new UnsupportedOperationException();
	}

	public String getName() {
		return this.name;
	}

	public int getHealthPoints() {
		return this.healthPoints;
	}

	public void setHealthPoints(int healthPoints) {
		this.healthPoints = healthPoints;
	}

	public void heal(int amount) {
		throw new UnsupportedOperationException();
	}

	public void takeDamage(int amount) {
		throw new UnsupportedOperationException();
	}

	public boolean isAlive() {
		throw new UnsupportedOperationException();
	}

	public abstract void attack(GameCharacter c);

	public void applySpell(Spell s) {
		throw new UnsupportedOperationException();
	}
}