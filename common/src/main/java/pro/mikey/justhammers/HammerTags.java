package pro.mikey.justhammers;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public interface HammerTags {
    TagKey<Block> HAMMER_NO_SMASHY = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Hammers.MOD_ID, "hammer_no_smashy"));
    TagKey<Block> SPADES_NO_SMASHY = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Hammers.MOD_ID, "spades_no_smashy"));
    TagKey<Block> HATCHETS_NO_SMASHY = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Hammers.MOD_ID, "hatchets_no_smashy"));
    TagKey<Item> HAMMERS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Hammers.MOD_ID, "hammer"));
    TagKey<Item> SPADES = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Hammers.MOD_ID, "spades"));
    TagKey<Item> HATCHETS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Hammers.MOD_ID, "hatchets"));

}
