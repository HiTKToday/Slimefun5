package io.github.thebusybiscuit.slimefun4.utils.compatibility;

import java.lang.reflect.Field;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import org.bukkit.inventory.ItemFlag;

import io.github.thebusybiscuit.slimefun4.api.MinecraftVersion;
import io.github.thebusybiscuit.slimefun4.implementation.Slimefun;

public class VersionedItemFlag {
    
    public static final ItemFlag HIDE_ADDITIONAL_TOOLTIP;

    static {
        MinecraftVersion version;

        try {
            version = Slimefun.getMinecraftVersion();
        } catch (Exception e) {
            version = null;
        }

        ItemFlag flag = null;

        if (version != null && version.isAtLeast(MinecraftVersion.MINECRAFT_1_20_5)) {
            flag = ItemFlag.HIDE_ADDITIONAL_TOOLTIP;
        } else {
            flag = getKey("HIDE_POTION_EFFECTS");
        }

        // Fallback: HIDE_ADDITIONAL_TOOLTIP has existed since 1.14, use it if nothing else resolved
        HIDE_ADDITIONAL_TOOLTIP = flag != null ? flag : ItemFlag.HIDE_ADDITIONAL_TOOLTIP;
    }

    @Nullable
    private static ItemFlag getKey(@Nonnull String key) {
        try {
            Field field = ItemFlag.class.getDeclaredField(key);
            return (ItemFlag) field.get(null);
        } catch(Exception e) {
            return null;
        }
    }
}
