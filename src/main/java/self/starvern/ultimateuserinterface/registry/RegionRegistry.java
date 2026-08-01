package self.starvern.ultimateuserinterface.registry;

import org.bukkit.NamespacedKey;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.UUI;
import self.starvern.ultimateuserinterface.gui.region.GuiRegion;
import self.starvern.ultimateuserinterface.item.ItemTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RegionRegistry
{
    private final Map<NamespacedKey, RegionFactory> factories = new HashMap<>();

    private final UUI api;

    public RegionRegistry(UUI api)
    {
        this.api = api;
    }

    public void register(NamespacedKey key, RegionFactory factory)
    {
        factories.put(key, factory);
    }

    public @Nullable GuiRegion build(NamespacedKey key, String id, ItemTemplate template, List<Integer> slots)
    {
        @Nullable RegionFactory factory = factories.get(key);
        if (factory == null)
            return null;

        return factory.create(id, template, slots);
    }

    public @Nullable GuiRegion build(String namespacedString, String id, ItemTemplate template, List<Integer> slots)
    {
        return this.build(this.api.rebuildKey(namespacedString), id, template, slots);
    }

    @FunctionalInterface
    public interface RegionFactory
    {
        GuiRegion create(String id, ItemTemplate template, List<Integer> slots);
    }
}
