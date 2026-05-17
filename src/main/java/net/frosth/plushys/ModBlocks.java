package net.frosth.plushys;

import net.frosth.plushys.block.PlushieBlock;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.HashMap;
import java.util.Map;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(BuiltInRegistries.BLOCK, PlushysMod.MODID);

    public static final Map<String, DeferredHolder<Block, Block>> PLUSHIES = new HashMap<>();

    // ==================== REGISTRO DE PELUCHES ====================

    public static final DeferredHolder<Block, Block> POMPOMPURIN = BLOCKS.register("pompompurin",
            () -> new PlushieBlock(
                    BlockBehaviour.Properties.of().strength(0.5f).sound(SoundType.WOOL).noOcclusion(),
                    Block.box(3, 0, 3, 13, 10, 13),
                    ModSounds.PLUSH_NOISE.get()
            )
    );

    public static final DeferredHolder<Block, Block> USAHANA = BLOCKS.register("usahana",
            () -> new PlushieBlock(
                    BlockBehaviour.Properties.of().strength(0.5f).sound(SoundType.WOOL).noOcclusion(),
                    Block.box(3, 0, 3, 13, 10, 13),
                    ModSounds.PLUSH_NOISE.get()
            )
    );

    public static final DeferredHolder<Block, Block> CINNAMONROLL = BLOCKS.register("cinnamonroll",
            () -> new PlushieBlock(
                    BlockBehaviour.Properties.of().strength(0.5f).sound(SoundType.WOOL).noOcclusion(),
                    Block.box(3, 0, 3, 13, 10, 13),
                    ModSounds.PLUSH_NOISE.get()
            )
    );

    public static final DeferredHolder<Block, Block> HELLOKITTY = BLOCKS.register("hellokitty",
            () -> new PlushieBlock(
                    BlockBehaviour.Properties.of().strength(0.5f).sound(SoundType.WOOL).noOcclusion(),
                    Block.box(3, 0, 3, 13, 10, 13),
                    ModSounds.PLUSH_NOISE.get()
            )
    );

    public static final DeferredHolder<Block, Block> KEROPPI = BLOCKS.register("keroppi",
            () -> new PlushieBlock(
                    BlockBehaviour.Properties.of().strength(0.5f).sound(SoundType.WOOL).noOcclusion(),
                    Block.box(3, 0, 3, 13, 10, 13),
                    ModSounds.PLUSH_NOISE.get()
            )
    );

    public static final DeferredHolder<Block, Block> KUROMI = BLOCKS.register("kuromi",
            () -> new PlushieBlock(
                    BlockBehaviour.Properties.of().strength(0.5f).sound(SoundType.WOOL).noOcclusion(),
                    Block.box(3, 0, 3, 13, 10, 13),
                    ModSounds.PLUSH_NOISE.get()
            )
    );

    public static final DeferredHolder<Block, Block> MYMELODY = BLOCKS.register("mymelody",
            () -> new PlushieBlock(
                    BlockBehaviour.Properties.of().strength(0.5f).sound(SoundType.WOOL).noOcclusion(),
                    Block.box(3, 0, 3, 13, 10, 13),
                    ModSounds.PLUSH_NOISE.get()
            )
    );

    public static final DeferredHolder<Block, Block> POCHACCO = BLOCKS.register("pochacco",
            () -> new PlushieBlock(
                    BlockBehaviour.Properties.of().strength(0.5f).sound(SoundType.WOOL).noOcclusion(),
                    Block.box(3, 0, 3, 13, 10, 13),
                    ModSounds.PLUSH_NOISE.get()
            )
    );

    public static final DeferredHolder<Block, Block> YUYACAT = BLOCKS.register("yuyacat",
            () -> new PlushieBlock(
                    BlockBehaviour.Properties.of().strength(0.5f).sound(SoundType.WOOL).noOcclusion(),
                    Block.box(3, 0, 3, 13, 10, 13),
                    ModSounds.PLUSH_NOISE.get()
            )
    );

    public static final DeferredHolder<Block, Block> GONZA = BLOCKS.register("gonza",
            () -> new PlushieBlock(
                    BlockBehaviour.Properties.of().strength(0.6f).sound(SoundType.WOOL).noOcclusion(),
                    Block.box(2, 0, 2, 14, 18, 14),
                    ModSounds.PLUSH_NOISE.get()
            )
    );

    public static final DeferredHolder<Block, Block> SMILEY = BLOCKS.register("smiley",
            () -> new PlushieBlock(
                    BlockBehaviour.Properties.of().strength(0.6f).sound(SoundType.WOOL).noOcclusion(),
                    Block.box(2, 0, 2, 14, 20, 14),
                    ModSounds.GEMI.get()
            )
    );

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
