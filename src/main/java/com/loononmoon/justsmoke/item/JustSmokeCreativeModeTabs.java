package com.loononmoon.justsmoke.item;

import com.loononmoon.justsmoke.JustSmoke;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class JustSmokeCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, JustSmoke.MODID);

    public static final Supplier<CreativeModeTab> JUST_SMOKE_ITEMS_TAB = CREATIVE_MODE_TAB.register("just_smoke_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(JustSmokeItems.CIGARETTE.get()))
                    .title(Component.translatable("creativetab.justsmoke.just_smoke_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(JustSmokeItems.CIGARETTE);
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
