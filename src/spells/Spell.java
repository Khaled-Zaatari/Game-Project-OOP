package spells;

public abstract class Spell {
	protected String name;

	public Spell(String name) {
		this.name = name;
	}

	public String getName() {
		return this.name;
	}

	public abstract void applyTo(Bewitchable target);
}