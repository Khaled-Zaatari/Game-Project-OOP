package world;

import characters.Hero;

public class CodeExit extends Exit {
	private String secretCode;
	private boolean unlocked;

	public CodeExit(Location destination, String secretCode) {
		super(destination);
		this.secretCode = secretCode;
		this.unlocked = false;
	}

	public boolean tryCode(String code) {
		if (code.equals(this.secretCode)) {
			this.unlocked = true;
		}
		return this.unlocked;
	}

	@Override 
	public boolean canCross(Hero h) {
		return this.unlocked;
	}
}