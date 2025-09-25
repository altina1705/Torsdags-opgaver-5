// Team.java
import java.util.ArrayList;

public class Team {
    // 1.c, 1.d, 1.e: private attributes
    private String name;
    private int rank;
    private ArrayList<String> players;

    // 1.f: parameterized constructor
    public Team(String name) {
        this.name = name;
        this.players = new ArrayList<>();
    }

    // 1.h: setRank method
    public void setRank(int rank) {
        this.rank = rank;
    }

    // 1.l: addPlayer method
    public void addPlayer(String playerName) {
        players.add(playerName);
    }

    // 1.j, 1.m: toString method
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Hold: ").append(name).append(" Rang: ").append(rank).append("\n");
        sb.append("Spillere:\n");
        for (String player : players) {
            sb.append("- ").append(player).append("\n");
        }
        return sb.toString();
    }
}
