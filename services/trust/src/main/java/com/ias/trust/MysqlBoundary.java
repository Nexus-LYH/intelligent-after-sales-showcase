package com.ias.trust;

import java.nio.file.Files;
import java.nio.file.Path;

/** Portable dedicated-instance checks. Paths come from the process environment. */
public final class MysqlBoundary {
    private MysqlBoundary() {}

    public static String normalizeDataDir(String value) {
        if (value == null) return "";
        String normalized = value.replace('\\', '/').trim();
        while (normalized.endsWith("/") && normalized.length() > 1) {
            normalized = normalized.substring(0, normalized.length() - 1);
        }
        return normalized;
    }

    public static String requiredDataDir() {
        String expected = System.getenv("IAS_MYSQL_DATADIR");
        if (expected == null || expected.isBlank()) {
            throw new IllegalStateException("IAS_MYSQL_DATADIR is required");
        }
        return normalizeDataDir(expected);
    }

    public static boolean matchesDataDir(String actual) {
        return normalizeDataDir(actual).equalsIgnoreCase(requiredDataDir());
    }

    public static void requireDataDir(String actual) {
        if (!matchesDataDir(actual)) {
            throw new IllegalStateException("Dedicated MySQL data directory required");
        }
    }

    public static String javaExecutable() {
        String configured = System.getenv("IAS_JAVA_EXECUTABLE");
        if (configured != null && !configured.isBlank()) return configured;
        String home = System.getenv("JAVA_HOME");
        if (home != null && !home.isBlank()) {
            Path windows = Path.of(home, "bin", "java.exe");
            if (Files.isRegularFile(windows)) return windows.toString();
            return Path.of(home, "bin", "java").toString();
        }
        return "java";
    }

    public static Path requiredSecretDir() {
        String dir = System.getenv("IAS_SECRET_DIR");
        if (dir == null || dir.isBlank()) {
            throw new IllegalStateException("IAS_SECRET_DIR is required");
        }
        return Path.of(dir);
    }

    public static Path requiredTicketPrivateRoot() {
        String configured = System.getenv("IAS_TICKET_PRIVATE_ROOT");
        if (configured == null || configured.isBlank()) {
            throw new IllegalStateException("IAS_TICKET_PRIVATE_ROOT is required");
        }
        return Path.of(configured);
    }

    public static String requiredEnv(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(name + " is required");
        }
        return value;
    }
}
