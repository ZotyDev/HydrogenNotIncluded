package dev.zoty.hni.infra.datagen;

import com.simibubi.create.AllRecipeTypes;
import com.simibubi.create.api.data.recipe.ProcessingRecipeGen;
import com.simibubi.create.foundation.recipe.IRecipeTypeInfo;
import dev.zoty.hni.HniMod;
import dev.zoty.hni.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.crafting.Ingredient;

public class CreateMillingRecipes extends ProcessingRecipeGen {
    public CreateMillingRecipes(PackOutput generator) {
        super(generator, HniMod.MOD_ID);
    }

    protected GeneratedRecipe CRACKED_BRICK_MILLING = create("cracked_brick_milling", b -> b
            .withItemIngredients(Ingredient.of(ModItems.CRACKED_BRICK.get()))
            .output(ModItems.BRICK_DUST.get())
    );

    @Override
    protected IRecipeTypeInfo getRecipeType() {
        return AllRecipeTypes.MILLING;
    }
}
