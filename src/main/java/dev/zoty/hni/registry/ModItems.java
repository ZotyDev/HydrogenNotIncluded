package dev.zoty.hni.registry;

import dev.zoty.hni.HniMod;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {

    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, HniMod.MOD_ID);

    public static final RegistryObject<Item> CRACKED_BRICK = ITEMS.register("cracked_brick",
            () -> new Item(new Item.Properties())
    );

    public static final RegistryObject<Item> BRICK_DUST = ITEMS.register("brick_dust",
            () -> new Item(new Item.Properties())
    );

    public static final RegistryObject<BlockItem> TEST_BLOCK_ITEM = ITEMS.register("test_block",
            () -> new BlockItem(ModBlocks.TEST_BLOCK.get(), new Item.Properties())
    );

    private ModItems() {}
}
