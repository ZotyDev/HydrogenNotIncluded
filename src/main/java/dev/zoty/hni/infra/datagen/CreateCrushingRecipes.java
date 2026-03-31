package dev.zoty.hni.infra.datagen;

import com.simibubi.create.AllRecipeTypes;
import com.simibubi.create.api.data.recipe.ProcessingRecipeGen;
import com.simibubi.create.foundation.recipe.IRecipeTypeInfo;
import dev.zoty.hni.HniMod;
import dev.zoty.hni.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

public class CreateCrushingRecipes extends ProcessingRecipeGen {
    public CreateCrushingRecipes(PackOutput generator) {
        super(generator, HniMod.MOD_ID);
    }

    protected GeneratedRecipe BRICK_CRUSHING = create("brick_crushing", b -> b
            .withItemIngredients(Ingredient.of(Items.BRICK))
            .output(ModItems.BRICK_DUST.get())
            .output(.25f, ModItems.BRICK_DUST.get())
    );

    protected GeneratedRecipe CRACKED_BRICK_CRUSHING = create("cracked_brick_crushing", b -> b
            .withItemIngredients(Ingredient.of(ModItems.CRACKED_BRICK.get()))
            .output(ModItems.BRICK_DUST.get())
            .output(.50f, ModItems.BRICK_DUST.get())
    );

    @Override
    protected IRecipeTypeInfo getRecipeType() {
        return AllRecipeTypes.CRUSHING;
    }
}
