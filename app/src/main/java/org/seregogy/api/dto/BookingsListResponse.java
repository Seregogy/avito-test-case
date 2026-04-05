package org.seregogy.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Data
public class BookingsListResponse {
    private List<BookSlotResponse.BookedSlot> bookings;
    private Pagination pagination;

    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Data
    public static class Pagination {
        private Integer page;
        private Integer pageSize;
        private Integer total;
    }
}
