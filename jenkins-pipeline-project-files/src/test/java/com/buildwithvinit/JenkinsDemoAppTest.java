package com.buildwithvinit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class JenkinsDemoAppTest {

    private JenkinsDemoApp app;

    @BeforeEach
    void setUp() throws Exception {
        app = new JenkinsDemoApp();
        Field version = JenkinsDemoApp.class.getDeclaredField("version");
        version.setAccessible(true);
        version.set(app, "1.0.0");
    }

    @Test
    void healthReturnsUp() {
        Map<String, String> health = app.health();
        assertEquals("UP", health.get("status"));
        assertEquals("jenkins-demo-app", health.get("app"));
        assertEquals("1.0.0", health.get("version"));
    }

    @Test
    void infoReturnsAppDetails() {
        Map<String, String> info = app.info();
        assertEquals("jenkins-demo-app", info.get("app"));
        assertEquals("#buildwithvinit", info.get("builtBy"));
        assertFalse(info.get("hostname").isBlank());
        assertFalse(info.get("java").isBlank());
    }

    @Test
    void homeRendersDashboardWithoutPlaceholders() {
        String page = app.home();
        assertTrue(page.contains("Live on Kubernetes"));
        assertTrue(page.contains("#buildwithvinit"));
        assertTrue(page.contains("v1.0.0"));
        assertFalse(page.contains("__HOSTNAME__"));
        assertFalse(page.contains("__VERSION__"));
        assertFalse(page.contains("__JAVA__"));
        assertFalse(page.contains("__TIME__"));
    }
}
