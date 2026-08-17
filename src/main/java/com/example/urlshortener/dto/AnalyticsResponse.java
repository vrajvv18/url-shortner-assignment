package com.example.urlshortener.dto;

import java.time.Instant;

public record AnalyticsResponse(
        String shortCode,
        long totalClicks,
        long uniqueVisitors,
        Instant lastClickedAt,
        String status
) {}
