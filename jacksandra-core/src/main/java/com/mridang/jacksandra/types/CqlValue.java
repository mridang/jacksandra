package com.mridang.jacksandra.types;

/**
 * A value of a CQL type that can describe itself.
 */
public abstract sealed class CqlValue permits CqlAscii {

    /**
     * Describes this value.
     *
     * @return a short description of the value.
     */
    public String describe() {
        return "value";
    }
}
