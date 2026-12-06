package world;

import characters.Hero;

public class SimpleExit extends Exit {

	public SimpleExit(Location destination) {
		super(destination);
	}

	@Override 
	public boolean canCross(Hero h) {
		return true;
	}

}