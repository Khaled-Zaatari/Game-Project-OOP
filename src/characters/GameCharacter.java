package characters;

import spells.Bewitchable;
import spells.Spell;

public abstract class GameCharacter implements Bewitchable {
	protected String name;
	protected int healthPoints;


	public GameCharacter(String name, int healthPoints) {
		this.name = name;
		this.healthPoints = healthPoints;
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
		healthPoints += amount;
	}

	public void takeDamage(int amount) {
		healthPoints -= amount;
		if (healthPoints < 0) {
			healthPoints = 0;
		}
	}

	public boolean isAlive() {
		return healthPoints > 0;
	}

	public abstract void attack(GameCharacter c);

	@Override 
	public void applySpell(Spell s) {
		s.applyTo(this);
	}
}