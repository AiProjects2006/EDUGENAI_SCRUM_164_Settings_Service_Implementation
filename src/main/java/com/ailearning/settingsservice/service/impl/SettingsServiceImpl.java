package com.ailearning.settingsservice.service.impl;

import com.ailearning.settingsservice.dto.request.UpdateCreatorSettingsRequest;
import com.ailearning.settingsservice.dto.request.UpdateSettingsRequest;
import com.ailearning.settingsservice.dto.response.CreatorSettingsResponse;
import com.ailearning.settingsservice.dto.response.StudentSettingsResponse;
import com.ailearning.settingsservice.entity.CreatorSettings;
import com.ailearning.settingsservice.entity.StudentSettings;
import com.ailearning.settingsservice.repository.CreatorSettingsRepository;
import com.ailearning.settingsservice.repository.StudentSettingsRepository;
import com.ailearning.settingsservice.service.SettingsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SettingsServiceImpl implements SettingsService {

    private final StudentSettingsRepository settingsRepository;
    private final CreatorSettingsRepository creatorSettingsRepository;

    @Override
    @Transactional
    public StudentSettingsResponse getSettingsByUserId(Long userId) {
        StudentSettings settings = settingsRepository.findByUserId(userId)
                .orElseGet(() -> createDefaultSettings(userId));

        return mapToResponse(settings);
    }

    @Override
    @Transactional
    public StudentSettingsResponse updateSettings(Long userId, UpdateSettingsRequest request) {
        StudentSettings settings = settingsRepository.findByUserId(userId)
                .orElseGet(() -> createDefaultSettings(userId));

        if (request.getTheme() != null) {
            settings.setTheme(request.getTheme());
        }
        if (request.getAvatar() != null) {
            settings.setAvatar(request.getAvatar());
        }
        if (request.getVoiceGuidanceEnabled() != null) {
            settings.setVoiceGuidanceEnabled(request.getVoiceGuidanceEnabled());
        }
        if (request.getAmbientMusicEnabled() != null) {
            settings.setAmbientMusicEnabled(request.getAmbientMusicEnabled());
        }
        if (request.getMissionRemindersEnabled() != null) {
            settings.setMissionRemindersEnabled(request.getMissionRemindersEnabled());
        }

        StudentSettings saved = settingsRepository.save(settings);
        return mapToResponse(saved);
    }

    @Override
    @Transactional
    public CreatorSettingsResponse getCreatorSettingsByUserId(Long userId) {
        CreatorSettings settings = creatorSettingsRepository.findByUserId(userId)
                .orElseGet(() -> createDefaultCreatorSettings(userId));
        return mapCreatorToResponse(settings);
    }

    @Override
    @Transactional
    public CreatorSettingsResponse updateCreatorSettings(Long userId, UpdateCreatorSettingsRequest request) {
        CreatorSettings settings = creatorSettingsRepository.findByUserId(userId)
                .orElseGet(() -> createDefaultCreatorSettings(userId));

        if (request.getAiActivity() != null) {
            settings.setAiActivity(request.getAiActivity());
        }
        if (request.getContentPublishing() != null) {
            settings.setContentPublishing(request.getContentPublishing());
        }
        if (request.getPerformanceInsights() != null) {
            settings.setPerformanceInsights(request.getPerformanceInsights());
        }
        if (request.getSystemNotifications() != null) {
            settings.setSystemNotifications(request.getSystemNotifications());
        }
        if (request.getStartPage() != null && !request.getStartPage().isBlank()) {
            settings.setStartPage(request.getStartPage().trim());
        }
        if (request.getAnalyticsSuggestions() != null) {
            settings.setAnalyticsSuggestions(request.getAnalyticsSuggestions());
        }

        CreatorSettings saved = creatorSettingsRepository.save(settings);
        return mapCreatorToResponse(saved);
    }

    private StudentSettings createDefaultSettings(Long userId) {
        StudentSettings defaults = StudentSettings.builder()
                .userId(userId)
                .theme("daytime")
                .avatar("twemoji:boy")
                .voiceGuidanceEnabled(true)
                .ambientMusicEnabled(true)
                .missionRemindersEnabled(true)
                .build();

        return settingsRepository.save(defaults);
    }

    private CreatorSettings createDefaultCreatorSettings(Long userId) {
        CreatorSettings defaults = CreatorSettings.builder()
                .userId(userId)
                .aiActivity(true)
                .contentPublishing(true)
                .performanceInsights(false)
                .systemNotifications(true)
                .startPage("Dashboard Overview")
                .analyticsSuggestions(true)
                .build();

        return creatorSettingsRepository.save(defaults);
    }

    private StudentSettingsResponse mapToResponse(StudentSettings entity) {
        return StudentSettingsResponse.builder()
                .id(entity.getId())
                .userId(entity.getUserId())
                .theme(entity.getTheme())
                .avatar(entity.getAvatar())
                .voiceGuidanceEnabled(entity.getVoiceGuidanceEnabled())
                .ambientMusicEnabled(entity.getAmbientMusicEnabled())
                .missionRemindersEnabled(entity.getMissionRemindersEnabled())
                .build();
    }

    private CreatorSettingsResponse mapCreatorToResponse(CreatorSettings entity) {
        return CreatorSettingsResponse.builder()
                .id(entity.getId())
                .userId(entity.getUserId())
                .aiActivity(entity.getAiActivity())
                .contentPublishing(entity.getContentPublishing())
                .performanceInsights(entity.getPerformanceInsights())
                .systemNotifications(entity.getSystemNotifications())
                .startPage(entity.getStartPage())
                .analyticsSuggestions(entity.getAnalyticsSuggestions())
                .build();
    }
}
