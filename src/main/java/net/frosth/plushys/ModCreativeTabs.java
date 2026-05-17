package net.frosth.plushys;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, PlushysMod.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> PLUSHYS_TAB = CREATIVE_TABS.register(
            "plushys_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.POMPOMPURIN.get()))
                    .title(Component.translatable("itemGroup.plushysmod.plushys"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.GONZA.get());
                        output.accept(ModItems.POMPOMPURIN.get());
                        output.accept(ModItems.USAHANA.get());
                        output.accept(ModItems.CINNAMONROLL.get());
                        output.accept(ModItems.HELLOKITTY.get());
                        output.accept(ModItems.KEROPPI.get());
                        output.accept(ModItems.KUROMI.get());
                        output.accept(ModItems.MYMELODY.get());
                        output.accept(ModItems.POCHACCO.get());
                        output.accept(ModItems.YUYACAT.get());
                        output.accept(ModItems.SMILEY.get());
                    })
            .build()
    );



    public static void register(IEventBus eventBus) {
        CREATIVE_TABS.register(eventBus);
    }
}
