package com.autovw.burgermod.neoforge.datagen;

import com.autovw.burgermod.common.BurgerMod;
import com.autovw.burgermod.neoforge.datagen.providers.*;
import net.minecraft.core.registries.Registries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

import static com.autovw.burgermod.common.BurgerMod.MOD_ID;

/**
 * @author Autovw
 */
@EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)
public class ModDataGenerator
{
    private ModDataGenerator()
    {
    }

    @SuppressWarnings("unused")
    @SubscribeEvent
    public static void onGatherData(final GatherDataEvent.Client event)
    {
        event.addProvider(ModItemTagsProvider::new);
        event.addProvider(ModLootModifierProvider::new);
        event.addProvider(ModModelProvider::new);
    }

    @SubscribeEvent
    public static void onGatherDataRegistryEntries(final GatherDataRegistryEntriesEvent event)
    {
        event.gatherFor(BurgerMod.MOD_ID)
                .add(ModRecipeProvider.create())
                .add(Registries.ADVANCEMENT, ModAdvancementProvider.create());
    }
}
