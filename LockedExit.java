public class LockedExit extends Exit {
	private int requiredKeyId;

	public LockedExit(Location destination, int requiredKeyId) {
		throw new UnsupportedOperationException();
	}

	public int getRequiredKeyId() {
		return this.requiredKeyId;
	}

	public boolean canCross(Hero h) {
		throw new UnsupportedOperationException();
	}
}