package world;

import characters.Hero;
import items.Item;
import items.Key;

public class LockedExit extends Exit {
	private int requiredKeyId;

	public LockedExit(Location destination, int requiredKeyId) {
		super(destination);
		this.requiredKeyId = requiredKeyId;
	}

	public int getRequiredKeyId() {
		return this.requiredKeyId;
	}

	@Override 
	public boolean canCross(Hero h) {
		for (Item item : h.getBackpack().getContent()){
			if (item instanceof Key && ((Key) item).getKeyId() == this.requiredKeyId){
				return true;
			}
		}
		return false;
	}
}