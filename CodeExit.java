public class CodeExit extends Exit {
	private String secretCode;
	private boolean unlocked;

	public CodeExit(Location destination, String secretCode) {
		throw new UnsupportedOperationException();
	}

	public boolean tryCode(String code) {
		throw new UnsupportedOperationException();
	}

	public boolean canCross(Hero h) {
		throw new UnsupportedOperationException();
	}
}