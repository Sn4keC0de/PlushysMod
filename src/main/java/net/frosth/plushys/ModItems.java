package net.frosth.plushys;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;   // ← Importante

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(BuiltInRegistries.ITEM, PlushysMod.MODID);


    public static final DeferredHolder<Item, Item> POMPOMPURIN = ITEMS.register("pompompurin",
            () -> new PlushieItem(ModBlocks.POMPOMPURIN.get(), new Item.Properties().stacksTo(64))
    );

    public static final DeferredHolder<Item, Item> USAHANA = ITEMS.register("usahana",
            () -> new PlushieItem(ModBlocks.USAHANA.get(), new Item.Properties().stacksTo(64))
    );

    public static final DeferredHolder<Item, Item> CINNAMONROLL = ITEMS.register("cinnamonroll",
            () -> new PlushieItem(ModBlocks.CINNAMONROLL.get(), new Item.Properties().stacksTo(64))
    );

    public static final DeferredHolder<Item, Item> HELLOKITTY = ITEMS.register("hellokitty",
            () -> new PlushieItem(ModBlocks.HELLOKITTY.get(), new Item.Properties().stacksTo(64))
    );

    public static final DeferredHolder<Item, Item> GONZA = ITEMS.register("gonza",
            () -> new PlushieItem(ModBlocks.GONZA.get(), new Item.Properties()
                    .stacksTo(1)
                    .rarity(Rarity.EPIC)
                    .fireResistant())
    );

    public static final DeferredHolder<Item, Item> KEROPPI = ITEMS.register("keroppi",
            () -> new PlushieItem(ModBlocks.KEROPPI.get(), new Item.Properties().stacksTo(64))
    );

    public static final DeferredHolder<Item, Item> KUROMI = ITEMS.register("kuromi",
            () -> new PlushieItem(ModBlocks.KUROMI.get(), new Item.Properties().stacksTo(64))
    );

    public static final DeferredHolder<Item, Item> MYMELODY = ITEMS.register("mymelody",
            () -> new PlushieItem(ModBlocks.MYMELODY.get(), new Item.Properties().stacksTo(64))
    );

    public static final DeferredHolder<Item, Item> POCHACCO = ITEMS.register("pochacco",
            () -> new PlushieItem(ModBlocks.POCHACCO.get(), new Item.Properties().stacksTo(64))
    );

    public static final DeferredHolder<Item, Item> YUYACAT = ITEMS.register("yuyacat",
            () -> new PlushieItem(ModBlocks.YUYACAT.get(), new Item.Properties().stacksTo(64))
    );

    public static final DeferredHolder<Item, Item> SMILEY = ITEMS.register("smiley",
            () -> new PlushieItem(ModBlocks.SMILEY.get(), new Item.Properties()
                    .stacksTo(1)
                    .rarity(Rarity.EPIC)
                    .fireResistant())
    );

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}