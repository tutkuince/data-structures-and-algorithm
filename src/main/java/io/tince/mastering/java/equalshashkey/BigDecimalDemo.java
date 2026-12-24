package io.tince.mastering.java.equalshashkey;

import java.math.BigDecimal;
import java.util.*;

public class BigDecimalDemo {
    public static void main(String[] args) {
        BigDecimal a = new BigDecimal("2.0");
        BigDecimal b = new BigDecimal("2.00");

        System.out.println(a.equals(b));                   // (1)
        System.out.println(a.compareTo(b));                // (2)
        System.out.println(a.hashCode() == b.hashCode());  // (3)

        Set<BigDecimal> hashSet = new HashSet<>(List.of(a, b));
        System.out.println(hashSet.size());                // (4)

        Set<BigDecimal> treeSet = new TreeSet<>(List.of(a, b));
        System.out.println(treeSet.size());                // (5)
    }
}
