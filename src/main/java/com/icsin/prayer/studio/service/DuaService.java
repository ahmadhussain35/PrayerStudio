package com.icsin.prayer.studio.service;

import com.icsin.prayer.studio.dto.DuaRequestDto;
import com.icsin.prayer.studio.entity.Dua;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


public interface DuaService {
    Dua createDua(Dua dua);
    Dua updateDua(UUID id, DuaRequestDto dto);
    void deleteDua(UUID id);
    Optional<Dua> getDuaById(UUID id);
    List<Dua> listAllDuas(String posture, String category);
    List<Dua> getDuasByPosture(String posture);
}
