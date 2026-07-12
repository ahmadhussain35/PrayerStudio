package com.icsin.prayer.studio.dto;

import com.icsin.prayer.studio.entity.Dua;
import com.icsin.prayer.studio.entity.HadithReference;
import com.icsin.prayer.studio.entity.TranslationData;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DuaResponseDto {
    private UUID id;
    private String arabic;
    private String transliteration;
    private List<TranslationDto> translations;
    private String posture;   // e.g., RUKU, SUJOOD, TASHAHHUD
    private String category;  // e.g., PILLAR, SUNNAH_MUAKKADAH, OPTIONAL_QURANIC
    private String notes;
    private List<String> tags;
    private List<HadithReferenceDto> hadithReferences;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static DuaResponseDto from(Dua dua) {
        return DuaResponseDto.builder()
                .id(dua.getId())
                .arabic(dua.getArabic())
                .transliteration(dua.getTransliteration())
                .translations(dua.getTranslations().stream().map(TranslationDto::from).toList())
                .posture(dua.getPosture())
                .category(dua.getCategory())
                .notes(dua.getNotes())
                .tags(dua.getTags())
                .hadithReferences(dua.getHadithReferences().stream().map(HadithReferenceDto::from).toList())
                .createdAt(dua.getCreatedAt())
                .updatedAt(dua.getUpdatedAt())
                .build();
    }
}
