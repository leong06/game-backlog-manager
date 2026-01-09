package com.leong.enums;

public enum Platform {
    PC,
    PLAYSTATION,
    XBOX,
    SWITCH;

    @Override
    public String toString() {

        if (this == PC) return "PC";

        String name = name().toLowerCase();
        return name.substring(0, 1).toUpperCase() + name.substring(1);
    }

}
