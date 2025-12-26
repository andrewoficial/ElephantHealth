// src/main/java/ru/kantser/model/AnalysisResult.java
package ru.kantser.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class AnalysisResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;
    @Column(name = "val")
    private Double value;  // Значение анализа
    
    @ManyToOne
    private User user;
    
    @ManyToOne
    private AnalysisType type;
}