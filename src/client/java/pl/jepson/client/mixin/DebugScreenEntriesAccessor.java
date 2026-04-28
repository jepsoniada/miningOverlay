package pl.jepson.client.mixin;

import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.resources.Identifier;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(DebugScreenEntries.class)
public interface DebugScreenEntriesAccessor {
    @Accessor("MINING_OVERLAY")
    public static Identifier MINING_OVERLAY() {
        return null;
    }
}
