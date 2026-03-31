package dev.zoty.hni;


import dev.zoty.hni.infra.datagen.CreateCrushingRecipes;
import dev.zoty.hni.infra.datagen.CreateMillingRecipes;
import dev.zoty.hni.infra.datagen.CreatePressingRecipes;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = HniMod.MOD_ID)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();

        HniMod.LOGGER.info("HNI: Starting Data Generation...");

        if (event.includeServer()) {
            generator.addProvider(true, new CreatePressingRecipes(output));
            generator.addProvider(true, new CreateMillingRecipes(output));
            generator.addProvider(true, new CreateCrushingRecipes(output));
        }
    }
}
