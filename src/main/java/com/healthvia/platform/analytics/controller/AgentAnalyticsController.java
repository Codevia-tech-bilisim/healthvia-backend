package com.healthvia.platform.analytics.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.healthvia.platform.analytics.dto.CEODashboardDtos;
import com.healthvia.platform.analytics.service.CEODashboardService;
import com.healthvia.platform.common.dto.ApiResponse;
import com.healthvia.platform.common.util.SecurityUtils;

import lombok.RequiredArgsConstructor;

/**
 * Self-service analytics for the signed-in agent. Unlike {@code /api/analytics/ceo/**}
 * (manager-only, company-wide), this exposes only the caller's own performance row,
 * so agents can see their personal stats without access to team-wide figures.
 */
@RestController
@RequestMapping("/api/analytics/me")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('SUPERADMIN', 'CEO', 'ADMIN', 'AGENT')")
public class AgentAnalyticsController {

    private final CEODashboardService service;

    @GetMapping("/performance")
    public ApiResponse<CEODashboardDtos.AgentPerformance> myPerformance(
            @RequestParam(defaultValue = "month") String range) {
        String myId = SecurityUtils.getCurrentUserIdOrNull();
        CEODashboardDtos.AgentPerformance mine = service.getAgentLeaderboard(range).stream()
                .filter(a -> a.getAgentId() != null && a.getAgentId().equals(myId))
                .findFirst()
                .orElse(null);
        return ApiResponse.success(mine);
    }
}
