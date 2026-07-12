package com.icsin.prayer.studio.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "translation")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TranslationData {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String language;
    private String text;
}
