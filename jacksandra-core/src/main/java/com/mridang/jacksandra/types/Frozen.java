package com.mridang.jacksandra.types;

/**
 * Marker interface used during schema introspection to deduce if the collection
 * or map type is frozen.
 *
 * @author mridang
 */
public interface Frozen {

    default String marker() {
        return "frozen";
    }

    int depth();
}
