package self.starvern.ultimateuserinterface.events;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.api.*;
import self.starvern.ultimateuserinterface.gui.GuiItem;

public class GuiListener implements Listener
{
    @EventHandler
    public void GuiClickEvent(GuiClickEvent event)
    {
        @Nullable GuiItem item = event.getItem();
        if (item == null)
            return;

        item.executeActions(event);
    }

    @EventHandler
    public void GuiDragEvent(GuiDragEvent event)
    {
        for (GuiItem item : event.getItems())
            item.executeActions(event);
    }

    @EventHandler
    public void GuiOpenEvent(GuiOpenEvent event)
    {
        event.getContext().getOpenPage().executeActions(event);
    }

    @EventHandler
    public void GuiCloseEvent(GuiCloseEvent event)
    {
        event.getContext().getOpenPage().executeActions(event);
    }

    @EventHandler
    public void GuiTickEvent(GuiTickEvent event)
    {
        event.getContext().getOpenPage().executeActions(event);
    }

    @EventHandler
    public void GuiCustomEvent(GuiCustomEvent event)
    {
        event.getContext().getOpenPage().executeActions(event);
    }
}
