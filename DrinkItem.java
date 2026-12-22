package com.example.cdmod2;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.UseAction;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.Effects;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

/**
 * A drink that works like a bottle: hold right-click to sip. Each sip gives Nausea (dizziness)
 * and uses one point of durability, so the item lasts as many sips as its durability.
 */
public class DrinkItem extends Item {
    private final int seconds;
    private final int amplifier; // 0 = level I, 1 = level II

    public DrinkItem(Item.Properties properties, int seconds, int amplifier) {
        super(properties);
        this.seconds = seconds;
        this.amplifier = amplifier;
    }

    @Override
    public UseAction getUseAnimation(ItemStack stack) {
        return UseAction.DRINK;
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return 32;
    }

    @Override
    public ActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
        player.startUsingItem(hand);
        return ActionResult.consume(player.getItemInHand(hand));
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, World world, LivingEntity entity) {
        if (!world.isClientSide) {
            entity.addEffect(new EffectInstance(Effects.CONFUSION, seconds * 20, amplifier));
        }
        if (entity instanceof PlayerEntity && ((PlayerEntity) entity).abilities.instabuild) {
            return stack; // creative mode: never runs out
        }
        stack.setDamageValue(stack.getDamageValue() + 1);
        if (stack.getDamageValue() >= stack.getMaxDamage()) {
            return ItemStack.EMPTY; // last sip finished
        }
        return stack;
    }
}
