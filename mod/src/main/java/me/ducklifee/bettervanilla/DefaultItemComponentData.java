package me.ducklifee.bettervanilla;

import java.util.HashMap;
import java.util.Map;

import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

public final class DefaultItemComponentData {
    
    private static final Map<Item, ItemComponentBuilder> ITEM_BUILDERS = new HashMap<>();
    
    // Tools and weapons of the same material in vanilla share the same max damage
    private static final int GOLD_TOOLS_WEAPONS_MAX_DAMAGE = 750;
    private static final int SMALL_STACK_SIZE = 8;
    private static final int MEDIUM_STACK_SIZE = 32;
     
    private DefaultItemComponentData() {}

    static {
        // ============ Food ============
        item(Items.GOLDEN_APPLE).stackSize(1);
        item(Items.ENCHANTED_GOLDEN_APPLE).stackSize(1);

        item(Items.BREAD).stackSize(SMALL_STACK_SIZE);
        item(Items.BAKED_POTATO).stackSize(SMALL_STACK_SIZE);
        item(Items.GOLDEN_CARROT).stackSize(SMALL_STACK_SIZE).nutrition(8);
        item(Items.CHORUS_FRUIT).stackSize(SMALL_STACK_SIZE);
        item(Items.PUMPKIN_PIE).stackSize(SMALL_STACK_SIZE);

        // Raw meat and fish
        item(Items.PORKCHOP).stackSize(SMALL_STACK_SIZE);
        item(Items.MUTTON).stackSize(SMALL_STACK_SIZE);
        item(Items.CHICKEN).stackSize(SMALL_STACK_SIZE);
        item(Items.COD).stackSize(SMALL_STACK_SIZE);
        item(Items.SALMON).stackSize(SMALL_STACK_SIZE);
        item(Items.BEEF).stackSize(SMALL_STACK_SIZE).nutrition(2);
        item(Items.RABBIT).stackSize(SMALL_STACK_SIZE);
        item(Items.TROPICAL_FISH).stackSize(SMALL_STACK_SIZE).nutrition(2);

        // Cooked meat and fish
        item(Items.COOKED_PORKCHOP).stackSize(SMALL_STACK_SIZE).nutrition(7);
        item(Items.COOKED_MUTTON).stackSize(SMALL_STACK_SIZE);
        item(Items.COOKED_CHICKEN).stackSize(SMALL_STACK_SIZE);
        item(Items.COOKED_COD).stackSize(SMALL_STACK_SIZE);
        item(Items.COOKED_SALMON).stackSize(SMALL_STACK_SIZE).nutrition(5);
        item(Items.COOKED_BEEF).stackSize(SMALL_STACK_SIZE).nutrition(6);
        item(Items.COOKED_RABBIT).stackSize(SMALL_STACK_SIZE).nutrition(7);

        item(Items.CARROT).stackSize(MEDIUM_STACK_SIZE);
        item(Items.POTATO).stackSize(MEDIUM_STACK_SIZE);
        item(Items.BEETROOT).stackSize(MEDIUM_STACK_SIZE).nutrition(4);
        item(Items.POISONOUS_POTATO).stackSize(MEDIUM_STACK_SIZE).compostable(3);
        item(Items.MELON_SLICE).stackSize(MEDIUM_STACK_SIZE);
        item(Items.GLOW_BERRIES).stackSize(MEDIUM_STACK_SIZE);
        item(Items.APPLE).stackSize(MEDIUM_STACK_SIZE);
        item(Items.COOKIE).stackSize(MEDIUM_STACK_SIZE);
        item(Items.SWEET_BERRIES).stackSize(MEDIUM_STACK_SIZE);
        item(Items.DRIED_KELP).stackSize(MEDIUM_STACK_SIZE);
        
        item(Items.MUSHROOM_STEW).nutrition(10);
        item(Items.SUSPICIOUS_STEW).nutrition(10);
        item(Items.RABBIT_STEW).nutrition(12);
        item(Items.BEETROOT_SOUP).nutrition(10);

        item(Items.ROTTEN_FLESH).compostable(3);

        // ============ Golden tools and weapons ============
        item(Items.GOLDEN_SWORD).maxDamage(GOLD_TOOLS_WEAPONS_MAX_DAMAGE);
        item(Items.GOLDEN_PICKAXE).maxDamage(GOLD_TOOLS_WEAPONS_MAX_DAMAGE);
        item(Items.GOLDEN_SPEAR).maxDamage(GOLD_TOOLS_WEAPONS_MAX_DAMAGE);
        item(Items.GOLDEN_SHOVEL).maxDamage(GOLD_TOOLS_WEAPONS_MAX_DAMAGE);
        item(Items.GOLDEN_HOE).maxDamage(GOLD_TOOLS_WEAPONS_MAX_DAMAGE);
        item(Items.GOLDEN_AXE).maxDamage(GOLD_TOOLS_WEAPONS_MAX_DAMAGE);

        // ============ Golden armour ============
        item(Items.GOLDEN_HELMET).maxDamage(248);
        item(Items.GOLDEN_CHESTPLATE).maxDamage(336);
        item(Items.GOLDEN_LEGGINGS).maxDamage(315);
        item(Items.GOLDEN_BOOTS).maxDamage(273);
    }

    public static void register() {
        DefaultItemComponentEvents.MODIFY.register(context -> {
            ITEM_BUILDERS.forEach((item, builder) ->
                context.modify(item, components -> builder.applyTo(components)));
        });
    }

    private static ItemComponentBuilder item(Item item) {
        if (ITEM_BUILDERS.containsKey(item)) {
            throw new IllegalStateException("Item " + item + " is already declared in DefaultItemComponentData");
        }

        ItemComponentBuilder builder = new ItemComponentBuilder();
        ITEM_BUILDERS.put(item, builder);

        return builder;
    }
}
