package com.icsin.prayer.studio.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "dua")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Dua {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String arabic;

    @Column(nullable = false, length = 500)
    private String transliteration;

    // Store translations as JSON
    @Column(columnDefinition = "jsonb")
    @Convert(converter = TranslationConverter.class)
    private List<TranslationData> translations;

    @Column(nullable = false)
    private String posture;   // e.g., RUKU, SUJOOD, TASHAHHUD

    @Column(nullable = false)
    private String category;  // e.g., PILLAR, SUNNAH_MUAKKADAH, OPTIONAL_QURANIC

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(columnDefinition = "text[]")
    private List<String> tags;

    @OneToMany(mappedBy = "dua", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HadithReference> hadithReferences;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}