package com.example.examplemod.item;
import com.example.examplemod.ThePossessiveKnocker; import net.minecraft.world.item.Item; import net.minecraftforge.registries.DeferredRegister; import net.minecraftforge.registries.ForgeRegistries; import net.minecraftforge.registries.RegistryObject;
public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(
                    ForgeRegistries.ITEMS,
                    ThePossessiveKnocker.MOD_ID
            );

    public static final RegistryObject<Item> KNOCKER_JOURNAL =
            ITEMS.register(
                    "knocker_journal",
                    () -> new KnockerJournalItem(
                            new Item.Properties().stacksTo(1)
                    )
            );

    private ModItems() {
    }
}