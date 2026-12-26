package com.darina.condommod;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

public class CondomItem extends Item {
    private static final int DURATION = 5 * 20;
    private static final String UNTIL = "condommod_until";

    public CondomItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player user, LivingEntity target, InteractionHand hand) {
        if (!(target instanceof Player)) {
            return InteractionResult.PASS;
        }
        if (target instanceof ServerPlayer victim) {
            long now = victim.level().getGameTime();
            if (victim.getPersistentData().getLong(UNTIL) > now) {
                return InteractionResult.FAIL;
            }
            victim.getPersistentData().putLong(UNTIL, now + DURATION);
            victim.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, DURATION));
            PacketDistributor.sendToPlayersTrackingEntityAndSelf(victim, new CondomPayload(victim.getId(), DURATION));
            stack.consume(1, user);
        }
        return InteractionResult.sidedSuccess(user.level().isClientSide);
    }
}
