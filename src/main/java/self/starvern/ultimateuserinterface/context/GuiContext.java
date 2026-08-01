package self.starvern.ultimateuserinterface.context;

import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import self.starvern.ultimateuserinterface.gui.Gui;
import self.starvern.ultimateuserinterface.gui.GuiPage;

import java.util.logging.Logger;

public class GuiContext
{
    private final Gui openGui;
    private final GuiPage openPage;
    private Player player;

    public GuiContext(Gui openGui, GuiPage openPage, Player player)
    {
        this.openGui = openGui;
        this.openPage = openPage;
        this.player = player;
    }

    /**
     * @return The {@link OfflinePlayer} this context is for.
     * @since 0.8.0
     */
    public Player getPlayer()
    {
        return this.player;
    }

    /**
     * @param player The {@link Player} to use this context for.
     * @since 0.8.0
     */
    public void setPlayer(Player player)
    {
        this.player = player;
    }

    /**
     * @return The {@link Gui} that's currently open.
     * @since 0.8.0
     */
    public Gui getOpenGui()
    {
        return this.openGui;
    }

    /**
     * @return The {@link GuiPage} that's currently open.
     * @since 0.8.0
     */
    public GuiPage getOpenPage()
    {
        return this.openPage;
    }

    /**
     * @return The {@link Logger} from this context's {@link Gui}.
     * @since 0.8.0
     */
    public Logger getLogger()
    {
        return this.openGui.getLogger();
    }

    public void open(Player player)
    {
        player.openInventory(this.openPage.getInventory());
    }
}
