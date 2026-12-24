/*
 * Copyright 2026 The radiusward Authors
 * SPDX-License-Identifier: Apache-2.0
 */
package io.radiusward.analytics;

import io.radiusward.console.common.ConsoleModule;
import io.radiusward.console.common.Roles;
import jakarta.enterprise.context.ApplicationScoped;

/** Analytics as a module of the console; {@code console.modules.analytics.enabled=false} switches it off. */
@ApplicationScoped
public class AnalyticsModule implements ConsoleModule {

    @Override
    public String id() {
        return "analytics";
    }

    @Override
    public String label() {
        return "Analytics";
    }

    @Override
    public String path() {
        return "/analytics";
    }

    @Override
    public String role() {
        return Roles.VIEWER;
    }

    @Override
    public String group() {
        return "Monitor";
    }

    @Override
    public String icon() {
        return "analytics";
    }

    @Override
    public int order() {
        return 40;
    }
}
