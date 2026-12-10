/* SPDX-License-Identifier: EPL-2.0 OR GPL-2.0-or-later
 * SPDX-FileCopyrightText: Contributors To The `net.splitcells.*` Projects
 */
package net.splitcells.gel.solution.optimization.meta.hill.climber;

import net.splitcells.gel.solution.Solution;
import net.splitcells.gel.solution.optimization.OnlineOptimization;

import java.util.function.Supplier;

public class HillClimber implements OnlineOptimization {
    public static HillClimber hillClimber(Supplier<Solution> argPlanner, OnlineOptimization argBaseOptimization) {
        return new HillClimber(argPlanner, argBaseOptimization);
    }
    private final Supplier<Solution> planner;
    private final OnlineOptimization baseOptimization;
    private HillClimber(Supplier<Solution> argPlanner, OnlineOptimization argBaseOptimization) {
        planner = argPlanner;
        baseOptimization = argBaseOptimization;
    }
    @Override public void optimize(Solution solution) {

    }
}
