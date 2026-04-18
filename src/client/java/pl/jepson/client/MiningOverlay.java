package pl.jepson.client;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.gui.components.debug.DebugEntryNoop;
import net.minecraft.resources.Identifier;

public class MiningOverlay implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        DebugScreenEntries.register(
                                    Identifier.withDefaultNamespace("mining_overlay"), 
                                    new DebugEntryNoop());
    }
}
