package edu.oop.guild.seal;

import java.util.Objects;

/**
 * Seal used for Sky Kingdom deliveries.
 */
public class SkyRibbonSeal implements PackageSeal {
    @Override
    public String apply(String label) {
        Objects.requireNonNull(label, "label must not be null");
        return "☁ " + label + " ☁";
    }

    @Override
    public int durability() {
        return 7;
    }
}
