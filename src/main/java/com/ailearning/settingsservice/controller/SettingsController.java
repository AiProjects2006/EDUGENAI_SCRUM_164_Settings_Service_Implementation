package com.ailearning.settingsservice.controller;

import com.ailearning.settingsservice.dto.request.UpdateCreatorSettingsRequest;
import com.ailearning.settingsservice.dto.request.UpdateSettingsRequest;
import com.ailearning.settingsservice.dto.response.CreatorSettingsResponse;
import com.ailearning.settingsservice.dto.response.StudentSettingsResponse;
import com.ailearning.settingsservice.service.SettingsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/settings")
@RequiredArgsConstructor
@Tag(name = "User Settings", description = "Endpoints for managing student and content creator preferences")
public class SettingsController {

    private final SettingsService settingsService;

    @Operation(summary = "Get student settings by user ID", description = "Retrieves student theme, avatar, audio, and reminder preferences. Automatically creates defaults for new students.")
    @GetMapping("/user/{userId}")
    public ResponseEntity<StudentSettingsResponse> getSettings(@PathVariable Long userId) {
        return ResponseEntity.ok(settingsService.getSettingsByUserId(userId));
    }

    @Operation(summary = "Update student settings", description = "Updates student theme, avatar, audio, and reminder preferences")
    @PutMapping("/user/{userId}")
    public ResponseEntity<StudentSettingsResponse> updateSettings(
            @PathVariable Long userId,
            @Valid @RequestBody UpdateSettingsRequest request) {
        return ResponseEntity.ok(settingsService.updateSettings(userId, request));
    }

    @Operation(summary = "Get content creator settings by user ID", description = "Retrieves content creator workspace and notification preferences. Automatically creates defaults for new creators.")
    @GetMapping("/creator/{userId}")
    public ResponseEntity<CreatorSettingsResponse> getCreatorSettings(@PathVariable Long userId) {
        return ResponseEntity.ok(settingsService.getCreatorSettingsByUserId(userId));
    }

    @Operation(summary = "Update content creator settings", description = "Updates content creator workspace and notification preferences")
    @PutMapping("/creator/{userId}")
    public ResponseEntity<CreatorSettingsResponse> updateCreatorSettings(
            @PathVariable Long userId,
            @RequestBody UpdateCreatorSettingsRequest request) {
        return ResponseEntity.ok(settingsService.updateCreatorSettings(userId, request));
    }
}
