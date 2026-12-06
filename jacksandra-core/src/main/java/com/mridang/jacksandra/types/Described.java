package com.mridang.jacksandra.types;

/**
 * Something that can describe itself in words.
 */
public interface Described {

    default String describe() {
        return "described";
    }
}
