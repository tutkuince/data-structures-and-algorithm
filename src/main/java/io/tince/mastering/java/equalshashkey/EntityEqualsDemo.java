package io.tince.mastering.java.equalshashkey;

import java.util.*;

public class EntityEqualsDemo {
    static class Order {
        Long id; // @GeneratedValue gibi düşün: persist edilene kadar null

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Order other)) return false;
            return Objects.equals(id, other.id);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);
        }
    }

    public static void main(String[] args) {
        Set<Order> orders = new HashSet<>();

        Order o = new Order();   // id == null
        orders.add(o);
        o.id = 1L;               // persist() id atadı

        System.out.println(orders.contains(o)); // (1)
        System.out.println(orders.size());      // (2)

        Set<Order> fresh = new HashSet<>();
        fresh.add(new Order());  // id == null
        fresh.add(new Order());  // id == null, ayrı bir sipariş
        System.out.println(fresh.size());       // (3)
    }
}
