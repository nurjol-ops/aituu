package relationships;

import java.util.ArrayList;
import java.util.List;

// Aggregation: a Team HAS Players, but they are created outside of it
public class Team {
    private final String name;
    private final List<Player> players = new ArrayList<>();

    public Team(String name) {
        this.name = name;
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void printInfo() {
        System.out.println("Team " + name + ":");
        for (Player player : players) {
            System.out.println("- " + player.getName());
        }
    }
}
