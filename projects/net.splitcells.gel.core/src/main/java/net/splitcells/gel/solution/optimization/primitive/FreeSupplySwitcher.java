/* SPDX-License-Identifier: EPL-2.0 OR GPL-2.0-or-later
 * SPDX-FileCopyrightText: Contributors To The `net.splitcells.*` Projects
 */
package net.splitcells.gel.solution.optimization.primitive;

import lombok.val;
import net.splitcells.dem.data.set.Sets;
import net.splitcells.dem.data.set.list.List;
import net.splitcells.dem.utils.random.Randomness;
import net.splitcells.gel.data.assignment.Assignments;
import net.splitcells.gel.data.view.LinePointer;
import net.splitcells.gel.solution.Solution;
import net.splitcells.gel.solution.optimization.OnlineOptimization;
import net.splitcells.gel.solution.optimization.OptimizationEvent;

import static java.util.stream.IntStream.rangeClosed;
import static net.splitcells.dem.data.set.list.Lists.list;
import static net.splitcells.gel.solution.optimization.OptimizationEvent.optimizationEvent;
import static net.splitcells.gel.solution.optimization.StepType.ADDITION;
import static net.splitcells.gel.solution.optimization.StepType.REMOVAL;

/**
 * Switches the {@link Assignments#supplies()} for a given {@link Assignments#demands()}.
 */
public class FreeSupplySwitcher implements OnlineOptimization {
    public static FreeSupplySwitcher freeSupplySwitcher(Randomness argRandomness, int argStepCounter) {
        return new FreeSupplySwitcher(argRandomness, argStepCounter);
    }

    private final Randomness randomness;
    private final int stepCounter;
    private FreeSupplySwitcher(Randomness argRandomness, int argStepCounter) {
        this.randomness = argRandomness;
        this.stepCounter = argStepCounter;
    }

    @Override public void optimize(Solution solution) {
        rangeClosed(1, stepCounter).forEach(i -> {
            if (solution.demandsUsed().hasContent() && solution.suppliesFree().hasContent()) {
                val currentDemandIndex = randomness.integer(0, solution.demandsUsed().size() - 1);
                val currentDemand = solution.demandsUsed().orderedLine(currentDemandIndex);
                val supplyIndex = randomness.integer(0, solution.supplies().size() - 1);
                if (solution.suppliesUsed().isRawLine(supplyIndex)) {
                    val freeSupply = solution.suppliesFree().rawLine(supplyIndex);
                    solution.remove(solution.assignmentsOfDemand(currentDemand).any());
                    solution.assign(currentDemand, freeSupply);
                } else {
                    val usedSupply = solution.suppliesUsed().rawLine(supplyIndex);
                    val usedDemand = solution.demandsOfSupply(usedSupply).any();
                    val currentSupply = solution.supplyOfAssignment(currentDemand);
                    solution.remove(solution.assignmentsOfDemand(currentDemand).any());
                    solution.remove(solution.assignmentsOfDemand(usedDemand).any());
                    solution.assign(currentDemand, usedSupply);
                    solution.assign(usedDemand, currentSupply);
                }
            }
        });
    }
}
