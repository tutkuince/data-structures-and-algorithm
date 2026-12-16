package io.tince.mastering.java.equalshashkey;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class MutableKeyDemo {
    static class MutableKey {
        String code;
        MutableKey(String code) { this.code = code; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof MutableKey k)) return false;
            return Objects.equals(code, k.code);
        }

        @Override
        public int hashCode() {
            return Objects.hash(code);
        }
    }

    public static void main(String[] args) {
        Map<MutableKey, String> map = new HashMap<>();
        MutableKey k = new MutableKey("A");
        map.put(k, "value");

        k.code = "B";

        System.out.println(map.get(k));                      // (1)
        System.out.println(map.containsKey(new MutableKey("A"))); // (2)
        System.out.println(map.size());                      // (3)
    }
}
