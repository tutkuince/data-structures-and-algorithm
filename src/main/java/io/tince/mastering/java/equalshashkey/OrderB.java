package io.tince.mastering.java.equalshashkey;

/**
 * Entity-like class without a business key: equality is based on the database id.
 * - equals: unsaved orders (id == null) are equal only to themselves.
 * - hashCode: constant per class, because id changes after persist()
 *   and would otherwise move the entry to a different bucket.
 * Trade-off: all instances share one bucket, so this is fine for small
 * collections only.
 */
public class OrderB {
    Long id;

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof OrderB other)) return false;
        return id != null && id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
