package org.seregogy.domain.usecase.slot;

import lombok.AllArgsConstructor;
import org.seregogy.domain.entity.slot.Slot;
import org.seregogy.domain.repository.SlotRepository;

import java.util.List;

@AllArgsConstructor
public class GetAllAvailableSlotsUseCase {
    private final SlotRepository slotRepository;

    /**
     * Возвращает все доступные слоты для брони
     */
    public List<Slot> execute() {
        return slotRepository.getAll()
                .stream()
                .filter(it -> it.getStatus().isFree())
                .toList();
    }
}
