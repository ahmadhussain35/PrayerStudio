package com.icsin.prayer.studio.service;

import com.icsin.prayer.studio.dto.DuaRequestDto;
import com.icsin.prayer.studio.entity.Dua;
import com.icsin.prayer.studio.repository.DuaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
public class DuaServiceImpl implements DuaService{
    private final DuaRepository duaRepository;
    @Override
    public Dua createDua(Dua dua) {
        return duaRepository.save(dua);
    }

    @Override
    public Dua updateDua(UUID id, DuaRequestDto duaRequestDto) {
        Dua dua = duaRepository.findById(id).orElseThrow(() -> ( new EntityNotFoundException("Dua not found by uuid: "+id)));
        //update dua
        return duaRepository.save(dua);
    }

    @Override
    public void deleteDua(UUID id) {
        Dua dua = duaRepository.findById(id).orElseThrow(() -> ( new EntityNotFoundException("Dua not found by uuid: "+id)));
        //update dua
        duaRepository.delete(dua);
    }

    @Override
    public Optional<Dua> getDuaById(UUID id) {
        return duaRepository.findById(id);

    }

    @Override
    public List<Dua> listAllDuas(String posture, String category) {
        List<Specification<Dua>> specs = new ArrayList<>();
        if (posture != null && !posture.isBlank()) {
            specs.add((root, query, cb) -> cb.equal(root.get("posture"), posture));
        }
        if (category != null && !category.isBlank()) {
            specs.add((root, query, cb) -> cb.equal(root.get("category"), category));
        }

        Specification<Dua> spec = specs.isEmpty() ? null : specs.stream().reduce(Specification::and).get();

        return duaRepository.findAll(spec);
    }

    @Override
    public List<Dua> getDuasByPosture(String posture) {
        return duaRepository.findByPosture(posture);
    }
}
