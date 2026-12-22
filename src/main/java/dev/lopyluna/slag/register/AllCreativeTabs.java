package dev.lopyluna.slag.register;

import dev.lopyluna.slag.SlagEmbers;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

import static dev.lopyluna.slag.SlagEmbers.REGISTER;

@SuppressWarnings("unused")
public class AllCreativeTabs {
    public static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(BASE_TAB.getKey())) {
            for (var fluid : AllFluids.HIDDEN) event.remove(new ItemStack(fluid.getSource().getBucket()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
    }

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BASE_TAB = REGISTER.creativeTab().register("base_tab", () -> CreativeModeTab.builder()
            .title(Component.translatableWithFallback("itemGroup." + SlagEmbers.MOD_ID + ".base", SlagEmbers.NAME))
            .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
            .icon(AllItems.DEEP_ALLOY::asStack)
            .build());

    public static void register() {}
}
