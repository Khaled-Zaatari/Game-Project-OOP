package characters;

import items.Bag;
import items.Item;
import items.Weapon;
import world.Exit;
import world.Location;

import java.util.Set;
import java.util.LinkedHashSet;

public class Hero extends GameCharacter {
	private Bag backpack;
	private Location location;
	private Set<String> commands = new LinkedHashSet<String>();
	private int damage = 5;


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
		this.commands.add(c);
	}

	public void removeCommand(String c) {
		this.commands.remove(c);
	}

	public boolean canDo(String c) {
		return this.commands.contains(c);
	}

	public boolean go(String neighborName) {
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
}