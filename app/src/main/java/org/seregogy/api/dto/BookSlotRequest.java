package org.seregogy.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Data
public class BookSlotRequest {
    private UUID slotId;
    private Boolean createConferenceLink;
}
