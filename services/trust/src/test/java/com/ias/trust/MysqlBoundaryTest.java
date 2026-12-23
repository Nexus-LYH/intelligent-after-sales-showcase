package com.ias.trust;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MysqlBoundaryTest {
    @Test void normalizeDataDirStripsSeparatorsAndKeepsRoot() {
        assertEquals("C:/example/mysql/data", MysqlBoundary.normalizeDataDir("C:\\example\\mysql\\data\\"));
        assertEquals("/var/lib/mysql-ias/data", MysqlBoundary.normalizeDataDir("/var/lib/mysql-ias/data/"));
        assertEquals("", MysqlBoundary.normalizeDataDir(null));
    }

    @Test void javaExecutableFallsBackToPathLookup() {
        String executable = MysqlBoundary.javaExecutable();
        assertNotNull(executable);
        assertFalse(executable.isBlank());
    }
}
