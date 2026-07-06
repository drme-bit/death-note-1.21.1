package death.note.items;

import death.note.DeathNote;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class Note {
    public static final Note INSTANCE = new Note();
    public static final Item NOTE = INSTANCE.register("note", Item::new, new Item.Properties());

    private Note() {
        //private constructor
    }

    public <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(DeathNote.MOD_ID, name));

        T item = itemFactory.apply(settings);

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }
}
