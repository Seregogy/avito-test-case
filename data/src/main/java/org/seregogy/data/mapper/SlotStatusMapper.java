package org.seregogy.data.mapper;

import org.seregogy.domain.entity.slot.Status;
import org.seregogy.model.enums.SlotStatus;

public class SlotStatusMapper {
    public static SlotStatus toDb(Status status) {
        return switch (status) {
            case Busy -> SlotStatus.Busy;
            case Free -> SlotStatus.Free;
        };
    }

    public static Status toDomain(SlotStatus status) {
        return switch (status) {
            case Free -> Status.Free;
            case Busy -> Status.Busy;
        };
    }
}
