package lab5.common.models;

import java.io.Serializable;

/**
 * Класс координат билета.
 */
public class Coordinates implements Serializable {
    private long x; // Значение должно быть больше -618
    private int y;

    public Coordinates(long x, int y) {
        this.x = x;
        this.y = y;
    }

    public long getX() { return x; }
    public int getY() { return y; }

    @Override
    public String toString() { return x + ";" + y; }
}
