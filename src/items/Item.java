package items;

import characters.Hero;
import spells.Bewitchable;
import spells.Spell;

public class Item implements Bewitchable {
	private String name;
	private String description;
	private int volume;


	public Item(String name, String description, int volume) {
		this.name = name;
		this.description = description;
		this.volume = volume;
	}

	public String getName() {
		return this.name;
	}

	public String getDescription() {
		return this.description;
	}

	public int getVolume() {
		return this.volume;
	}

	public boolean use(Hero h, Item target) {
		System.out.println("Nothing happens yet");
		return false;
	}

	@Override 
	public void applySpell(Spell s) {
		s.applyTo(this);
	}

	@Override 
	public String toString() {
		return this.name;
	}
}