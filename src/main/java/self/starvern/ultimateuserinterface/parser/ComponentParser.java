package self.starvern.ultimateuserinterface.parser;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;

/**
 * <p>
 *     Uses {@link MiniMessage} for color formatting.
 * </p>
 * @since 0.8.0
 */
public class ComponentParser
{
    /**
     * @param input The input to parse {@link MiniMessage} colors on.
     * @return The parsed {@link Component}.
     * @since 0.8.0
     */
    public static Component parse(String input)
    {
        return MiniMessage.miniMessage().deserialize(input);
    }
}
