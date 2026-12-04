import java.util.Set;
import java.util.HashSet;

public class Hero extends GameCharacter {
	private Bag backpack;
	private Location location;
	private Set<String> commands = new HashSet<String>();
	private int damage = 5;

	public Game unnamed_Game_;
	public Bag unnamed_Bag_;
	public Location unnamed_Location_;

	public Hero(String name, int healthPoints, Bag backpack, Location location) {
		super(name, healthPoints);
		this.backpack = backpack;
		this.location = location;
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

	public Set<String> getCommands() {
		return this.commands;
	}

	public void addCommand(String c) {
		throw new UnsupportedOperationException();
	}

	public void removeCommand(String c) {
		throw new UnsupportedOperationException();
	}

	public boolean canDo(String c) {
		throw new UnsupportedOperationException();
	}

	public boolean go(String name) {
		Exit e = location.getExit(neighborName);
		if (e == null){
			return false;
		}
		return e.cross(this);
	}

	public boolean take(Item i) {
		if(backpack.add(i)) {
			location.removeItem(i);
			return true;
		}
		return false;
	}

	public void attack(GameCharacter c) {
		int total = this.damage;
		for(Item i : backpack.getContent()) {
			if (i instanceof Weapon) {
				total += ((Weapon) i).getDamage();
			}
		}
		c.takeDamage(total);
	}

	@Override 
	public void applySpell(Spell s) {
		throw new UnsupportedOperationException();
	}
}