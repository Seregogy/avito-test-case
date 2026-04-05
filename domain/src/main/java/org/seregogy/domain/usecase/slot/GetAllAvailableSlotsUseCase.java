package org.seregogy.domain.usecase.slot;

import lombok.AllArgsConstructor;
import org.seregogy.domain.entity.slot.Slot;
import org.seregogy.domain.repository.SlotRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
public class GetAllAvailableSlotsUseCase {
    private final SlotRepository slotRepository;

    /**
     * Возвращает все доступные слоты для комнаты
     */
    public List<Slot> execute(UUID roomId, LocalDate date) {
        return slotRepository.getAllAvailable(roomId)
                .stream()
                .filter(it ->
                        it.getStatus().isFree() && it.getStart().toLocalDate().equals(date))
                .toList();
    }
}
