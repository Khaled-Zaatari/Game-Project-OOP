import java.util.ArrayList;

public class Location {
	private String name;
	private String description;
	private Map<String, Exit> exits;
	private List<Item> items;
	private List<GameCharacter> characters;
	public Game unnamed_Game_;
	public Exit unnamed_Exit_;
	public Hero unnamed_Hero_;
	public ArrayList<Exit> unnamed_Exit_2 = new ArrayList<Exit>();
	public ArrayList<Item> unnamed_Item_ = new ArrayList<Item>();
	public ArrayList<GameCharacter> unnamed_GameCharacter_ = new ArrayList<GameCharacter>();

	public Location(String name, String description) {
		throw new UnsupportedOperationException();
	}

	public String getName() {
		return this.name;
	}

	public String getDescription() {
		return this.description;
	}

	public void addExit(String neighborName, Exit e) {
		throw new UnsupportedOperationException();
	}

	public Exit getExit(String neighborName) {
		throw new UnsupportedOperationException();
	}

	public Map<String, Exit> getExits() {
		return this.exits;
	}

	public void addItem(Item i) {
		throw new UnsupportedOperationException();
	}

	public boolean removeItem(Item i) {
		throw new UnsupportedOperationException();
	}

	public Item findItem(String name) {
		throw new UnsupportedOperationException();
	}

	public List<Item> getItems() {
		return this.items;
	}

	public void addCharacter(GameCharacter c) {
		throw new UnsupportedOperationException();
	}

	public boolean removeCharacter(GameCharacter c) {
		throw new UnsupportedOperationException();
	}

	public GameCharacter findCharacter(String name) {
		throw new UnsupportedOperationException();
	}

	public List<GameCharacter> getCharacters() {
		return this.characters;
	}

	public String describe() {
		throw new UnsupportedOperationException();
	}
}