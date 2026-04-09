package com.magicapplefinal;

import net.fabricmc.api.ModInitializer;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MagicAppleFinalMod implements ModInitializer {
    public static final String MOD_ID = "magic-apple-final";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final FoodComponent MAGIC_APPLE_FOOD = new FoodComponent.Builder()
            .nutrition(4)
            .saturationModifier(0.3f)
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 600, 1), 1.0f)
            .build();

    public static final Item MAGIC_APPLE = new Item(new Item.Settings().food(MAGIC_APPLE_FOOD));

    @Override
    public void onInitialize() {
        Registry.register(Registries.ITEM, Identifier.of(MOD_ID, "magic_apple"), MAGIC_APPLE);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(content -> {
            content.add(MAGIC_APPLE);
        });

        LOGGER.info("Magic Apple Final mod initialized! Magic Apple gives Speed II for 30 seconds when eaten.");
    }
}
