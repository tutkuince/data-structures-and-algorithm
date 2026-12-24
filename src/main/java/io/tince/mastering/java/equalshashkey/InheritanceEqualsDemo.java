package io.tince.mastering.java.equalshashkey;

import java.util.*;

public class InheritanceEqualsDemo {
    static class Point {
        final int x, y;
        Point(int x, int y) { this.x = x; this.y = y; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Point p)) return false;
            return x == p.x && y == p.y;
        }

        @Override
        public int hashCode() { return Objects.hash(x, y); }
    }

    static class ColorPoint extends Point {
        final String color;
        ColorPoint(int x, int y, String color) {
            super(x, y);
            this.color = color;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof ColorPoint c)) return false;
            return super.equals(o) && Objects.equals(color, c.color);
        }
        // hashCode not overridden
    }

    public static void main(String[] args) {
        Point p = new Point(1, 2);
        ColorPoint cp = new ColorPoint(1, 2, "red");

        System.out.println(p.equals(cp));   // (1)
        System.out.println(cp.equals(p));   // (2)

        Set<Point> set = new HashSet<>();
        set.add(p);
        System.out.println(set.contains(cp)); // (3)
    }
}