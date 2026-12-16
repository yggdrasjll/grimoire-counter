/*
 * Grimoire Counter - Copyright (c) 2026 Yggdrasjll. All rights reserved.
 * Not to be copied, modified, decompiled, reused or shared without Yggdrasjll's written permission. See LICENSE.txt.
 */
package dev.grimoire.counter.mc;

import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;

/** Minecraft 26.4: what moved or went, kept the way the Counter's shared code uses it */
public final class Mc264 {
	private Mc264() {}
	/** the game's suggestion helper went: what starts with what's typed */
	public static CompletableFuture<Suggestions> suggest(Iterable<String> options, SuggestionsBuilder b) {
		String typed = b.getRemaining().toLowerCase(Locale.ROOT);
		for (String o : options) if (o.toLowerCase(Locale.ROOT).startsWith(typed)) b.suggest(o);
		return b.buildFuture();
	}
	public static CompletableFuture<Suggestions> suggest(String[] options, SuggestionsBuilder b) { return suggest(java.util.Arrays.asList(options), b); }
	public static CompletableFuture<Suggestions> suggest(java.util.stream.Stream<String> options, SuggestionsBuilder b) { return suggest((Iterable<String>) options::iterator, b); }
	/** menu sounds take a Holder now */
	public static SimpleSoundInstance forUI(SoundEvent s, float pitch, float volume) { return SimpleSoundInstance.forUI(Holder.direct(s), pitch, volume); }
	public static SimpleSoundInstance forUI(Holder<SoundEvent> s, float pitch, float volume) { return SimpleSoundInstance.forUI(s, pitch, volume); }
	public static SimpleSoundInstance forUI(Holder<SoundEvent> s, float pitch) { return SimpleSoundInstance.forUI(s, pitch, 0.25f); }
	public static SimpleSoundInstance forUI(SoundEvent s, float pitch) { return SimpleSoundInstance.forUI(Holder.direct(s), pitch, 0.25f); }
	/** a HUD element draws from the extractor alone; the Counter's lambda still takes the DeltaTracker */
	@FunctionalInterface public interface Hud2 extends net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement {
		void draw(GuiGraphicsExtractor g, net.minecraft.client.DeltaTracker dt);
		@Override default void extractRenderState(GuiGraphicsExtractor g) { draw(g, g.deltaTracker()); }
	}
}
