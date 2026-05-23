package com.loononmoon.justsmoke.item;

import com.loononmoon.justsmoke.JustSmoke;
import com.loononmoon.justsmoke.item.custom.CigaretteItem;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class JustSmokeItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(JustSmoke.MODID);

    public static final DeferredItem<Item> CIGARETTE = ITEMS.register("cigarette",
            () -> new CigaretteItem(new Item.Properties().stacksTo(1).durability(10)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}