package org.xmicha1234x.openbyte.item;

import net.minecraft.server.dedicated.DedicatedPlayerList;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.xmicha1234x.openbyte.OpenByte;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(OpenByte.MODID);

    public static final DeferredItem<Item> ram = ITEMS.registerSimpleItem("ram");

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
