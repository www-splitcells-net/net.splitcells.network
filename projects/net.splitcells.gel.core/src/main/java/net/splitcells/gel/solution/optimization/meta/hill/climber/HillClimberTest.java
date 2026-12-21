/* SPDX-License-Identifier: EPL-2.0 OR GPL-2.0-or-later
 * SPDX-FileCopyrightText: Contributors To The `net.splitcells.*` Projects
 */
package net.splitcells.gel.solution.optimization.meta.hill.climber;

import lombok.val;
import net.splitcells.dem.data.atom.Bool;
import net.splitcells.dem.data.atom.Bools;
import net.splitcells.dem.data.atom.Integers;
import net.splitcells.dem.testing.annotations.UnitTest;
import net.splitcells.gel.solution.Solution;

import java.util.function.Predicate;

import static java.util.stream.IntStream.rangeClosed;
import static net.splitcells.dem.data.atom.Integers.requireBiggerThan;
import static net.splitcells.dem.data.set.list.Lists.list;
import static net.splitcells.dem.data.set.list.Lists.toList;
import static net.splitcells.dem.utils.random.RandomnessSource.randomness;
import static net.splitcells.gel.Gel.defineProblem;
import static net.splitcells.gel.data.view.attribute.AttributeI.attribute;
import static net.splitcells.gel.rating.rater.lib.RaterBasedOnLineValue.lineValueRater;
import static net.splitcells.gel.rating.type.Cost.noCost;
import static net.splitcells.gel.solution.optimization.meta.hill.climber.HillClimber.hillClimber;
import static net.splitcells.gel.solution.optimization.primitive.OnlineLinearInitialization.onlineLinearInitialization;

public class HillClimberTest {
    @UnitTest public void testSimple() {
        val supply = attribute(Integer.class, "supply");
        val demand = attribute(Integer.class, "demand");
        val solution = defineProblem("test")
                .withDemandAttributes(demand)
                .withDemands(list((Object) 1))
                .withSupplyAttributes(supply)
                .withSupplies(rangeClosed(1, 10).mapToObj(i -> list((Object) 1)).collect(toList()))
                .withConstraint(c -> {
                    c.then(lineValueRater(l -> l.value(supply) == 5));
                    return c;
                })
                .toProblem()
                .asSolution();
        solution.constraint().rating().equalz(noCost());
        solution.history().processWithHistory(() -> {
            onlineLinearInitialization().optimize(solution);
            hillClimber(new Predicate<>() {
                int i = 0;

                @Override public boolean test(Solution solution) {
                    return ++i < 10;
                }
            }, randomness(), 10)
            // TODO .optimize(solution)
            ;
            // TODO requireBiggerThan(solution.history().size(), 1);
        });
        // TODO solution.requireSizeOf(1);
    }
}
