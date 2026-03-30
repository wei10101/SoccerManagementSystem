package com.soccer.management.model;

import java.util.Objects;

public class Player extends DataModel {
    private String name;
    private int age;
    private String country;
    private String position;
    private String team;
    private int jerseyNumber;

    public Player(String name, int age, String country, String position, String team, int jerseyNumber) {
        super();
        this.name = name;
        this.age = age;
        this.country = country;
        this.position = position;
        this.team = team;
        this.jerseyNumber = jerseyNumber;
    }

    @Override
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getCountry() { return country; }
    public String getPosition() { return position; }
    public String getTeam() { return team; }
    public int getJerseyNumber() { return jerseyNumber; }

    @Override
    public boolean validate() {
        return name != null && !name.isEmpty()
                && age >= 16 && age <= 45
                && jerseyNumber > 0 && jerseyNumber <= 99;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Player player = (Player) o;
        return jerseyNumber == player.jerseyNumber && Objects.equals(name, player.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, jerseyNumber);
    }

    @Override
    public String toString() {
        return name + " (" + position + ", " + team + ") #" + jerseyNumber;
    }
}