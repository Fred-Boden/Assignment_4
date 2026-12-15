package edu.oop.guild.seal;

/**
 * A realm-specific seal that wraps a package label in a decorative symbol.
 */
public interface PackageSeal {
    /**
     * Seals the given label.
     *
     * @throws NullPointerException if label is null
     */
    String apply(String label);

    int durability();
}
