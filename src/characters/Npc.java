package characters;

import spells.Bewitchable;
import spells.Spell;
import spells.Spellcaster;

public class Npc extends GameCharacter implements Spellcaster {
	private String dialogue;
	private Spell spell;

	public Npc(String name, int healthPoints, String dialogue, Spell spell) {
		super(name, healthPoints);
		this.dialogue = dialogue;
		this.spell = spell;
	}

	public String getDialogue() {
		return this.dialogue;
	}

	public String talk() {
		return this.dialogue;
	}

	@Override 
	public void cast(Spell s, Bewitchable target) {
		target.applySpell(s);
	}

	@Override 
	public void attack(GameCharacter c) {
		System.out.println(this.getName() + " refuses to attack " + c.getName() + ".");
	}

	public Spell getSpell() {
		return this.spell;
	}
}