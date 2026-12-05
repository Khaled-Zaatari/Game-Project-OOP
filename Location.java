import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class Location {
	private String name;
	private String description;
	private Map<String, Exit> exits = new HashMap<>();
	private List<Item> items = new ArrayList<>();
	private List<GameCharacter> characters = new ArrayList<>();



	public Location(String name, String description) {
		this.name = name;
		this.description = description;
	}

	public String getName() {
		return this.name;
	}

	public String getDescription() {
		return this.description;
	}

	public void addExit(String neighborName, Exit e) {
		this.exits.put(neighborName, e);
	}

	public Exit getExit(String neighborName) {
		return this.exits.get(neighborName);
	}

	public Map<String, Exit> getExits() {
		return this.exits;
	}

	public void addItem(Item i) {
		this.items.add(i);
	}

	public boolean removeItem(Item i) {
		return this.items.remove(i);
	}

	public Item findItem(String itemName) {
		for (Item item : this.items) {
			if (item.getName().equalsIgnoreCase(itemName)) {
				return item;
			}
		}
		return null;
	}

	public List<Item> getItems() {
		return this.items;
	}

	public void addCharacter(GameCharacter c) {
		this.characters.add(c);
	}

	public boolean removeCharacter(GameCharacter c) {
		return this.characters.remove(c);
	}

	public GameCharacter findCharacter(String characterName) {
		for (GameCharacter character : this.characters) {
			if (character.getName().equalsIgnoreCase(characterName)) {
				return character;
			}
		}
		return null;
	}

	public List<GameCharacter> getCharacters() {
		return this.characters;
	}

	public String describe() {
		StringBuilder sb = new StringBuilder();
		sb.append("You are in the ").append(this.name).append(".\n");
		sb.append(this.description).append("\n");
		if (!this.items.isEmpty()) {
			sb.append("You see: ").append(this.items).append("\n");
		}
		if (!this.characters.isEmpty()) {
			List<String> names = new ArrayList<String>();
			for (GameCharacter c : this.characters) {
				names.add(c.getName());
			}
			sb.append("Here: ").append(String.join(", ", names)).append("\n");
		}
		sb.append("Exits: ").append(String.join(", ", this.exits.keySet()));
		return sb.toString();
	}
}