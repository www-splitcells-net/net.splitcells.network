/* SPDX-License-Identifier: EPL-2.0 OR GPL-2.0-or-later
 * SPDX-FileCopyrightText: Contributors To The `net.splitcells.*` Projects
 */
package net.splitcells.gel.solution.optimization.primitive;

import net.splitcells.dem.data.set.Set;
import net.splitcells.dem.data.set.Sets;
import net.splitcells.dem.data.set.list.List;
import net.splitcells.dem.utils.random.Randomness;
import net.splitcells.gel.solution.SolutionView;
import net.splitcells.gel.data.view.LinePointer;
import net.splitcells.gel.solution.optimization.OfflineOptimization;
import net.splitcells.gel.solution.optimization.OptimizationEvent;

import static java.util.stream.IntStream.rangeClosed;
import static net.splitcells.dem.testing.Assertions.requireNotNull;
import static net.splitcells.dem.utils.NotImplementedYet.notImplementedYet;
import static net.splitcells.dem.data.set.list.Lists.list;
import static net.splitcells.dem.utils.random.RandomnessSource.randomness;
import static net.splitcells.gel.solution.optimization.OptimizationEvent.optimizationEvent;
import static net.splitcells.gel.solution.optimization.StepType.ADDITION;
import static net.splitcells.gel.solution.optimization.StepType.REMOVAL;

public class OfflineUsedSupplySwitcher implements OfflineOptimization {
    @Deprecated public static OfflineUsedSupplySwitcher offlineUsedSupplySwitcher() {
        return new OfflineUsedSupplySwitcher(randomness(), 1);
    }

    @Deprecated public static OfflineUsedSupplySwitcher offlineUsedSupplySwitcher(int stepCount) {
        return new OfflineUsedSupplySwitcher(randomness(), stepCount);
    }

    @Deprecated public static OfflineUsedSupplySwitcher offlineUsedSupplySwitcher(Randomness randomness) {
        return new OfflineUsedSupplySwitcher(randomness, 1);
    }

    @Deprecated public static OfflineUsedSupplySwitcher offlineUsedSupplySwitcher(Randomness randomness, int stepCount) {
        return new OfflineUsedSupplySwitcher(randomness, stepCount);
    }

    private OfflineUsedSupplySwitcher(Randomness randomness, int stepCount) {
        requireNotNull(randomness);
        this.randomness = randomness;
        this.stepCount = stepCount;
    }

    private final Randomness randomness;
    private final int stepCount;

    @Override
    public List<OptimizationEvent> optimize(SolutionView solution) {
        final List<OptimizationEvent> optimization = list();
        final var processedDemands = Sets.<LinePointer>setOfUniques();
        final var processedSupplies = Sets.<LinePointer>setOfUniques();
        rangeClosed(1, stepCount)
                .forEach(i -> optimization.addAll
                        (optimizationStep(solution, processedDemands, processedSupplies)));
        return optimization;
    }

    private List<OptimizationEvent> optimizationStep
            (SolutionView solution
                    , Set<LinePointer> processedDemands
                    , Set<LinePointer> processedSupplies) {
        if (solution.demandsUsed().size() >= 2) {
            final int selectionA = randomness.integer(0, solution.demandsUsed().size() - 1);
            final int selectionB = randomness.integer(0, solution.demandsUsed().size() - 1);
            if (selectionA == selectionB) {
                return list();
            }
            final var usedDemandA = solution.demands().orderedLine(selectionA);
            final var oldAllocationA = solution.assignmentsOfDemand(usedDemandA).iterator().next();
            final var usedSupplyA = solution.supplyOfAssignment(oldAllocationA);

            final var usedDemandB = solution.demands().orderedLine(selectionB);
            final var oldAllocationB = solution.assignmentsOfDemand(usedDemandB).iterator().next();
            final var usedSupplyB = solution.supplyOfAssignment(oldAllocationB);

            final var usedDemandAPointer = usedDemandA.toLinePointer();
            final var usedDemandBPointer = usedDemandB.toLinePointer();
            if (processedDemands.containsAny(usedDemandAPointer, usedDemandBPointer)) {
                return list();
            }
            final var usedSupplyAPointer = usedSupplyA.toLinePointer();
            final var usedSupplyBPointer = usedSupplyB.toLinePointer();
            if (processedSupplies.containsAny(usedSupplyAPointer, usedSupplyBPointer)) {
                return list();
            }
            processedDemands.addAll(usedDemandAPointer, usedDemandBPointer);
            processedSupplies.addAll(usedSupplyAPointer, usedSupplyBPointer);
            return
                    list(optimizationEvent(REMOVAL, usedDemandAPointer, usedSupplyAPointer)
                            , optimizationEvent(REMOVAL, usedDemandBPointer, usedSupplyBPointer)
                            , optimizationEvent(ADDITION, usedDemandAPointer, usedSupplyBPointer)
                            , optimizationEvent(ADDITION, usedDemandBPointer, usedSupplyAPointer)
                    );
        }
        return list();
    }
}
