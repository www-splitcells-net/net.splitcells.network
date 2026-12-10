/* SPDX-License-Identifier: EPL-2.0 OR GPL-2.0-or-later
 * SPDX-FileCopyrightText: Contributors To The `net.splitcells.*` Projects
 */
package net.splitcells.gel.data.assignment;

import net.splitcells.dem.data.set.Set;
import net.splitcells.dem.lang.annotations.ReturnsThis;
import net.splitcells.dem.object.Discoverable;
import net.splitcells.gel.data.allocation.Allocations;
import net.splitcells.gel.data.view.Line;

import static net.splitcells.dem.data.set.Sets.toSetOfUniques;
import static net.splitcells.dem.utils.NotImplementedYet.notImplementedYet;
import static net.splitcells.gel.solution.history.History.*;

/**
 * <p>Allows multiple assignments for each one of {@link #demands()} and for each one of {@link #supplies()}.</p>
 * <p>
 * {@link Discoverable#path()} of {@link Assignments} start with the {@link Discoverable#path()} of the demand
 * and end with {@link net.splitcells.gel.common.Language#ALLOCATIONS}.
 * </p>
 * <p>
 * TODO Create usage table and use this instead of loosely coupled tables.
 * A usage table has a source table, a used table and unused table like demands, used demands and unused demands.
 * This also does reduce code duplication.
 * </p>
 */
public interface Assignments extends Allocations {

    void subscribeAssignments(AssignmentSubscriber subscriber);

    void process(AssignmentEvent event);

    Line assign(Line demand, Line supply);

    @ReturnsThis default Assignments replay(Line assignmentLine) {
        switch (assignmentLine.value(EVENT_TYPE)) {
            case ADDITION -> assign(assignmentLine.value(DEMAND), assignmentLine.value(SUPPLY));
            case REMOVAL -> deallocate(assignmentLine.value(DEMAND), assignmentLine.value(SUPPLY));
        }
        return this;
    }

    /**
     * Removes all allocations,
     * that are identified by the {@link Line#index()} of {@code demand} and {@code supply}.
     * The {@link Line#values()} of {@code demand} and {@code supply} are not considered.
     *
     * @param demand Demand of the allocations to be removed.
     * @param supply Supply of the allocations to be removed.
     */
    default void undoAssignment(Line demand, Line supply) {
        assignmentsOf(demand, supply).forEach(this::remove);
    }

    /**
     * Throws a {@link RuntimeException}, if there is more than one allocation for the demand and supply combination.
     *
     * @param demand
     * @param supply
     */
    @Override
    default void deallocate(Line demand, Line supply) {
        throw notImplementedYet();
    }

    default Set<Line> assignmentsOf(Line demand, Line supply) {
        final var allocationsOf = assignmentsOfSupply(supply);
        return assignmentsOfDemand(demand)
                .stream()
                .filter(allocationsOf::contains)
                .collect(toSetOfUniques());
    }
}