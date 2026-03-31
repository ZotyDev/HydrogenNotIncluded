package dev.zoty.hni.infra.datagen;

import com.simibubi.create.AllRecipeTypes;
import com.simibubi.create.api.data.recipe.ProcessingRecipeGen;
import com.simibubi.create.foundation.recipe.IRecipeTypeInfo;
import dev.zoty.hni.HniMod;
import dev.zoty.hni.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

public class CreatePressingRecipes extends ProcessingRecipeGen {
    public CreatePressingRecipes(PackOutput generator) {
        super(generator, HniMod.MOD_ID);
    }

    protected GeneratedRecipe BRICK_CRACKING = create("brick_cracking", b -> b
            .withItemIngredients(Ingredient.of(Items.BRICK))
            .output(ModItems.CRACKED_BRICK.get())
    );

    @Override
    protected IRecipeTypeInfo getRecipeType() {
        return AllRecipeTypes.PRESSING;
    }
}
