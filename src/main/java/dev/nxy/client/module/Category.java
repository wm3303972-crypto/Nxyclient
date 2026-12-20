package dev.nxy.client.module;

public enum Category {
    MOVEMENT("Movement"), VISUALS("Visuals"), PLAYER("Player");

    public final String label;
    Category(String label) { this.label = label; }
}
