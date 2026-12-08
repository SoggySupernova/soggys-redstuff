package net.soggysupernova.yawr.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.soggysupernova.yawr.YetAnotherWirelessRedstone;

import java.util.function.Function;

public class ModBlocks {
    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }
    public static final Block WIRELESS_ENDPOINT = registerBlock("wireless_endpoint", properties -> new WirelessEndpointBlock(properties.strength(1f).requiresCorrectToolForDrops().sound(ResourceKey.create(Registries.BLOCK_SOUND_SET, Identifier.fromNamespaceAndPath("minecraft", "stone")))));


    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(YetAnotherWirelessRedstone.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(YetAnotherWirelessRedstone.MOD_ID,name), toRegister);
    }
    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(YetAnotherWirelessRedstone.MOD_ID, name), new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(YetAnotherWirelessRedstone.MOD_ID, name)))));
    }
    public static void registerModBlocks() {

    }

}
