package dev.zoty.hni;

import com.mojang.logging.LogUtils;
import dev.zoty.hni.registry.ModBlocks;
import dev.zoty.hni.registry.ModCreativeTabs;
import dev.zoty.hni.registry.ModEntities;
import dev.zoty.hni.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(HniMod.MOD_ID)
public class HniMod {

    public static final String MOD_ID = "hni";
    public static final Logger LOGGER = LogUtils.getLogger();

    public HniMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.CREATIVE_TABS.register(modEventBus);
        ModEntities.ENTITIES.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("HNI - Common Setup complete");
    }
}
