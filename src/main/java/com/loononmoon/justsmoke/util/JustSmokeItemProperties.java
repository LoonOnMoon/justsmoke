package com.loononmoon.justsmoke.util;

import com.loononmoon.justsmoke.JustSmoke;
import com.loononmoon.justsmoke.component.JustSmokeDataComponents;
import com.loononmoon.justsmoke.item.JustSmokeItems;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;

public class JustSmokeItemProperties {
    public static void addCustomItemProperties() {
        ItemProperties.register(JustSmokeItems.CIGARETTE.get(), ResourceLocation.fromNamespaceAndPath(JustSmoke.MODID, "filter"),
                (stack, level, entity, seed) -> getColorProperty(stack.get(JustSmokeDataComponents.FILTER)));

        ItemProperties.register(JustSmokeItems.CIGARETTE.get(), ResourceLocation.fromNamespaceAndPath(JustSmoke.MODID, "wrap"),
                (stack, level, entity, seed) -> getColorProperty(stack.get(JustSmokeDataComponents.WRAP)));
    }

    public static float getColorProperty(DyeColor color){
        if (color == null)
            return 0f;

        return color.getId() / 100f;
    }
}
