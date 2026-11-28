public class Npc extends GameCharacter implements Spellcaster {
	private String dialogue;
	private Spell spell;

	public Npc(String name, int healthPoints, String dialogue, Spell spell) {
		throw new UnsupportedOperationException();
	}

	public String getDialogue() {
		return this.dialogue;
	}

	public String talk() {
		throw new UnsupportedOperationException();
	}

	public void cast(Spell s, Bewitchable target) {
		throw new UnsupportedOperationException();
	}

	public void attack(GameCharacter c) {
		throw new UnsupportedOperationException();
	}

	public Spell getSpell() {
		return this.spell;
	}

	public void applySpell(Spell s) {
		throw new UnsupportedOperationException();
	}
}