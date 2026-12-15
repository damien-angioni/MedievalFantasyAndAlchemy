package com.frestfeld.medievalalchemy.item;

import java.util.List;

import net.minecraft.core.Holder;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class EffectItem extends Item {

    /** Description d'un effet, durée en secondes. */
    public record Effect(Holder<MobEffect> effect, int seconds, int amplifier) {
        MobEffectInstance create() {
            return new MobEffectInstance(effect, seconds * 20, amplifier);
        }
    }

    private final List<Effect> effects;

    public EffectItem(Properties properties, Effect... effects) {
        super(properties);
        this.effects = List.of(effects);
    }

    private void applyTo(LivingEntity entity) {
        // On recrée une instance à chaque fois pour ne jamais partager d'objet entre entités
        for (Effect e : effects) {
            entity.addEffect(e.create());
        }
    }

    // Clic droit dans le vide : sur soi
    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide()) {
            applyTo(player);
            stack.consume(1, player);
        }
        return InteractionResult.SUCCESS;
    }

    // Clic droit sur une entité : sur la cible
    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player,
                                                  LivingEntity target, InteractionHand hand) {
        if (!player.level().isClientSide()) {
            applyTo(target);
            stack.consume(1, player);
        }
        return InteractionResult.SUCCESS;
    }
}