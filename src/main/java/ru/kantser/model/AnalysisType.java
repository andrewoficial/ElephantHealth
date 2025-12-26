// src/main/java/ru/kantser/model/AnalysisType.java
package ru.kantser.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class AnalysisType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String units;  // e.g. "мкМЕ/мл"
    
    @ManyToOne
    private Category category;
}