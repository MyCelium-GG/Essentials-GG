package my.celium.org.essentialsgg.compat;

import java.util.LinkedHashSet;
import java.util.Optional;

import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import net.minecraft.world.item.component.TooltipDisplay;

/** Calls that differ between Minecraft lines (this copy: 26.1 to 26.3). */
public final class Lines {
    private Lines() {
    }

    /** Visits every styled piece of {@code text}, without a length cap. */
    public static <T> Optional<T> visitStyled(FormattedText text, FormattedText.StyledContentConsumer<T> consumer, Style style) {
        return text.visit(consumer, style);
    }

    /** A tooltip display that hides the tooltip. */
    public static TooltipDisplay hiddenTooltip() {
        return new TooltipDisplay(true, new LinkedHashSet<>());
    }
}
