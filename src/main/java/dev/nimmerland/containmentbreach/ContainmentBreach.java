package dev.nimmerland.containmentbreach;
import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTabs;
@Mod("missingno")
public class ContainmentBreach {
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("missingno");
    public static final java.util.function.Supplier<Item> MISSINGNOITE = ITEMS.register("missingnoite", ContainmentBreach::newStone);
    public static final java.util.function.Supplier<Item> ADMIN_STONE = ITEMS.register("missingnoite_admin", ContainmentBreach::newStone);
    private static Item newStone() {
        try {
            return (Item) Class.forName("com.github.yajatkaul.mega_showdown.item.custom.mega.MegaStone")
                .getConstructor(Item.Properties.class).newInstance(new Item.Properties().stacksTo(1));
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot construct Mega Showdown stone", e);
        }
    }
    public ContainmentBreach(IEventBus bus) {
        ITEMS.register(bus);
        bus.addListener(this::components);
        bus.addListener(this::creative);
        bus.addListener(this::setup);
    }
    @SuppressWarnings("unchecked")
    private static <T> DataComponentType<T> component(String id) {
        return (DataComponentType<T>) java.util.Objects.requireNonNull(BuiltInRegistries.DATA_COMPONENT_TYPE.get(ResourceLocation.parse(id)), id);
    }
    private void components(ModifyDefaultComponentsEvent event) {
        configureStone(event, MISSINGNOITE.get(), "missingnoite");
        configureStone(event, ADMIN_STONE.get(), "missingnoite_admin");
    }
    private void configureStone(ModifyDefaultComponentsEvent event, Item item, String path) {
        event.modify(item, builder -> {
            builder.set(ContainmentBreach.<String>component("mega_showdown:registry_type_component"), "mega");
            builder.set(ContainmentBreach.<ResourceLocation>component("mega_showdown:registry_location_component"), ResourceLocation.fromNamespaceAndPath("missingno", path));
        });
    }
    private void creative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().location().equals(ResourceLocation.parse("mega_showdown:mega_tab")) || event.getTabKey().equals(CreativeModeTabs.INGREDIENTS)) event.accept(MISSINGNOITE.get());
    }
    private void setup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            try {
                Class<?> manager = Class.forName("com.cobblemon.mod.common.pokemon.helditem.CobblemonHeldItemManager");
                manager.getMethod("registerRemap", Item.class, String.class).invoke(manager.getField("INSTANCE").get(null), MISSINGNOITE.get(), "missingnoite");
                manager.getMethod("registerRemap", Item.class, String.class).invoke(manager.getField("INSTANCE").get(null), ADMIN_STONE.get(), "missingnoiteadmin");
            } catch (ReflectiveOperationException e) {
                throw new IllegalStateException("Containment Breach: MissingNoite battle mapping failed", e);
            }
        });
    }
}
