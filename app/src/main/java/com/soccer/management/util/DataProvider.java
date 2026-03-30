package com.soccer.management.util;

import com.soccer.management.model.*;
import java.util.ArrayList;
import java.util.List;

public class DataProvider {

    public List<Team> getTeams() {
        List<Team> list = new ArrayList<>();
        list.add(new Team("Barcelona", "Spain", "La Liga", "Camp Nou", 1899));
        list.add(new Team("Man Utd", "England", "Premier", "Old Trafford", 1878));
        list.add(new Team("Bayern", "Germany", "Bundesliga", "Allianz", 1900));
        list.add(new Team("Juventus", "Italy", "Serie A", "Allianz Stadium", 1897));
        return list;
    }

    public List<Player> getPlayers() {
        List<Player> list = new ArrayList<>();
        list.add(new Player("Messi", 36, "Argentina", "FW", "Inter Miami", 10));
        list.add(new Player("Ronaldo", 39, "Portugal", "FW", "Al Nassr", 7));
        list.add(new Player("Mbappe", 24, "France", "FW", "Real Madrid", 9));
        return list;
    }

    public List<Match> getMatches() {
        List<Match> list = new ArrayList<>();
        list.add(new Match("Barcelona", "Real Madrid", "2-1", "La Liga", "2024-01-01", "Camp Nou"));
        list.add(new Match("Man Utd", "Liverpool", "0-3", "Premier", "2024-01-02", "Old Trafford"));
        return list;
    }
}