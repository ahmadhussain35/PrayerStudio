package com.icsin.prayer.studio.dto;

import com.icsin.prayer.studio.entity.Dua;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Data
@Builder
public class DuaRequestDto {
    @NotBlank
    private String arabic;
    @NotBlank
    private String transliteration;
    private List<@Valid TranslationDto> translations;  // TranslationDto { String language; String text; }
    @NotBlank
    private String posture;
    @NotBlank
    private String category;
    private String notes;
    private List<String> tags;
    private List<HadithReferenceDto> hadithReferences;

    public static Dua to(@Valid DuaRequestDto dto) {
        return Dua.builder()
                .arabic(dto.getArabic())
                .transliteration(dto.getTransliteration())
                .translations(dto.getTranslations().stream().map(TranslationDto::from).toList())
                .posture(dto.getPosture())
                .category(dto.category)
                .notes(dto.notes)
                .tags(dto.getTags())
                .hadithReferences(dto.getHadithReferences().stream().map(HadithReferenceDto::to).toList())
                .build();
    }
}
