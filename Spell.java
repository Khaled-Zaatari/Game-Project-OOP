public abstract class Spell {
	private String name;

	public Spell(String name) {
		throw new UnsupportedOperationException();
	}

	public String getName() {
		return this.name;
	}

	public abstract void applyTo(Bewitchable target);
}