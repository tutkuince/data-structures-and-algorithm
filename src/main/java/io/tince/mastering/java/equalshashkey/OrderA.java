package io.tince.mastering.java.equalshashkey;

import java.util.Objects;

/**
 * Entity-like class whose equality is based on a business key (orderNo).
 * orderNo is final and set at creation, so hashCode never changes,
 * even after the database assigns an id. Safe to use in HashSet and HashMap.
 */
public class OrderA {
    Long id;
    final String orderNo;

    public OrderA(String orderNo) {
        this.orderNo = orderNo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OrderA orderA)) return false;
        return Objects.equals(orderNo, orderA.orderNo);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(orderNo);
    }
}
