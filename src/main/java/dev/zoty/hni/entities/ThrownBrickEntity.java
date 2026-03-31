package dev.zoty.hni.entities;

import dev.zoty.hni.HniMod;
import dev.zoty.hni.registry.ModEntities;
import dev.zoty.hni.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

public class ThrownBrickEntity extends ThrowableItemProjectile {
    private static final TagKey<Block> FRAGILE = BlockTags.create(new ResourceLocation(HniMod.MOD_ID, "fragile"));

    public ThrownBrickEntity(EntityType<? extends ThrownBrickEntity> type, Level level) {
        super(type, level);
    }

    public ThrownBrickEntity(Level level, LivingEntity shooter) {
        super(ModEntities.THROWN_BRICK.get(), shooter, level);
    }

    @Override
    protected Item getDefaultItem() {
        return Items.BRICK;
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);

        Entity target = result.getEntity();
        target.hurt(damageSources().thrown(this, this.getOwner()), 3.0f);

        spawnEffects();
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);

        BlockPos pos = result.getBlockPos();
        BlockState state = level().getBlockState(pos);

        if (state.is(FRAGILE)) {
            level().destroyBlock(pos, false);
        }

        spawnEffects();
    }

    private void spawnEffects() {
        if (!level().isClientSide) {
            ((ServerLevel) level()).sendParticles(
                    new ItemParticleOption(ParticleTypes.ITEM, new ItemStack(Items.BRICK)),
                    getX(), getY(), getZ(),
                    8,
                    0.1, 0.1, 0.1,
                    0.05
            );

            level().playSound(null, blockPosition(), SoundEvents.DECORATED_POT_HIT, SoundSource.PLAYERS, 1.0F, 1.0F);

            if (level().random.nextFloat() < 0.25f) {
                spawnAtLocation(ModItems.CRACKED_BRICK.get());
            }

            this.discard();
        }
    }
}
