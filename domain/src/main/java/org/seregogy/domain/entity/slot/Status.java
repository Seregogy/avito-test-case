package org.seregogy.domain.entity.slot;

public enum Status {
    Busy, Free;

    public Boolean isFree() {
        return this == Free;
    }
}
