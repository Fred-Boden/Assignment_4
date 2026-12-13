package edu.oop.guild.seal;

import java.util.Objects;

/**
 * Seal used for Underground Market deliveries.
 */
public class GlowStoneSeal implements PackageSeal {
    @Override
    public String apply(String label) {
        Objects.requireNonNull(label, "label must not be null");
        return "◆ " + label + " ◆";
    }

    @Override
    public int durability() {
        return 12;
    }
}
