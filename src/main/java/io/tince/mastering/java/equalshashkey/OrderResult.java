package io.tince.mastering.java.equalshashkey;

import java.util.HashSet;
import java.util.Set;

public class OrderResult {
    static void main() {
//        orderA();
        orderB();
    }

    private static void orderA() {
        Set<OrderA> set = new HashSet<>();
        OrderA o = new OrderA("ORD-1");
        set.add(o);
        o.id = 1L;
        System.out.println(set.contains(o));

        Set<OrderA> fresh = new HashSet<>();
        fresh.add(new OrderA("ORD-2"));
        fresh.add(new OrderA("ORD-3"));
        System.out.println(fresh.size());
    }

    private static void orderB() {
        Set<OrderB> set = new HashSet<>();
        OrderB o = new OrderB();
        set.add(o);                          // id == null here
        o.id = 1L;                           // simulates persist()
        System.out.println(set.contains(o)); // expected: true

        Set<OrderB> fresh = new HashSet<>();
        fresh.add(new OrderB());             // id == null
        fresh.add(new OrderB());             // id == null, a different order
        System.out.println(fresh.size());    // expected: 2
    }
}
