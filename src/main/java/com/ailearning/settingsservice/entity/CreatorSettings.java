package com.ailearning.settingsservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "creator_settings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreatorSettings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "user_id", nullable = false, unique = true)
    private Long userId;

    @Column(name = "ai_activity_alerts", nullable = false)
    @Builder.Default
    private Boolean aiActivity = true;

    @Column(name = "content_publishing_alerts", nullable = false)
    @Builder.Default
    private Boolean contentPublishing = true;

    @Column(name = "performance_insights", nullable = false)
    @Builder.Default
    private Boolean performanceInsights = false;

    @Column(name = "system_notifications", nullable = false)
    @Builder.Default
    private Boolean systemNotifications = true;

    @Column(name = "start_page", nullable = false)
    @Builder.Default
    private String startPage = "Dashboard Overview";

    @Column(name = "analytics_suggestions", nullable = false)
    @Builder.Default
    private Boolean analyticsSuggestions = true;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
