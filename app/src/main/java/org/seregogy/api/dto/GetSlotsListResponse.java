package org.seregogy.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.seregogy.domain.entity.slot.Slot;

import java.util.List;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class GetSlotsListResponse {
    private List<Slot> slots;
}
