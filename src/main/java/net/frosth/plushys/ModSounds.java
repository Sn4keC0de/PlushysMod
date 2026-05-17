package net.frosth.plushys;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, PlushysMod.MODID);

    public static final DeferredHolder<SoundEvent, SoundEvent> PLUSH_NOISE =
            SOUND_EVENTS.register("plush_noise",
                    () -> SoundEvent.createVariableRangeEvent(
                            ResourceLocation.fromNamespaceAndPath(PlushysMod.MODID, "plush_noise")
                    ));

    public static final DeferredHolder<SoundEvent, SoundEvent> GEMI =
            SOUND_EVENTS.register("gemi",
                    () -> SoundEvent.createVariableRangeEvent(
                            ResourceLocation.fromNamespaceAndPath(PlushysMod.MODID, "gemi")
                    ));

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}
