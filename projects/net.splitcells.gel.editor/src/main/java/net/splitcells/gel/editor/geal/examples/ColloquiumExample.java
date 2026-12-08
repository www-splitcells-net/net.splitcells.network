/* SPDX-License-Identifier: EPL-2.0 OR GPL-2.0-or-later
 * SPDX-FileCopyrightText: Contributors To The `net.splitcells.*` Projects
 */
package net.splitcells.gel.editor.geal.examples;

import net.splitcells.dem.data.set.Set;
import net.splitcells.dem.data.set.list.List;
import net.splitcells.dem.testing.IdentifiedNameGenerator;

import static java.util.stream.IntStream.range;
import static net.splitcells.dem.data.set.Sets.setOfUniques;
import static net.splitcells.dem.data.set.list.Lists.list;
import static net.splitcells.dem.utils.ConstructorIllegal.constructorIllegal;
import static net.splitcells.dem.utils.MathUtils.modulus;
import static net.splitcells.dem.utils.StringUtils.stringBuilder;
import static net.splitcells.dem.utils.random.RandomnessSource.randomness;

public class ColloquiumExample {
    private ColloquiumExample() {
        throw constructorIllegal();
    }

    /**
     *
     * @return This represents the exams.
     */
    public static String demandsCsv() {
        final var testData = stringBuilder();
        testData.append("student,examiner,observer\n");
        final var randomness = randomness();
        final var nameGenerator = IdentifiedNameGenerator.identifiedNameGenerator();
        final Set<String> examinerNames = setOfUniques();
        range(0, 40).forEach(i -> examinerNames.add(nameGenerator.nextName()));
        final List<String> examinerNameList = list();
        examinerNameList.addAll(examinerNames);
        final Set<String> checkerNames = setOfUniques();
        range(0, 41).forEach(i -> checkerNames.add(nameGenerator.nextName()));
        final List<String> checkerNamesList = list();
        checkerNamesList.addAll(checkerNames);
        for (int student = 1; student <= 88; ++student) {
            var studentName = nameGenerator.nextName();
            for (int exam = 1; exam <= 177 / 88; ++exam) {
                testData.append(studentName + "," + randomness.chooseOneOf(examinerNameList) + "," + randomness.chooseOneOf(checkerNamesList) + "\n");
            }
        }
        return testData.toString();
    }

    /**
     *
     * @return This represents the available slots for holding the exam.
     */
    public static String suppliesCsv() {
        final var testData = stringBuilder();
        testData.append("date,shift,roomNumber\n");
        final int examDayCountPerWeek = 5;
        for (int roomNumber = 1; roomNumber <= 6; ++roomNumber) {
            for (int week = 1; week <= 2; ++week) {
                for (int examDay = 1; examDay <= 5; ++examDay) {
                    for (int shift = 1; shift <= 5; ++shift) {
                        testData.append(modulus(examDay, examDayCountPerWeek) + 1
                                + (week - 1) * 7 + "," + shift + "," + roomNumber + "\n");
                    }
                }
            }
        }
        return testData.toString();
    }
}
