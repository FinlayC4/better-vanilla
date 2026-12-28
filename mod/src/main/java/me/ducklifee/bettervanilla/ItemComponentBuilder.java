package me.ducklifee.bettervanilla;

import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Compostable;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;

public final class ItemComponentBuilder {
    private final DataComponentMap.Builder components = DataComponentMap.builder();

    private Integer nutrition;
    private Float saturation;

    ItemComponentBuilder() {} // Package-private to prevent external instantiation

    /** Sets the item's maximum stack size. */
    public ItemComponentBuilder stackSize(int maxStackSize) {
        components.set(DataComponents.MAX_STACK_SIZE, maxStackSize);
        return this;
    }

    /** Sets the item's maximum damage (durability). */
    public ItemComponentBuilder maxDamage(int maxDamage) {
        components.set(DataComponents.MAX_DAMAGE, maxDamage);
        return this;
    }

    /** Make the item compostable by setting how many layers it fills in a composter. */
    public ItemComponentBuilder compostable(int layersToFill) {
        components.set(
            DataComponents.COMPOSTABLE,
            new Compostable(new ResolvableInt.Constant(layersToFill))
        );
        return this;
    }

    public ItemComponentBuilder nutrition(int nutrition) {
        this.nutrition = nutrition;
        return this;
    }

    public void applyTo(DataComponentMap.Builder target) {
        target.addAll(components.build());

        // Prevent setting a food component for no reason
        if (nutrition == null && saturation == null) {
            return;
        }

        FoodProperties old = target.getOrDefault(
            DataComponents.FOOD,
            new FoodProperties(0, 0, false)
        );

        target.set(DataComponents.FOOD, new FoodProperties(
            nutrition != null ? nutrition : old.nutrition(),
            saturation != null ? saturation : old.saturation(),
            old.canAlwaysEat()
        ));
    }
}