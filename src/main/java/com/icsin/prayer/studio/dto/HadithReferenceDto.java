package com.icsin.prayer.studio.dto;

import com.icsin.prayer.studio.entity.Dua;
import com.icsin.prayer.studio.entity.HadithReference;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HadithReferenceDto {
    private UUID id;
    private Dua dua;
    @NotBlank
    private String sourceBook;
    @NotBlank
    private String hadithNumber;

    private String gradingAuthority;
    @NotBlank
    private String grade;
    @NotBlank
    private String arabicText;
    @NotBlank
    private String englishText;
    private String explanation;

    public static HadithReferenceDto from(HadithReference hadithReference) {
        return HadithReferenceDto.builder()
                .id(hadithReference.getId())
                .sourceBook(hadithReference.getSourceBook())
                .hadithNumber(hadithReference.getHadithNumber())
                .gradingAuthority(hadithReference.getGradingAuthority())
                .grade(hadithReference.getGrade())
                .arabicText(hadithReference.getArabicText())
                .englishText(hadithReference.getEnglishText())
                .explanation(hadithReference.getExplanation())
                .build();
    }
    public static HadithReference to(HadithReferenceDto dto) {
        return HadithReference.builder()
                .id(dto.getId())
                .sourceBook(dto.getSourceBook())
                .hadithNumber(dto.getHadithNumber())
                .gradingAuthority(dto.getGradingAuthority())
                .grade(dto.getGrade())
                .arabicText(dto.getArabicText())
                .englishText(dto.getEnglishText())
                .explanation(dto.getExplanation())
                .build();
    }
}
