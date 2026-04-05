package org.seregogy.di;

import org.seregogy.domain.repository.*;
import org.seregogy.domain.service.ConferenceService;
import org.seregogy.domain.service.PasswordEncodeService;
import org.seregogy.domain.usecase.booking.BookSlotUseCase;
import org.seregogy.domain.usecase.booking.CancelBookSlotUseCase;
import org.seregogy.domain.usecase.booking.GetAllBookingsUseCase;
import org.seregogy.domain.usecase.booking.GetUserBookingsUseCase;
import org.seregogy.domain.usecase.room.CreateRoomUseCase;
import org.seregogy.domain.usecase.room.GetAllRoomsUseCase;
import org.seregogy.domain.usecase.schedule.CreateScheduleUseCase;
import org.seregogy.domain.usecase.slot.GetAllAvailableSlotsUseCase;
import org.seregogy.domain.usecase.user.CreateUserUseCase;
import org.seregogy.domain.usecase.user.LoginUserUseCase;
import org.seregogy.domain.usecase.user.RequireRoleUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseComponent {
    @Bean
    public RequireRoleUseCase requireRoleUseCase(
            UserRepository userRepository
    ) {
        return new RequireRoleUseCase(userRepository);
    }

    @Bean
    public BookSlotUseCase bookSlotUseCase(
            RequireRoleUseCase requireRoleUseCase,
            BookingRepository bookingRepository,
            SlotRepository slotRepository,
            ConferenceService conferenceService
    ) {
        return new BookSlotUseCase(
                requireRoleUseCase,
                bookingRepository,
                slotRepository,
                conferenceService
        );
    }

    @Bean
    public CancelBookSlotUseCase cancelBookSlotUseCase(
            RequireRoleUseCase requireRoleUseCase,
            BookingRepository bookingRepository,
            SlotRepository slotRepository
    ) {
        return new CancelBookSlotUseCase(
                requireRoleUseCase,
                bookingRepository,
                slotRepository
        );
    }

    @Bean
    public GetAllBookingsUseCase getAllBookingsUseCase(
            RequireRoleUseCase requireRoleUseCase,
            BookingRepository bookingRepository
    ) {
        return new GetAllBookingsUseCase(
                requireRoleUseCase,
                bookingRepository
        );
    }

    @Bean
    public GetUserBookingsUseCase getUserBookingsUseCase(
            RequireRoleUseCase requireRoleUseCase,
            BookingRepository bookingRepository
    ) {
        return new GetUserBookingsUseCase(
                requireRoleUseCase,
                bookingRepository
        );
    }

    @Bean
    public CreateRoomUseCase createRoomUseCase(
            RequireRoleUseCase requireRoleUseCase,
            RoomRepository roomRepository
    ) {
        return new CreateRoomUseCase(
                requireRoleUseCase,
                roomRepository
        );
    }

    @Bean
    public GetAllRoomsUseCase getAllRoomsUseCase(
            RoomRepository roomRepository
    ) {
        return new GetAllRoomsUseCase(roomRepository);
    }

    @Bean
    public CreateScheduleUseCase createScheduleUseCase(
            RequireRoleUseCase requireRoleUseCase,
            ScheduleRepository scheduleRepository,
            RoomRepository roomRepository,
            SlotRepository slotRepository
    ) {
        return new CreateScheduleUseCase(
                requireRoleUseCase,
                scheduleRepository,
                roomRepository,
                slotRepository
        );
    }

    @Bean
    public GetAllAvailableSlotsUseCase getAllAvailableSlotsUseCase(
            SlotRepository slotRepository
    ) {
        return new GetAllAvailableSlotsUseCase(slotRepository);
    }

    @Bean
    public CreateUserUseCase createUserUseCase(
            PasswordEncodeService passwordEncodeService,
            UserRepository userRepository
    ) {
        return new CreateUserUseCase(
                passwordEncodeService,
                userRepository
        );
    }

    @Bean
    public LoginUserUseCase loginUserUseCase(
            PasswordEncodeService passwordEncodeService,
            UserRepository userRepository
    ) {
        return new LoginUserUseCase(
                passwordEncodeService,
                userRepository
        );
    }
}
