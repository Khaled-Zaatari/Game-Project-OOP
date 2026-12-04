import java.util.ArrayList;
import java.util.List;

public class Bag extends Item {
	private int capacity;
	public Hero unnamed_Hero_;

	private List<Item> content = new ArrayList<Item>();

	public Bag(String name, String description, int volume, int capacity) {
		super(name, description, volume);
		this.capacity = capacity;
	}

	public int getCapacity() {
		return this.capacity;
	}

	public List<Item> getContent() {
		return this.content;
	}

	public boolean add(Item i) {
		if (i.getVolume() <= this.freeVolume()) {
			content.add(i);
			return true;
		}
		return false;
	}

	public boolean remove(Item i) {
		return content.remove(i);
	}

	public Item find(String name) {
		for (Item item : content) {
			if (item.getName().equals(name)) {
				return item;
			}
		}
		return null;
	}

	public int usedVolume() {
		int total = 0;
		for (Item item : content) {
			total += item.getVolume();
		}
		return total;
	}

	public int freeVolume() {
		return this.capacity - this.usedVolume();
	}
}