package bricks.entity;

import bricks.Bricks;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ItemStackParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class BrickEntity extends PersistentProjectileEntity {
    public static final float DAMAGE = 10f;
    public static final float SPEED = 1.5f;

    public BrickEntity(EntityType<BrickEntity> entityType, World world) {
        super(entityType, world);
    }

    protected BrickEntity(LivingEntity owner, World world, ItemStack stack) {
        super(Bricks.BRICK_ENTITY, owner, world, stack, stack);
    }

    public static BrickEntity create(LivingEntity owner, World world, ItemStack stack) {
        return new BrickEntity(owner, world, stack);
    }

    @Environment(EnvType.CLIENT)
    private ParticleEffect getParticleParameters() {
        ItemStack itemStack = this.getItemStack();
        return itemStack.isEmpty() ? ParticleTypes.ITEM_SNOWBALL : new ItemStackParticleEffect(ParticleTypes.ITEM, itemStack);
    }

    @Environment(EnvType.CLIENT)
    public void handleStatus(byte status) {
        if (status == 3) {
            ParticleEffect particleEffect = this.getParticleParameters();

            for(int i = 0; i < 8; ++i) {
                this.getWorld().addParticleClient(particleEffect, this.getX(), this.getY(), this.getZ(), 0.0, 0.0, 0.0);
            }
        }
    }

    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        if (!this.getWorld().isClient) {
            Entity entity = entityHitResult.getEntity();
            Entity owner = this.getOwner();

            DamageSource damageSource = this.getDamageSources().thrown(entity, owner);

            float damage = EnchantmentHelper.getDamage((ServerWorld) this.getWorld(), this.getItemStack(), entity, damageSource, DAMAGE);

            if (entity.damage((ServerWorld) this.getWorld(), damageSource, damage)) {
                if (entity instanceof LivingEntity livingEntity) {
                    this.knockback(livingEntity, damageSource);
                }

                this.discard();
            }
        }
    }


    @Override
    protected ItemStack getDefaultItemStack() {
        return new ItemStack(Items.BRICK);
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);

        this.playSound(SoundEvents.BLOCK_STONE_BREAK, 1.0f, 1.0f);
        if (!this.getWorld().isClient) {
            this.getWorld().sendEntityStatus(this, (byte)3);
            this.discard();
        }
    }

    @Override
    protected void onBlockHit(BlockHitResult blockHitResult) {}
}
