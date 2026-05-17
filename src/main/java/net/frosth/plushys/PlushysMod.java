package net.frosth.plushys;

import net.frosth.plushys.network.ModNetwork;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;


@Mod(PlushysMod.MODID)
public class PlushysMod {
    public static final String MODID = "plushysmod";

    public PlushysMod(IEventBus modEventBus) {
        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
        ModSounds.register(modEventBus);

        modEventBus.addListener(ModNetwork::register);

        if (FMLEnvironment.dist.isClient()) {
            modEventBus.addListener(this::clientSetup);
        }
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            try {
                Thread.sleep(100);
            } catch (InterruptedException ignored) {}

            ModNetwork.sendHandshake();
        });
    }
}
