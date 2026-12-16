package io.tince.mastering.java.equalshashkey;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class MissingHashCodeDemo {
    static class QueryKey {
        final String tckn;
        final String productCode;
        QueryKey(String tckn, String productCode) {
            this.tckn = tckn;
            this.productCode = productCode;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof QueryKey k)) return false;
            return Objects.equals(tckn, k.tckn)
                    && Objects.equals(productCode, k.productCode);
        }

        @Override
        public int hashCode() {
            return Objects.hash(tckn, productCode);
        }
    }

    public static void main(String[] args) {
        Map<QueryKey, String> cache = new HashMap<>();
        QueryKey a = new QueryKey("123", "KMH");
        QueryKey b = new QueryKey("123", "KMH");

        System.out.println(a.equals(b));                  // (1)
        System.out.println(a.hashCode() == b.hashCode()); // (2)

        cache.put(a, "score-750");
        System.out.println(cache.get(b));                 // (3)
        System.out.println(cache.get(a));                 // (4)

        cache.put(b, "score-800");
        System.out.println(cache.size());                 // (5)
    }


}
