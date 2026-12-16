package io.tince.mastering.java.equalshashkey;

import java.util.HashSet;
import java.util.Set;

public class DefaultEqualsDemo {
    static class QueryKey {
        final String tckn;
        final String productCode;
        QueryKey(String tckn, String productCode) {
            this.tckn = tckn;
            this.productCode = productCode;
        }
    }

    public static void main(String[] args) {
        QueryKey a = new QueryKey("123", "KMH");
        QueryKey b = new QueryKey("123", "KMH");
        QueryKey c = a;

        System.out.println(a == b);        // (1)
        System.out.println(a.equals(b));   // (2)
        System.out.println(a.equals(c));   // (3)
        System.out.println(a.hashCode() == b.hashCode()); // (4)

        Set<QueryKey> set = new HashSet<>();
        set.add(a);
        set.add(b);
        set.add(c);
        System.out.println(set.size());    // (5)
    }
}
