package com.soccer.management.model;

import java.util.Objects;

public class Match extends DataModel {
    private String homeTeam;
    private String awayTeam;
    private String score;
    private String competition;
    private String date;
    private String stadium;

    public Match(String homeTeam, String awayTeam, String score, String competition, String date, String stadium) {
        super();
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.score = score;
        this.competition = competition;
        this.date = date;
        this.stadium = stadium;
    }

    @Override
    public String getName() { return homeTeam + " vs " + awayTeam; }
    public String getHomeTeam() { return homeTeam; }
    public String getAwayTeam() { return awayTeam; }
    public String getScore() { return score; }
    public String getCompetition() { return competition; }
    public String getDate() { return date; }
    public String getStadium() { return stadium; }

    @Override
    public boolean validate() {
        return homeTeam != null && !homeTeam.isEmpty()
                && awayTeam != null && !awayTeam.isEmpty()
                && score != null && score.contains("-")
                && date != null && date.matches("\\d{4}-\\d{2}-\\d{2}");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Match match = (Match) o;
        return Objects.equals(homeTeam, match.homeTeam)
                && Objects.equals(awayTeam, match.awayTeam)
                && Objects.equals(date, match.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(homeTeam, awayTeam, date);
    }

    @Override
    public String toString() {
        return homeTeam + " " + score + " " + awayTeam + " (" + competition + ", " + date + ")";
    }
}