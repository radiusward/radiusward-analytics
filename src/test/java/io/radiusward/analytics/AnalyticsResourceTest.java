/*
 * Copyright 2026 The radiusward Authors
 * SPDX-License-Identifier: Apache-2.0
 */
package io.radiusward.analytics;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import org.junit.jupiter.api.Test;

@QuarkusTest
class AnalyticsResourceTest {

    @Test
    @TestSecurity(user = "vera", roles = "viewer")
    void aViewerSeesTheAnalyticsPageInTheConsoleLayout() {
        given().when()
                .get("/analytics")
                .then()
                .statusCode(200)
                .body(containsString("<h1>Analytics</h1>"))
                .body(containsString("<title>Analytics · radiusward Admin Console</title>"))
                .body(containsString("<span>Analytics</span></a>")).body(containsString("<a href=\"/analytics\"><svg class=\"icon\""));
    }

    @Test
    void nobodyElseDoes() {
        given().when().get("/analytics").then().statusCode(401);
    }
}
