package net.genesis.gemsandcrystals.item.custom;

import net.genesis.gemsandcrystals.GenesisGemsAndCrystals;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

public class CrystalCharmItem extends Item {
    public CrystalCharmItem(Holder<MobEffect> mobEffect, Properties properties) {
        super(properties);
        this.effect = mobEffect;
    }

    private Holder<MobEffect> effect;

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        if(owner instanceof LivingEntity livingEntity) {
            if (!livingEntity.hasEffect(effect)){
                livingEntity.addEffect(new MobEffectInstance(
                        effect,
                        200,
                        0,
                        true,
                        true,
                        true
                ));
            } else if (livingEntity.getEffect(effect).getDuration() < 105) {
                livingEntity.addEffect(new MobEffectInstance(
                        effect,
                        400,
                        0,
                        true,
                        true,
                        true
                ));
            }
        }
    }
}
