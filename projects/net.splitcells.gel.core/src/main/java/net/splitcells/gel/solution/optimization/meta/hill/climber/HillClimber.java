/* SPDX-License-Identifier: EPL-2.0 OR GPL-2.0-or-later
 * SPDX-FileCopyrightText: Contributors To The `net.splitcells.*` Projects
 */
package net.splitcells.gel.solution.optimization.meta.hill.climber;

import lombok.val;
import net.splitcells.dem.utils.random.Randomness;
import net.splitcells.gel.rating.framework.Rating;
import net.splitcells.gel.solution.Solution;
import net.splitcells.gel.solution.optimization.OnlineOptimization;

import java.util.Optional;
import java.util.function.Predicate;

import static java.util.stream.IntStream.rangeClosed;
import static net.splitcells.dem.data.set.list.Lists.list;
import static net.splitcells.gel.solution.history.History.EVENT_ID;
import static net.splitcells.gel.solution.history.HistoryI.assignmentEvents;
import static net.splitcells.gel.solution.optimization.primitive.SupplySwitcher.supplySwitcher;

public class HillClimber implements OnlineOptimization {

    public static HillClimber hillClimber(Predicate<Solution> argPlanner, Randomness rnd, int stepComplexity) {
        return new HillClimber(argPlanner, supplySwitcher(rnd, stepComplexity));
    }

    public static HillClimber hillClimber(Predicate<Solution> argPlanner, OnlineOptimization argBaseOptimization) {
        return new HillClimber(argPlanner, argBaseOptimization);
    }

    private final Predicate<Solution> planner;
    private final OnlineOptimization baseOptimization;

    private HillClimber(Predicate<Solution> argPlanner, OnlineOptimization argBaseOptimization) {
        planner = argPlanner;
        baseOptimization = argBaseOptimization;
    }

    @Override public void optimize(Solution solution) {
        val startRating = solution.constraint().rating();
        val startHistoryIndex = solution.history().currentIndex();
        val optimizationSteps = assignmentEvents(solution, list());
        Optional<Rating> bestRating = Optional.empty();
        Optional<Integer> bestIndex = Optional.empty();
        while (planner.test(solution)) {
            val previousIndex = solution.history().currentIndex();
            baseOptimization.optimize(solution);
            val nextRating = solution.constraint().rating();
            val currentIndex = solution.history().currentIndex();
            if (bestRating.isEmpty() || nextRating.betterThan(bestRating.get())) {
                bestRating = Optional.of(nextRating);
                bestIndex = Optional.of(currentIndex);
                rangeClosed(previousIndex, currentIndex).forEach(i -> {
                    val event = solution.history().rawLinesView().get(i);
                    optimizationSteps.addTranslated(solution.history().headerView().mapped(event::value));
                });
            }
            solution.history().resetTo(startHistoryIndex);
        }
        if (bestRating.isEmpty() || bestRating.get().betterThan(startRating)) {
            rangeClosed(startHistoryIndex, bestIndex.orElseThrow()).forEach(i ->
                    solution.replay(optimizationSteps.lookup(EVENT_ID, i).unorderedLine(0)));
        }
    }
}
