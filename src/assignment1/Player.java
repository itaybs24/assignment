// Name: Itay Ben Shitrit
// ID: 212630859package assignment1;
public class Player extends Character {
	private Item[] inventory;

	public Player(String name, int health, int level) {
		super(name, health, level);
		inventory = new Item[0];
	}

	public Player(String name, int health, int level, Item[] inventory) {
		super(name, health, level);
		this.inventory = inventory;
	}

	public void addItem(Item item) {
		if (item != null) {
			Item[] newInventory = new Item[inventory.length + 1];
			for (int i = 0; i < inventory.length; i++) {
				newInventory[i] = inventory[i];
			}
			newInventory[inventory.length] = item;
			inventory = newInventory;
		}
	}

	public int calculateInventoryValue() {
		int total = 0;
		for (Item item : inventory) {
			total += item.getValue();
		}
		return total;
	}

	public boolean hasMagicalItem() {
		for (Item item : inventory) {
			if (item.isMagical()) {
				return true;
			}
		}
		return false;
	}

	@Override
	public String toString() {
		String itemNames = "";
		for (int i = 0; i < inventory.length; i++) {
			itemNames += inventory[i].name;
			if (i < inventory.length - 1) {
				itemNames += " | ";
			}
		}

		return super.toString() + "\nInventory: " + (itemNames.isEmpty() ? "Empty" : itemNames);
	}

}
