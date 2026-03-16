package com.chis.user_service.shared.domain;

import org.jmolecules.ddd.annotation.Entity;
import org.jmolecules.ddd.annotation.Identity;

import java.util.Objects;
import java.util.StringJoiner;

@Entity
public abstract class DomainEntity<T> {

    @Identity
    protected final T id;

    protected DomainEntity(T id) {
        if (id == null) throw new IllegalArgumentException("ID cannot be null");
        this.id = id;
    }

    public T getId() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DomainEntity<?> that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", DomainEntity.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .toString();
    }
}
