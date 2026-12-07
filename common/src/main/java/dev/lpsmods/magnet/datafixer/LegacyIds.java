package dev.lpsmods.magnet.datafixer;

import dev.lpsmods.magnet.Constants;
import net.minecraft.resources.ResourceLocation;

import java.util.List;
import java.util.stream.Stream;

public class LegacyIds {
    public static final List<String> BLOCKS = List.of(
        "copper_magnet_block",
        "diamond_magnet_block",
        "gold_magnet_block",
        "iron_magnet_block",
        "netherite_magnet_block"
    );

    private static final List<String> STANDALONE_ITEMS = List.of(
        "copper_magnet",
        "diamond_magnet",
        "gold_magnet",
        "iron_magnet",
        "netherite_magnet"
    );

    public static final List<String> ITEMS = Stream.concat(BLOCKS.stream(), STANDALONE_ITEMS.stream()).toList();

    public static ResourceLocation oldId(String path) {
        return ResourceLocation.fromNamespaceAndPath("magnet", path);
    }

    public static ResourceLocation newId(String path) {
        return ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, path);
    }

    private LegacyIds() {}
}
