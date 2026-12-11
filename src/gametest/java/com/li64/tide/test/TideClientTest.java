package com.li64.tide.test;

import com.li64.tide.client.gui.screens.journal.FishingJournal;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import org.lwjgl.glfw.GLFW;

/** Smoke test for the 26.2 port: renders fish, a cast Tide hook, HUD overlays and the journal, taking screenshots. */
public class TideClientTest implements FabricClientGameTest {
    @Override
    public void runTest(ClientGameTestContext ctx) {
        try (TestSingleplayerContext sp = ctx.worldBuilder().create()) {
            sp.getConnection().waitForChunksRender();
            var server = sp.getServer();
            server.runCommand("gamerule advance_time false");
            server.runCommand("time set noon");
            server.runCommand("weather clear");
            server.runCommand("gamemode creative @a");
            server.runCommand("execute as @p at @s run tp @s ~ ~ ~ 0 30");
            // a glass-walled pool in front of the player
            server.runCommand("execute as @p at @s run fill ~-4 ~-4 ~2 ~4 ~-1 ~10 glass");
            server.runCommand("execute as @p at @s run fill ~-3 ~-3 ~3 ~3 ~-1 ~9 water");
            server.runCommand("execute as @p at @s run summon tide:rainbow_trout ~-1 ~-2 ~5");
            server.runCommand("execute as @p at @s run summon tide:largemouth_bass ~1 ~-2 ~6");
            server.runCommand("execute as @p at @s run summon tide:luminescent_jellyfish ~0 ~-2 ~8");
            server.runCommand("execute as @p at @s run summon tide:angelfish ~2 ~1 ~4");
            server.runCommand("execute as @p at @s run setblock ~-2 ~ ~2 tide:jelly_torch");
            server.runCommand("item replace entity @p hotbar.0 with tide:iron_fishing_rod");
            server.runCommand("item replace entity @p hotbar.1 with tide:fishing_journal");
            server.runCommand("item replace entity @p hotbar.2 with tide:fish_satchel");
            server.runCommand("item replace entity @p hotbar.3 with tide:starlight_bow");
            server.runCommand("item replace entity @p hotbar.4 with tide:rainbow_trout");
            server.runCommand("item replace entity @p hotbar.5 with tide:duck_bobber");
            server.runCommand("item replace entity @p hotbar.6 with tide:jelly_torch");
            server.runCommand("item replace entity @p hotbar.7 with tide:dragonfin_boots");
            server.runCommand("item replace entity @p armor.feet with tide:dragonfin_boots");
            ctx.waitTicks(40);
            sp.getConnection().waitForChunksRender();
            ctx.takeScreenshot("tide-world");

            // cast the rod: hold use, release
            ctx.getInput().holdMouseFor(GLFW.GLFW_MOUSE_BUTTON_RIGHT, 15);
            ctx.waitTicks(30);
            ctx.takeScreenshot("tide-cast");
            ctx.getInput().pressMouse(GLFW.GLFW_MOUSE_BUTTON_RIGHT);
            ctx.waitTicks(10);

            // night shot: glowing eyes, luminescent jellyfish and the jelly torch under shaders
            server.runCommand("time set midnight");
            ctx.waitTicks(40);
            ctx.takeScreenshot("tide-night");

            ctx.setScreen(() -> new FishingJournal(ctx.computeOnClient(mc -> mc.player)));
            ctx.waitTicks(20);
            ctx.takeScreenshot("tide-journal");
            ctx.setScreen(() -> null);
            ctx.waitTicks(5);
        }
    }
}
