package com.soccer.management.model;

public abstract class DataModel implements SoccerEntity {
    protected long id;
    private static long nextId = 1;

    public DataModel() {
        this.id = nextId++;
    }

    public long getId() {
        return id;
    }

    @Override
    public boolean validate() {
        return true;
    }
}