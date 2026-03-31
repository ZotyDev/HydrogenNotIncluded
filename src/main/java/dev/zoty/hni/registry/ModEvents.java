package dev.zoty.hni.registry;

import dev.zoty.hni.HniMod;
import dev.zoty.hni.entities.ThrownBrickEntity;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = HniMod.MOD_ID)
public class ModEvents {
    @SubscribeEvent
    public static void onRightCLick(PlayerInteractEvent.RightClickItem event) {
        Level level = event.getLevel();

        if (level.isClientSide()) { return; }

        Player player = event.getEntity();
        ItemStack stack = event.getItemStack();

        if (stack.is(Items.BRICK)) {
            ThrownBrickEntity brick = new ThrownBrickEntity(level, player);
            brick.setItem(stack.copy());

            level.playSound(
                    null,
                    player.getX(), player.getY(), player.getZ(),
                    SoundEvents.SNOWBALL_THROW,
                    SoundSource.PLAYERS,
                    0.5F,
                    0.8F + level.random.nextFloat() * 0.4F
            );

            brick.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 0.7F, 0.5F);
            level.addFreshEntity(brick);

            player.getCooldowns().addCooldown(Items.BRICK, 50);

            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }

            event.setCanceled(true);
        }
    }
}
