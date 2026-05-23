package com.loononmoon.justsmoke.util;

import com.loononmoon.justsmoke.JustSmoke;
import com.loononmoon.justsmoke.item.JustSmokeItems;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;

public class JustSmokeItemProperties {
    public static void addCustomItemProperties() {
        ItemProperties.register(JustSmokeItems.CIGARETTE.get(), ResourceLocation.fromNamespaceAndPath(JustSmoke.MODID, "filter"),
                (stack, level, entity, seed) -> stack.isDamaged() ? 1f : 0f);

//        ItemProperties.register(JustSmokeItems.CIGARETTE.get(), ResourceLocation.fromNamespaceAndPath(JustSmoke.MODID, "wrap"),
//                (stack, level, entity, seed) -> 0.1f);
    }
}
