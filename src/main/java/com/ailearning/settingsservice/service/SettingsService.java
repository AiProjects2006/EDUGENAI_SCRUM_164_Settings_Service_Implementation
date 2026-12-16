package com.ailearning.settingsservice.service;

import com.ailearning.settingsservice.dto.request.UpdateCreatorSettingsRequest;
import com.ailearning.settingsservice.dto.request.UpdateSettingsRequest;
import com.ailearning.settingsservice.dto.response.CreatorSettingsResponse;
import com.ailearning.settingsservice.dto.response.StudentSettingsResponse;

public interface SettingsService {

    StudentSettingsResponse getSettingsByUserId(Long userId);

    StudentSettingsResponse updateSettings(Long userId, UpdateSettingsRequest request);

    CreatorSettingsResponse getCreatorSettingsByUserId(Long userId);

    CreatorSettingsResponse updateCreatorSettings(Long userId, UpdateCreatorSettingsRequest request);
}
