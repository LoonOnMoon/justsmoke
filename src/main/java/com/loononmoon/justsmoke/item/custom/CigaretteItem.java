package com.loononmoon.justsmoke.item.custom;

import com.loononmoon.justsmoke.component.JustSmokeDataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class CigaretteItem extends Item {
    public CigaretteItem(Properties properties){
        super(properties);
    }
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        var item = player.getItemInHand(usedHand);
        var puffs = item.get(JustSmokeDataComponents.PUFFS);
        if (puffs == null)
            puffs = 0.01f;
        else if (puffs <= 1f)
            puffs += 0.01f;
        item.set(JustSmokeDataComponents.PUFFS, puffs);
        return super.use(level, player, usedHand);
    }
}
