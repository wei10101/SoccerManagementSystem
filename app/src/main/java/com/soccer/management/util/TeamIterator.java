package com.soccer.management.util;

import com.soccer.management.model.Team;
import java.util.*;

public class TeamIterator implements Iterator<Team> {
    private final List<Team> teams;
    private int index = 0;

    public TeamIterator(List<Team> teams) {
        this.teams = teams;
    }

    @Override
    public boolean hasNext() {
        return index < teams.size();
    }

    @Override
    public Team next() {
        if (!hasNext()) throw new NoSuchElementException();
        return teams.get(index++);
    }
}