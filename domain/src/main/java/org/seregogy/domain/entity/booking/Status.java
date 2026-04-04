package org.seregogy.domain.entity.booking;

public enum Status {
    Active, Cancelled;

    public Boolean isCanceled() {
        return this == Cancelled;
    }
}
