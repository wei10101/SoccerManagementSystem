package com.soccer.management.model;

import java.util.Objects;

public class Team extends DataModel {
    private String name;
    private String country;
    private String league;
    private String stadium;
    private int foundedYear;

    public Team(String name, String country, String league, String stadium, int foundedYear) {
        super();
        this.name = name;
        this.country = country;
        this.league = league;
        this.stadium = stadium;
        this.foundedYear = foundedYear;
    }

    @Override
    public String getName() { return name; }
    public String getCountry() { return country; }
    public String getLeague() { return league; }
    public String getStadium() { return stadium; }
    public int getFoundedYear() { return foundedYear; }

    @Override
    public boolean validate() {
        return name != null && !name.isEmpty()
                && country != null && !country.isEmpty()
                && foundedYear > 1800 && foundedYear < 2025;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Team team = (Team) o;
        return foundedYear == team.foundedYear && Objects.equals(name, team.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, foundedYear);
    }

    @Override
    public String toString() {
        return name + " (" + country + ", " + league + ")";
    }
}