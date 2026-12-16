package com.ailearning.settingsservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreatorSettingsResponse {
    private Long id;
    private Long userId;
    private Boolean aiActivity;
    private Boolean contentPublishing;
    private Boolean performanceInsights;
    private Boolean systemNotifications;
    private String startPage;
    private Boolean analyticsSuggestions;
}
