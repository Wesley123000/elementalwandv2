package com.wesley.elementalwand;

public enum Element {
    FIRE("Fire", 0xFF4400, new String[]{
        "Ember", "Fireball", "Flame Burst", "Fire Wall", "Flame Dash",
        "Inferno", "Fire Rain", "Phoenix", "Hellfire", "Meteor"}),
    ICE("Ice", 0x44CCFF, new String[]{
        "Frost", "Ice Shard", "Freeze", "Ice Wall", "Frost Dash",
        "Blizzard", "Ice Rain", "Ice Golem", "Absolute Zero", "Glacier"}),
    LIGHTNING("Lightning", 0xFFDD00, new String[]{
        "Spark", "Lightning Bolt", "Chain Lightning", "Thunder Dash", "Storm Field",
        "Thunderstorm", "Lightning Rain", "Thunder God", "Overcharge", "Judgment"}),
    EARTH("Earth", 0x8B5A2B, new String[]{
        "Pebble", "Rock Throw", "Earth Pillar", "Earth Wall", "Earth Dash",
        "Earthquake", "Rock Rain", "Stone Golem", "Mountain", "Meteor Rock"}),
    WIND("Wind", 0xCCFFCC, new String[]{
        "Breeze", "Gust", "Wind Blade", "Wind Leap", "Wind Dash",
        "Tornado", "Wind Rain", "Storm Bird", "Hurricane", "Skyfall"});

    public final String displayName;
    public final int color;
    public final String[] skills;

    Element(String displayName, int color, String[] skills) {
        this.displayName = displayName;
        this.color = color;
        this.skills = skills;
    }

    public static Element byIndex(int i) {
        Element[] v = values();
        return v[((i % v.length) + v.length) % v.length];
    }
}
