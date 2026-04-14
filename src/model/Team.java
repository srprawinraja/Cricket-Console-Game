package model;
import view.TeamView;

import java.util.ArrayList;
import java.util.List;
public class Team {
    private static int totalCount=0;
    private int id;
    private String name;
    private List<Player> players;

    public Team(String name) {
        this.id = totalCount++;
        this.name = name;
        players = new ArrayList<>();
    }


    public String getName() {
        return name;
    }


    public int getId() {
        return id;
    }

    public void addPlayer(String name) {
        players.add(new Player(name));
    }
    public void removePlayer(Player player) {}
    public List<Player> getPlayers() {
        return players;
    }
    public void setPlayers(List<Player> players) {
        this.players = players;
    }


}
