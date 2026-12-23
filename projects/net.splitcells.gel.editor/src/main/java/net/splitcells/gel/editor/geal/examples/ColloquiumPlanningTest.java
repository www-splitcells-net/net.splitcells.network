/*
 * SPDX-License-Identifier: EPL-2.0 OR GPL-2.0-or-later
 * SPDX-FileCopyrightText: Contributors To The `net.splitcells.*` Projects
 */
package net.splitcells.gel.editor.geal.examples;

import lombok.val;
import net.splitcells.dem.testing.annotations.CapabilityTest;
import net.splitcells.dem.testing.annotations.DisabledTest;
import net.splitcells.dem.testing.annotations.UnitTest;
import net.splitcells.gel.editor.GelEditorFileSystem;
import net.splitcells.gel.solution.optimization.meta.hill.climber.FunctionalHillClimber;
import net.splitcells.gel.solution.optimization.primitive.repair.ConstraintGroupBasedOfflineRepair;

import static net.splitcells.dem.Dem.configValue;
import static net.splitcells.dem.data.atom.Bools.bool;
import static net.splitcells.dem.data.atom.Bools.require;
import static net.splitcells.dem.object.Discoverable.ANONYMOUS_PATH;
import static net.splitcells.dem.utils.StringUtils.toBytes;
import static net.splitcells.gel.editor.Editor.editor;
import static net.splitcells.gel.editor.EditorData.editorData;
import static net.splitcells.gel.editor.geal.parser.SourceUnitParser.parseGealSourceUnit;
import static net.splitcells.gel.solution.optimization.meta.hill.climber.FunctionalHillClimber.functionalHillClimber;
import static net.splitcells.gel.solution.optimization.primitive.OnlineLinearInitialization.onlineLinearInitialization;
import static net.splitcells.website.Format.CSV;

public class ColloquiumPlanningTest {
    @UnitTest public void testInterpretation() {
        final var problemDefinition = configValue(GelEditorFileSystem.class)
                .readString("src/main/resources/html/net/splitcells/gel/editor/geal/examples/colloquium-planning.txt");
        final var testSubject = editor("test-subject", ANONYMOUS_PATH);
        testSubject.interpret(problemDefinition);
    }


    /**
     * <p>TODO Too many teachers are present. Therefore, the problem is probably too easy.
     * Creating a new harder instance would be best, because these values are of historical value.</p>
     * <p>TODO IDEA The number of days with exams for a teacher should be smaller or equals to a given number.</p>
     * <p>TODO Pupil and teachers are not available on certain days or at certain shifts in certain days.</p>
     * <p>TODO Preferred days and shifts for pupil and teachers.</p>
     * <p>TODO Every examiner and observer wants to minimize the number of days with exams.</p>
     * <p>TODO Every examiner and observer wants to minimize the pause between 2 exams of one day.</p>
     * <p>TODO Every examiner and observer wants to minimize the number of room switches per day.</p>
     * <p>The number students, examiners etc., where created from a real instance at a school.</p>
     */
    @CapabilityTest public void testCompleteness() {
        val editor = editor("test-subject", ANONYMOUS_PATH);
        editor.saveData("demands.csv", editorData(CSV, toBytes(ColloquiumExample.demandsCsv())));
        editor.saveData("supplies.csv", editorData(CSV, toBytes(ColloquiumExample.suppliesCsv())));
        editor.interpret(parseGealSourceUnit(configValue(GelEditorFileSystem.class).readString("src/main/resources/html/net/splitcells/gel/editor/geal/examples/colloquium-planning.txt")));
        editor.optimize();
        require(editor.getSolutions().values().iterator().next().isComplete());
    }

    /**
     * This test shows, that the {@link FunctionalHillClimber} is not able to solve this problem
     * as efficiently as the {@link ConstraintGroupBasedOfflineRepair}.
     */
    @DisabledTest @CapabilityTest public void testComplexity() {
        val editor = editor("test-subject", ANONYMOUS_PATH);
        editor.saveData("demands.csv", editorData(CSV, toBytes(ColloquiumExample.demandsCsv())));
        editor.saveData("supplies.csv", editorData(CSV, toBytes(ColloquiumExample.suppliesCsv())));
        editor.interpret(parseGealSourceUnit(configValue(GelEditorFileSystem.class).readString("src/main/resources/html/net/splitcells/gel/editor/geal/examples/colloquium-planning.txt")));
        val solution = editor.getSolutions().values().iterator().next();
        solution.history().processWithHistory(() -> {
            onlineLinearInitialization().optimize(solution);
            solution.optimize(functionalHillClimber(400 * 177));
        });
        bool(solution.isOptimal()).requireFalse();
    }

    @UnitTest public void testRatingsOfSingleExam() {
        val editor = editor("test-subject", ANONYMOUS_PATH);
        editor.saveData("demands.csv", editorData(CSV, toBytes(
                """
                        student,examiner,observer
                        1,1,1
                        """)));
        editor.saveData("supplies.csv", editorData(CSV, toBytes("""
                        date,shift,roomNumber
                        1,1,1
                        """)));
        editor.interpret(parseGealSourceUnit(configValue(GelEditorFileSystem.class).readString("src/main/resources/html/net/splitcells/gel/editor/geal/examples/colloquium-planning.txt")));
        editor.optimize();
        val solution = editor.getSolutions().values().iterator().next();
        solution.unorderedLines().requireSizeOf(1);
        require(solution.isComplete());
    }
}
