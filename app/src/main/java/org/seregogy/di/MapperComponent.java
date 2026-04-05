package org.seregogy.di;

import org.seregogy.data.mapper.*;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class MapperComponent {

    @Bean
    public UserMapper userMapper() {
        return new UserMapper();
    }

    @Bean
    public RoomMapper roomMapper() {
        return new RoomMapper();
    }

    @Bean
    public BookingMapper bookingMapper() {
        return new BookingMapper();
    }

    @Bean
    public SlotMapper slotMapper() {
        return new SlotMapper();
    }

    @Bean
    public ScheduleMapper scheduleMapper() {
        return new ScheduleMapper();
    }
}
