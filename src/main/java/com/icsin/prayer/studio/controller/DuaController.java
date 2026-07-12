package com.icsin.prayer.studio.controller;

import com.icsin.prayer.studio.dto.DuaRequestDto;
import com.icsin.prayer.studio.dto.DuaResponseDto;
import com.icsin.prayer.studio.entity.Dua;
import com.icsin.prayer.studio.service.DuaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Tag(name = "Duas")
@RestController
@RequestMapping("/api/duas")
@RequiredArgsConstructor
public class DuaController {
    private final DuaService duaService;

    @PostMapping
    public ResponseEntity<DuaResponseDto> create(@Valid @RequestBody DuaRequestDto request) {
        Dua dua = DuaRequestDto.to(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(DuaResponseDto.from(duaService.createDua(dua)));
    }

    @GetMapping
    public ResponseEntity<List<DuaResponseDto>> getAll(
            @RequestParam(required = false) String posture,
            @RequestParam(required = false) String category) {
        List<Dua> duas = duaService.listAllDuas(posture, category);
        return ResponseEntity.ok(duas.stream().map(DuaResponseDto::from).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DuaResponseDto> getById(@PathVariable UUID id) {
        Dua dua = duaService.getDuaById(id).orElseThrow(() -> new EntityNotFoundException("Entity not found by id: " + id));
        return ResponseEntity.ok(DuaResponseDto.from(dua));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DuaResponseDto> update(@PathVariable UUID id, @Valid @RequestBody DuaRequestDto request) {
        Dua dua = duaService.updateDua(id, request);
        return ResponseEntity.ok(DuaResponseDto.from(dua));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        duaService.deleteDua(id);
        return ResponseEntity.noContent().build();
    }
}