package com.wesley.elementalwand;

public enum Element {
    FIRE("Fire", 0xFF4400, new String[]{"Fireball", "Flame Burst", "Meteor"}),
    ICE("Ice", 0x44CCFF, new String[]{"Ice Shard", "Freeze", "Blizzard"}),
    LIGHTNING("Lightning", 0xFFDD00, new String[]{"Spark", "Chain Lightning", "Thunderstorm"}),
    EARTH("Earth", 0x8B5A2B, new String[]{"Rock Throw", "Earth Pillar", "Earthquake"}),
    WIND("Wind", 0xCCFFCC, new String[]{"Gust", "Wind Leap", "Tornado"});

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
