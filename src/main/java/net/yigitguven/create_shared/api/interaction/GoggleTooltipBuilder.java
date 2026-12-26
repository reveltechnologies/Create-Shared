package net.yigitguven.create_shared.api.interaction;

import com.reveltechnologies.revel_lib.api.ResourceId;

import java.util.ArrayList;
import java.util.List;

/**
 * Fluent builder for Engineer's Goggles hovering tooltips.
 */
public final class GoggleTooltipBuilder {
    private final List<TooltipLine> lines = new ArrayList<>();

    public GoggleTooltipBuilder header(String text) {
        lines.add(new TooltipLine(text, false, List.of(), TooltipStyle.WHITE, 0));
        return this;
    }

    public GoggleTooltipBuilder headerTranslate(String translationKey, Object... args) {
        lines.add(new TooltipLine(translationKey, true, List.of(args), TooltipStyle.WHITE, 0));
        return this;
    }

    public GoggleTooltipBuilder text(String text, TooltipStyle style) {
        return text(text, style, 1);
    }

    public GoggleTooltipBuilder text(String text, TooltipStyle style, int indent) {
        lines.add(new TooltipLine(text, false, List.of(), style, indent));
        return this;
    }

    public GoggleTooltipBuilder translate(String key, TooltipStyle style, Object... args) {
        return translate(key, style, 1, args);
    }

    public GoggleTooltipBuilder translate(String key, TooltipStyle style, int indent, Object... args) {
        lines.add(new TooltipLine(key, true, List.of(args), style, indent));
        return this;
    }

    public GoggleTooltipBuilder stress(float impactPerRpm, float speedRpm) {
        float total = Math.abs(speedRpm) * impactPerRpm;
        text("Kinetic Stress Impact:", TooltipStyle.GRAY, 0);
        text(String.format("%.1f su (%.1f RPM)", total, Math.abs(speedRpm)), TooltipStyle.AQUA, 1);
        return this;
    }

    public GoggleTooltipBuilder capacity(float capacityPerRpm, float speedRpm) {
        float total = Math.abs(speedRpm) * capacityPerRpm;
        text("Kinetic Stress Capacity:", TooltipStyle.GRAY, 0);
        text(String.format("%.1f su (%.1f RPM)", total, Math.abs(speedRpm)), TooltipStyle.GREEN, 1);
        return this;
    }

    public GoggleTooltipBuilder fluidTank(ResourceId fluidId, int amountMb, int capacityMb) {
        text(String.format("%s: %d / %d mB", fluidId.path(), amountMb, capacityMb), TooltipStyle.AQUA, 1);
        return this;
    }

    public GoggleTooltipBuilder progress(int percent) {
        int clamped = Math.max(0, Math.min(100, percent));
        text("Progress: " + clamped + "%", TooltipStyle.YELLOW, 1);
        return this;
    }

    public GoggleTooltipBuilder blankLine() {
        lines.add(new TooltipLine("", false, List.of(), TooltipStyle.DEFAULT, 0));
        return this;
    }

    public List<TooltipLine> lines() {
        return List.copyOf(lines);
    }

    public boolean isEmpty() {
        return lines.isEmpty();
    }
}
