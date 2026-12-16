package com.ailearning.settingsservice.repository;

import com.ailearning.settingsservice.entity.CreatorSettings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CreatorSettingsRepository extends JpaRepository<CreatorSettings, Long> {
    Optional<CreatorSettings> findByUserId(Long userId);
}
