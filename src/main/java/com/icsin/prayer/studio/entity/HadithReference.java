package com.icsin.prayer.studio.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "hadith_reference")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HadithReference {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dua_id", nullable = false)
    @JsonIgnore
    private Dua dua;

    @Column(nullable = false)
    private String sourceBook;

    @Column(nullable = false)
    private String hadithNumber;

    private String gradingAuthority;
    private String grade;

    @Column(columnDefinition = "TEXT")
    private String arabicText;

    @Column(columnDefinition = "TEXT")
    private String englishText;

    @Column(columnDefinition = "TEXT")
    private String explanation;
}
