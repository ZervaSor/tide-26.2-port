package com.li64.tide.compat.seasons;

import net.minecraft.world.level.Level;

/** 26.2 port: no supported seasons mod exists for this version yet. */
public class SeasonsCompat {
    public static Season getSeason(Level level) { return Season.SPRING; }
    public static boolean isActive() { return false; }
}
