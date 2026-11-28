public class Hero extends GameCharacter {
	private Bag backpack;
	private Location location;
	private Set<String> commands;
	private int damage;
	public Game unnamed_Game_;
	public Bag unnamed_Bag_;
	public Location unnamed_Location_;

	public Hero(String name, int healthPoints, Bag backpack, Location location) {
		throw new UnsupportedOperationException();
	}

	public Bag getBackpack() {
		return this.backpack;
	}

	public Location getLocation() {
		return this.location;
	}

	public void setLocation(Location l) {
		this.location = l;
	}

	public void addCommand(String c) {
		throw new UnsupportedOperationException();
	}

	public void removeCommand(String c) {
		throw new UnsupportedOperationException();
	}

	public Set<String> getCommands() {
		return this.commands;
	}

	public boolean canDo(String c) {
		throw new UnsupportedOperationException();
	}

	public boolean go(String name) {
		throw new UnsupportedOperationException();
	}

	public boolean take(Item i) {
		throw new UnsupportedOperationException();
	}

	public void attack(GameCharacter c) {
		throw new UnsupportedOperationException();
	}

	public void applySpell(Spell s) {
		throw new UnsupportedOperationException();
	}
}