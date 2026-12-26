package net.yigitguven.create_shared.api.interaction;

import java.util.List;
import java.util.Objects;

/**
 * A single formatted line inside an Engineer's Goggles tooltip.
 */
public record TooltipLine(
        String text,
        boolean translatable,
        List<Object> args,
        TooltipStyle style,
        int indent
) {
    public TooltipLine {
        Objects.requireNonNull(text, "text");
        args = args == null ? List.of() : List.copyOf(args);
        style = style == null ? TooltipStyle.DEFAULT : style;
        if (indent < 0) {
            indent = 0;
        }
    }
}
