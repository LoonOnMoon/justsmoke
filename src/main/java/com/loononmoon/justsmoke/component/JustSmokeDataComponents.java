package com.loononmoon.justsmoke.component;

import com.loononmoon.justsmoke.JustSmoke;
import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.DyeColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.UnaryOperator;

public class JustSmokeDataComponents {
    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENT_TYPES =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, JustSmoke.MODID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<DyeColor>> FILTER = register("filter",
            builder -> builder.persistent(DyeColor.CODEC));
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<DyeColor>> WRAP = register("wrap",
            builder -> builder.persistent(DyeColor.CODEC));
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Float>> PUFFS = register("puffs",
            builder -> builder.persistent(Codec.FLOAT));


    private static <T>DeferredHolder<DataComponentType<?>, DataComponentType<T>> register(String name,
                                                                                          UnaryOperator<DataComponentType.Builder<T>> builderOperator) {
        return DATA_COMPONENT_TYPES.register(name, () -> builderOperator.apply(DataComponentType.builder()).build());
    }

    public static void register(IEventBus eventBus) {
        DATA_COMPONENT_TYPES.register(eventBus);
    }
}
