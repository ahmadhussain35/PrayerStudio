package com.icsin.prayer.studio.dto;

import com.icsin.prayer.studio.entity.TranslationData;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TranslationDto {
    private UUID id;
    private String language;
    private String text;

    public static TranslationData from(TranslationDto dto){
        return TranslationData.builder()
                .id(dto.getId()).language(dto.getLanguage()).text(dto.getText()).build();
    }
    public static TranslationDto from(TranslationData data){
        return TranslationDto.builder()
                .id(data.getId()).language(data.getLanguage()).text(data.getText()).build();
    }
}
