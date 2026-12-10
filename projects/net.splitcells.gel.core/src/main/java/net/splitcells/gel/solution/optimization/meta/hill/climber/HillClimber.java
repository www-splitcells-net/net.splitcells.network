/* SPDX-License-Identifier: EPL-2.0 OR GPL-2.0-or-later
 * SPDX-FileCopyrightText: Contributors To The `net.splitcells.*` Projects
 */
package net.splitcells.gel.solution.optimization.meta.hill.climber;

import net.splitcells.gel.solution.Solution;
import net.splitcells.gel.solution.optimization.OnlineOptimization;

public class HillClimber implements OnlineOptimization {
    public static HillClimber hillClimber() {
        return new HillClimber();
    }
    private HillClimber() {

    }
    @Override public void optimize(Solution solution) {

    }
}
