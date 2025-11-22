// Name: Itay Ben Shitrit
// ID: 212630859
package assignment1;

public class GameWorld {
	private String name;
	private int difficulty;
	private Player[] players;
	private Enemy[] enemies;

	public GameWorld() {
		this.name = "Crystalpath";
		this.difficulty = 1;
		this.players = new Player[0];
		this.enemies = new Enemy[0];
	}

	public GameWorld(String name, int difficulty, Player[] players, Enemy[] enemies) {
		this.name = name;
		this.difficulty = difficulty;
		this.players = players;
		this.enemies = enemies;
	}

	public void addPlayer(Player player) {
		if (player != null) {
			Player[] newPlayers = new Player[players.length + 1];
			for (int i = 0; i < players.length; i++) {
				newPlayers[i] = players[i];
			}
			newPlayers[players.length] = player;
			players = newPlayers;
		}
	}

	public void printAllPlayers() {
		for (int i = 0; i < players.length; i++) {
			System.out.println("------------- Player " + (i + 1) + " -------------");
			System.out.println(players[i]);
		}
	}

	public int getTotalValueOfWorld() {
		int total = 0;
		for (Player p : players) {
			total += p.calculateInventoryValue();
		}
		return total;
	}

	@Override
	public String toString() {
		return "World Name: " + name + "\nDifficulty: " + difficulty + "\nNumber of players: " + players.length;
	}
}
