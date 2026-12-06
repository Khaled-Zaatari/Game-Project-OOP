package spells;

import characters.GameCharacter;

public class HealSpell extends Spell {
	private int amount;

	public HealSpell(String name, int amount) {
		super(name);
		this.amount = amount;
	}

	@Override 
	public void applyTo(Bewitchable target) {
		if (target instanceof GameCharacter){
			GameCharacter c = (GameCharacter) target;
			c.heal(this.amount);
			System.out.println(c.getName() + " recovers " + this.amount + " HP (" + c.getHealthPoints() + " HP).");
		}
	}
}