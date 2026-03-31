package dev.zoty.hni.registry;

import dev.zoty.hni.HniMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HniMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> HNI_TAB = CREATIVE_TABS.register("hni_tab",
        () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.hni.hni_tab"))
            .icon(() -> ModItems.CRACKED_BRICK.get().getDefaultInstance())
            .displayItems((params, output) -> {
                output.accept(ModItems.CRACKED_BRICK.get());
                output.accept(ModItems.BRICK_DUST.get());
                output.accept(ModItems.TEST_BLOCK_ITEM.get());
            })
            .build()
    );

    private ModCreativeTabs() {}
}
