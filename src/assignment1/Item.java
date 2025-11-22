// Name: Itay Ben Shitrit
// ID: 212630859
package assignment1;

public class Item {
	public String name;
	public int value;
	boolean isMagical;

	public Item() {
		this.name = "Unknown";
		this.value = 0;
		this.isMagical = false;
	}

	public Item(String name, int value, boolean isMagical) {
		this.name = name;
		this.value = value;
		this.isMagical = isMagical;
	}

	

	public int getValue() {
		return value;
	}
	public void setValue(int value) {
		if (value<0) {
			this.value=0;
		}else {
			this.value=value;
		}
	}
	public boolean isMagical() {
        return isMagical;
    }
	public String getName() {
		return name;
	}
	

	@Override
	public String toString() {
		return "Name: " + name + "\nValue: " + value + "\nMagical item: " + isMagical;
	}
}
