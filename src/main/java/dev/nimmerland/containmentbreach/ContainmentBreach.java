package dev.nimmerland.containmentbreach;
import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.world.item.Item;
@Mod("missingno")
public class ContainmentBreach {
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("missingno");
    public static final java.util.function.Supplier<Item> MISSINGNOITE = ITEMS.register("missingnoite", () -> new Item(new Item.Properties().stacksTo(1)));
    public ContainmentBreach(IEventBus bus) { ITEMS.register(bus); }
}
