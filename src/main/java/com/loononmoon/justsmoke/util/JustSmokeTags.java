package com.loononmoon.justsmoke.util;

import com.loononmoon.justsmoke.JustSmoke;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class JustSmokeTags {
    public static class Items {
        public static final TagKey<Item> WHITE_FILTER = createTag("white_filter");

        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(JustSmoke.MODID, name));
        }
    }
}
