package items;

public class Key extends Item {
	private int keyId;

	public Key(String name, String description, int volume, int keyId) {
		super(name, description, volume);
		this.keyId = keyId;
	}

	public int getKeyId() {
		return this.keyId;
	}
}