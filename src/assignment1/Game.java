// Name: Itay Ben Shitrit
// ID: 212630859
package assignment1;

public class Game {
    public static void main(String[] args) {
        Item sword = new Item("Ice Sword", 300, true);
        Item shield = new Item("Guardian Shield", 200, false);
        Item book = new Item("Grimoire", 250, true);

        Player p1 = new Player("Elara the Enchanter", 10, 1);
        Player p2 = new Player("Kael the Windcaller", 10, 1);

        p1.addItem(book);
        p1.addItem(sword);
        p2.addItem(shield);

        Enemy goblin = new Enemy("Goblin", 6, 2, 4);

        GameWorld world = new GameWorld();
        world.addPlayer(p1);
        world.addPlayer(p2);

        world.printAllPlayers();

        System.out.println("\nTotal world value: " + world.getTotalValueOfWorld() + "\n");

        simulateBattle(p1, goblin);

    }

    public static void simulateBattle(Player player, Enemy enemy) {
        System.out.println(player.getName() + " - level: " + player.level +
                           " VS " + enemy.getName() + " - level: " + enemy.level);

        if (player.getLevel() >= enemy.getLevel()) {
            System.out.println(player.getName() + " wins!");
            player.levelUp();
        } else {
            System.out.println(enemy.getName() + " wins!");
        }
    }
}
