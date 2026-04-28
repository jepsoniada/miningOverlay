package pl.jepson.client.mixin;

import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.client.gui.components.debug.DebugEntryNoop;
import net.minecraft.resources.Identifier;

import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(DebugScreenEntries.class)
public class DebugScreenEntriesMixin {
    @Shadow static Identifier register(Identifier identifier, DebugScreenEntry debugScreenEntry) { return null; }
    
    @Unique private static final Identifier MINING_OVERLAY = register(Identifier.withDefaultNamespace("mining_overlay"), new DebugEntryNoop());
}
