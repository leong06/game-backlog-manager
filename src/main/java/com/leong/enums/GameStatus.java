package com.leong.enums;

public enum GameStatus {
    BACKLOG,
    PLAYING,
    COMPLETED,
    ABANDONED,
    ON_HOLD;

    @Override
    public String toString() {

        if (this == ON_HOLD) {
            return "On Hold";
        }

        String name = name().toLowerCase();
        return name.substring(0, 1).toUpperCase() + name.substring(1);
    }

}


