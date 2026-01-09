package com.leong.enums;

public enum BacklogPriority {
    HIGH,
    MEDIUM,
    LOW;

    @Override
    public String toString() {
        String name = name().toLowerCase();
        return name.substring(0, 1).toUpperCase() + name.substring(1);
    }
}
