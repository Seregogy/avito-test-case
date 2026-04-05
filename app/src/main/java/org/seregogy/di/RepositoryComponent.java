package org.seregogy.di;

import org.jooq.DSLContext;
import org.seregogy.data.mapper.*;
import org.seregogy.data.repository.*;
import org.seregogy.domain.repository.*;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class RepositoryComponent {

    @Bean
    public UserRepository userRepository(
            DSLContext context,
            UserMapper userMapper,
            RoomMapper roomMapper,
            SlotMapper slotMapper
    ) {
        return UserRepositoryImpl.builder()
                .context(context)
                .userMapper(userMapper)
                .roomMapper(roomMapper)
                .slotMapper(slotMapper)
                .build();
    }

    @Bean
    public BookingRepository bookingRepository(
            DSLContext context,
            UserMapper userMapper,
            SlotMapper slotMapper,
            BookingMapper bookingMapper
    ) {
        return BookingRepositoryImpl.builder()
                .context(context)
                .userMapper(userMapper)
                .slotMapper(slotMapper)
                .bookingMapper(bookingMapper)
                .build();
    }

    @Bean
    public RoomRepository roomRepository(
            DSLContext context,
            RoomMapper roomMapper
    ) {
        return RoomRepositoryImpl.builder()
                .context(context)
                .roomMapper(roomMapper)
                .build();
    }

    @Bean
    public SlotRepository slotRepository(
        DSLContext context,
        SlotMapper slotMapper
    ) {
        return SlotRepositoryImpl.builder()
                .context(context)
                .slotMapper(slotMapper)
                .build();
    }

    @Bean
    public ScheduleRepository scheduleRepository(
            DSLContext context,
            ScheduleMapper scheduleMapper
    ) {
        return ScheduleRepositoryImpl.builder()
                .context(context)
                .scheduleMapper(scheduleMapper)
                .build();
    }
}
