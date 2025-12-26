package ru.kantser.repository;

import ru.kantser.model.AnalysisResult;
import ru.kantser.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AnalysisResultRepository extends JpaRepository<AnalysisResult, Long> {
    List<AnalysisResult> findByUser(User user);
    List<AnalysisResult> findByTypeId(Long typeId);  // Можно уточнить с @Query если нужно: @Query("SELECT r FROM AnalysisResult r WHERE r.type.id = :typeId")
}