package fr.miage.activite3.sudoku;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Tests de performance pour comparer les différents solveurs.
 */
class PerformanceTest {

    private static final int WARMUP_ITERATIONS = 2;
    private static final int MEASURE_ITERATIONS = 5;
    private static final List<String> results = new ArrayList<>();

    /**
     * Log un message à la fois dans la console et dans la liste des résultats.
     * @param message le message à logger
     */
    static void log(final String message) {
        results.add(message);
        System.out.println(message);
    }

    /**
     * Mesure les performances d'un solveur.
     * @param solver le solveur à tester
     * @param grid la grille à résoudre
     * @return résultats de performance
     */
    private PerformanceResult measurePerformance(
            final Solver solver, final Grid grid) {
        final MemoryMXBean memoryBean = ManagementFactory.getMemoryMXBean();
        final Runtime runtime = Runtime.getRuntime();

        // Warmup
        for (int i = 0; i < WARMUP_ITERATIONS; i++) {
            final Grid testGrid = grid.copy();
            solver.solve(testGrid);
        }

        // Mesures
        final List<Long> times = new ArrayList<>();
        final List<Long> memoryUsages = new ArrayList<>();

        for (int i = 0; i < MEASURE_ITERATIONS; i++) {
            final Grid testGrid = grid.copy();
            System.gc();
            final long memBefore = getUsedMemory();
            final long startTime = System.nanoTime();
            final boolean solved = solver.solve(testGrid);
            final long endTime = System.nanoTime();
            final long memAfter = getUsedMemory();

            assertTrue(solved, "La grille doit être résolue");
            assertTrue(testGrid.isComplete(), "La grille doit être complète");

            times.add(endTime - startTime);
            memoryUsages.add(Math.max(0, memAfter - memBefore));
        }

        return new PerformanceResult(
                average(times) / 1_000_000.0, // en millisecondes
                average(memoryUsages) / 1024.0, // en KB
                min(times) / 1_000_000.0,
                max(times) / 1_000_000.0);
    }

    private long getUsedMemory() {
        final Runtime runtime = Runtime.getRuntime();
        return runtime.totalMemory() - runtime.freeMemory();
    }

    private double average(final List<Long> values) {
        return values.stream().mapToLong(Long::longValue).average().orElse(0);
    }

    private long min(final List<Long> values) {
        return values.stream().mapToLong(Long::longValue).min().orElse(0);
    }

    private long max(final List<Long> values) {
        return values.stream().mapToLong(Long::longValue).max().orElse(0);
    }

    @Test
    @DisplayName("Performance 9x9: BacktrackingSolver vs HeuristicSolver")
    void performance9x9() throws IOException {
        final Grid grid = GridParser.parseResource("/grids/grid9x9_easy.txt");

        log("\n=== PERFORMANCE 9x9 ===");
        final PerformanceResult backtracking = measurePerformance(
                new BacktrackingSolver(), grid);
        final PerformanceResult heuristic = measurePerformance(
                new HeuristicSolver(), grid);

        log("BacktrackingSolver:");
        log(backtracking.toString());
        log("\nHeuristicSolver:");
        log(heuristic.toString());
        log("\nAmélioration: "
                + String.format("%.1f%%",
                        (backtracking.avgTime - heuristic.avgTime)
                                / backtracking.avgTime * 100));
    }

    @Test
    @DisplayName("Performance 16x16: BacktrackingSolver vs HeuristicSolver")
    void performance16x16() throws IOException {
        final Grid grid = GridParser.parseResource("/grids/grid16x16_light.txt");

        log("\n=== PERFORMANCE 16x16 ===");
        final PerformanceResult backtracking = measurePerformance(
                new BacktrackingSolver(), grid);
        final PerformanceResult heuristic = measurePerformance(
                new HeuristicSolver(), grid);

        log("BacktrackingSolver:");
        log(backtracking.toString());
        log("\nHeuristicSolver:");
        log(heuristic.toString());
        log("\nAmélioration: "
                + String.format("%.1f%%",
                        (backtracking.avgTime - heuristic.avgTime)
                                / backtracking.avgTime * 100));
    }

    // Test 25x25 temporairement désactivé car très long (peut prendre plusieurs heures)
    // @Test
    // @DisplayName("Performance 25x25: BacktrackingSolver vs HeuristicSolver")
    void performance25x25() throws IOException {
        final Grid grid = GridParser.parseResource("/grids/grid25x25_light.txt");

        log("\n=== PERFORMANCE 25x25 ===");
        log("Test temporairement désactivé (trop long avec BacktrackingSolver)");
        // final PerformanceResult backtracking = measurePerformance(
        //         new BacktrackingSolver(), grid);
        // final PerformanceResult heuristic = measurePerformance(
        //         new HeuristicSolver(), grid);
        //
        // log("BacktrackingSolver:");
        // log(backtracking.toString());
        // log("\nHeuristicSolver:");
        // log(heuristic.toString());
        // log("\nAmélioration: "
        //         + String.format("%.1f%%",
        //                 (backtracking.avgTime - heuristic.avgTime)
        //                         / backtracking.avgTime * 100));
    }

    /**
     * Exporte le rapport de performance dans un fichier Markdown.
     */
    @AfterAll
    static void exportReport() {
        try {
            final File dir = new File("target/performance");
            dir.mkdirs();
            final File report = new File(dir, "performance-report.md");
            final StringBuilder sb = new StringBuilder();
            sb.append("# Résultats de performances\n\n");
            for (final String line : results) {
                sb.append(line).append("\n");
            }
            Files.write(report.toPath(), sb.toString().getBytes());
            System.out.println("Performance report written to "
                    + report.getAbsolutePath());
        } catch (final Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Classe pour stocker les résultats de performance.
     */
    private static class PerformanceResult {
        final double avgTime;
        final double avgMemory;
        final double minTime;
        final double maxTime;

        PerformanceResult(final double avgTime, final double avgMemory,
                final double minTime, final double maxTime) {
            this.avgTime = avgTime;
            this.avgMemory = avgMemory;
            this.minTime = minTime;
            this.maxTime = maxTime;
        }

        @Override
        public String toString() {
            return String.format(
                    "  Temps moyen: %.2f ms (min: %.2f, max: %.2f)%n"
                            + "  Mémoire moyenne: %.2f KB",
                    avgTime, minTime, maxTime, avgMemory);
        }
    }



    private static void save(String key, double value) {
    try {
        Files.writeString(
            Paths.get("target/performance.properties"),
            key + "=" + value + System.lineSeparator(),
            StandardOpenOption.CREATE, StandardOpenOption.APPEND
        );
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
}

}

