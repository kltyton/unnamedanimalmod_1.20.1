package teamdraco.unnamedanimalmod.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import teamdraco.unnamedanimalmod.UnnamedAnimalMod;

public class UAMGroup {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, UnnamedAnimalMod.MOD_ID);
    public final static CreativeModeTab GROUP = CreativeModeTab.builder().withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> UAMItems.MARINE_IGUANA_EGG.get().getDefaultInstance())
            .title(Component.translatable("itemGroup.unnamedanimalmod"))
            .displayItems((params, output) ->
                    UAMItems.ITEMS.getEntries().forEach(h -> output.accept(h.get())))
            .build();
    public static final RegistryObject<CreativeModeTab> CREATIVE_MODE_TAB = CREATIVE_MODE_TABS.register(UnnamedAnimalMod.MOD_ID, () -> GROUP);
}
