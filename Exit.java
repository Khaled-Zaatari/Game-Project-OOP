public abstract class Exit {
	private Location destination;
	public Location unnamed_Location_;
	public Location unnamed_Location_2;

	public Exit(Location destination) {
		this.destination = destination;
	}

	public Location getDestination() {
		return this.destination;
	}

	public abstract boolean canCross(Hero h);

	public boolean cross(Hero h) {
		if(!canCross(h)) {
			return false;
		}
		h.setLocation(destination);
		return true;
	}
}