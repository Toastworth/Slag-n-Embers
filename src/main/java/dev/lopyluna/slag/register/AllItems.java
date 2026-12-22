package dev.lopyluna.slag.register;

import com.tterrag.registrate.providers.RegistrateItemModelProvider;
import com.tterrag.registrate.util.entry.ItemEntry;
import dev.lopyluna.slag.SlagEmbers;
import dev.lopyluna.slag.content.blocks.casting.CastItem;
import dev.lopyluna.slag.content.blocks.melter.MelterBE;
import dev.lopyluna.slag.content.datagen.DualCookingRecipeBuilder;
import dev.lopyluna.slag.content.datagen.MeltingRecipeBuilder;
import dev.lopyluna.slag.content.datagen.TableCastingRecipeBuilder;
import dev.lopyluna.slag.content.items.dynamic_mold.DynamicMoldItem;
import net.createmod.catnip.data.Iterate;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.armortrim.TrimMaterial;
import net.minecraft.world.item.armortrim.TrimMaterials;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.Tags;

import java.util.ArrayList;
import java.util.List;

import static com.tterrag.registrate.providers.RegistrateRecipeProvider.has;
import static dev.lopyluna.slag.SlagEmbers.REG;
import static dev.lopyluna.slag.content.AllUtils.compressible9x;

@SuppressWarnings("unused")
public class AllItems {
    public static final int TERRACOTTA_MOLD_USES = 12;
    private static final List<ResourceKey<TrimMaterial>> VANILLA_TRIM_MATERIALS = List.of(TrimMaterials.QUARTZ, TrimMaterials.IRON, TrimMaterials.NETHERITE, TrimMaterials.REDSTONE, TrimMaterials.COPPER, TrimMaterials.GOLD, TrimMaterials.EMERALD, TrimMaterials.DIAMOND, TrimMaterials.LAPIS, TrimMaterials.AMETHYST);

    public static final ItemEntry<DynamicMoldItem> SANDSTONE_MOLD = REG.item("sandstone_mold", DynamicMoldItem::new)
            .recipe((c, p) -> ShapelessRecipeBuilder.shapeless(RecipeCategory.TOOLS, c.get(), 4)
                    .requires(Tags.Items.SANDSTONE_UNCOLORED_BLOCKS).unlockedBy("has_sandstone", has(Tags.Items.SANDSTONE_UNCOLORED_BLOCKS)).save(p, SlagEmbers.loc("crafting/" + c.getName())))
            .model((c, p) -> moldModels(c.getName(), p)).tag(AllTags.MOLDS_SINGLE)
            .register();
    public static final ItemEntry<DynamicMoldItem> TERRACOTTA_MOLD = REG.item("terracotta_mold", p -> new DynamicMoldItem(p, false, TERRACOTTA_MOLD_USES))
            .recipe((c, p) -> ShapelessRecipeBuilder.shapeless(RecipeCategory.TOOLS, c.get(), 2)
                    .requires(ItemTags.TERRACOTTA).unlockedBy("has_terracotta", has(ItemTags.TERRACOTTA)).save(p, SlagEmbers.loc("crafting/" + c.getName())))
            .model((c, p) -> moldModels(c.getName(), p)).tag(AllTags.MOLDS_REUSABLE)
            .register();
    public static final ItemEntry<DynamicMoldItem> CAST_IRON_MOLD = REG.item("cast_iron_mold", p -> new DynamicMoldItem(p, true, 0))
            .recipe((c, p) -> {
                TableCastingRecipeBuilder.create(c.get(), AllFluids.MOLTEN_CAST_IRON.getSource(), MelterBE.INGOT_SIZE)
                        .castItem(CastItem.imprint(Ingredient.of(AllTags.IMPRINTABLE)))
                        .unlockedBy("has_cast_iron", has(AllTags.itemC("ingots/cast_iron"))).save(p, SlagEmbers.loc("casting/table/cast_iron_mold"));

                MeltingRecipeBuilder.create(AllFluids.MOLTEN_CAST_IRON.getSource(), MelterBE.INGOT_SIZE, c.get())
                        .unlockedBy("has_mold", has(c.get())).save(p, SlagEmbers.loc("melting/cast_iron_mold"));
            })
            .model((c, p) -> moldModels(c.getName(), p)).tag(AllTags.MOLDS_REUSABLE)
            .register();

    public static final List<ItemEntry<DynamicMoldItem>> MOLDS = List.of(SANDSTONE_MOLD, TERRACOTTA_MOLD, CAST_IRON_MOLD);

    private static void moldModels(String name, RegistrateItemModelProvider p) {
        var castTypes = new ArrayList<>(List.of("balls", "dusts", "gems", "ingots", "nuggets", "rods", "plates"));
        for (var cast : castTypes) for (var cutout : Iterate.trueAndFalse) {
            var loc = SlagEmbers.loc("item/" + (cutout ? "cutout/" : "") + name + "/" + cast);
            p.withExistingParent(loc.getPath(), "item/generated").texture("layer0", loc);
        }
        p.withExistingParent("item/cutout/" + name, "item/generated").texture("layer0", SlagEmbers.loc("item/cutout/" + name));
        p.withExistingParent(name, "item/generated").texture("layer0", SlagEmbers.loc("item/" + name));
    }

