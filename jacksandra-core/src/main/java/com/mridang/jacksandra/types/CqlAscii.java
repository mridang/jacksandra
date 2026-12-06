package com.mridang.jacksandra.types;

import java.io.Serializable;
import java.util.Objects;

/**
 * An ASCII string, as stored in a CQL ascii column.
 */
public class CqlAscii extends CqlValue implements Serializable {

    public static final int MAX_SIZE = 255;

    private final String string;

    public CqlAscii(CharSequence string) {
        this.string = string == null ? null : string.toString();
    }

    public static CqlAscii valueOf(String s) {
        return new CqlAscii(s);
    }

    boolean isEmpty() {
        return string == null || string.isEmpty();
    }

    private String rawValue() {
        return string;
    }

    public String getString() {
        return string;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CqlAscii)) return false;

        CqlAscii cqlAscii = (CqlAscii) o;

        return Objects.equals(string, cqlAscii.string);
    }

    @Override
    public int hashCode() {
        return string != null ? string.hashCode() : 0;
    }

    @Override
    public String toString() {
        return string;
    }
}
