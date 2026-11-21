package me.ducklifee.bettervanilla;

import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.Compostable;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;

public final class ItemComponentBuilder {
    private final DataComponentMap.Builder components = DataComponentMap.builder();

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

    public void applyTo(DataComponentMap.Builder builder) {
        // Add all components to the provided builder
        builder.addAll(components.build());
    }
}