    public static final ItemEntry<Item> CAST_IRON_INGOT = REG.item("cast_iron_ingot", Item::new)
            .recipe((c, p) -> {
                compressible9x(c, p, Ingredient.of(AllTags.itemC("ingots/cast_iron")), Ingredient.of(AllTags.itemC("storage_blocks/cast_iron")), c.get(), AllBlocks.CAST_IRON_BLOCK);
                DualCookingRecipeBuilder.create(RecipeCategory.MISC, c.get(), AllTags.itemC("ingots/iron"), Items.CHARCOAL, 1.4f)
                        .unlockedBy("has_iron", has(AllTags.itemC("ingots/iron")))
                        .save(p, SlagEmbers.loc("double_smelting/" + c.getName()));
            })
            .tag(AllTags.itemC("ingots/cast_iron"), AllTags.itemC("ingots"), ItemTags.BEACON_PAYMENT_ITEMS)
            .register();
    public static final ItemEntry<Item> CAST_IRON_NUGGET = REG.item("cast_iron_nugget", Item::new)
            .recipe((c, p) -> compressible9x(c, p,
                    Ingredient.of(AllTags.itemC("nuggets/cast_iron")), Ingredient.of(AllTags.itemC("ingots/cast_iron")),
                    c.get(), CAST_IRON_INGOT))
            .tag(AllTags.itemC("nuggets/cast_iron"), AllTags.itemC("nuggets"))
            .register();

    public static final ItemEntry<Item> ROSE_GOLD_INGOT = REG.item("rose_gold_ingot", Item::new)
            .recipe((c, p) -> {
                compressible9x(c, p, Ingredient.of(AllTags.itemC("ingots/rose_gold")), Ingredient.of(AllTags.itemC("storage_blocks/rose_gold")), c.get(), AllBlocks.ROSE_GOLD_BLOCK);
                DualCookingRecipeBuilder.create(RecipeCategory.MISC, c.get(), 2, AllTags.itemC("ingots/copper"), AllTags.itemC("ingots/gold"), 1.4f)
                        .unlockedBy("has_copper", has(AllTags.itemC("ingots/copper")))
                        .save(p, SlagEmbers.loc("double_smelting/" + c.getName()));
            })
            .tag(AllTags.itemC("ingots/rose_gold"), AllTags.itemC("ingots"), ItemTags.BEACON_PAYMENT_ITEMS)
            .register();
    public static final ItemEntry<Item> ROSE_GOLD_NUGGET = REG.item("rose_gold_nugget", Item::new)
            .recipe((c, p) -> compressible9x(c, p,
                    Ingredient.of(AllTags.itemC("nuggets/rose_gold")), Ingredient.of(AllTags.itemC("ingots/rose_gold")),
                    c.get(), ROSE_GOLD_INGOT))
            .tag(AllTags.itemC("nuggets/rose_gold"), AllTags.itemC("nuggets"))
            .register();


    public static final ItemEntry<Item> DEEP_ALLOY = REG.item("deep_alloy", Item::new)
            .recipe((c, p) -> {
                compressible9x(c, p, Ingredient.of(AllTags.itemC("ingots/deep_alloy")), Ingredient.of(AllTags.itemC("storage_blocks/deep_alloy")), c.get(), AllBlocks.DEEP_ALLOY_BLOCK);
                DualCookingRecipeBuilder.create(RecipeCategory.MISC, c.get(), AllTags.itemC("ingots/iron"), Items.POLISHED_DEEPSLATE, 1.4f)
                        .unlockedBy("has_iron", has(AllTags.itemC("ingots/iron")))
                        .save(p, SlagEmbers.loc("double_smelting/" + c.getName()));
            }).tag(AllTags.itemC("ingots/deep_alloy"), AllTags.itemC("ingots"), ItemTags.BEACON_PAYMENT_ITEMS)
            .register();

    public static List<String> testMixture(String part) {
        List<String> parts = new ArrayList<>();
        if (List.of("axe_head", "hoe_head").contains(part)) parts.add("mattock");
        if (List.of("pickaxe_head", "shovel_head").contains(part)) parts.add("prybar");
        if (List.of("shovel_head", "hoe_head").contains(part)) parts.add("graip");
        if (List.of("pickaxe_head", "axe_head").contains(part)) parts.add("mallet");

        if (List.of("pickaxe_head", "axe_head", "shovel_head").contains(part)) parts.add("hammer");
        if (List.of("hoe_head", "sword_blade", "guard").contains(part)) parts.add("scythe");
        if (List.of("pickaxe_head", "axe_head", "sword_blade").contains(part)) parts.add("maul");

        if (List.of("pickaxe_head", "axe_head", "shovel_head", "hoe_head", "sword_blade").contains(part)) parts.add("paxel");
        return parts;
    }


    public static void register() {}
}
