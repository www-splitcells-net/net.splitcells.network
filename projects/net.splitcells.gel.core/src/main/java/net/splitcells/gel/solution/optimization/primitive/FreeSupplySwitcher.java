/* SPDX-License-Identifier: EPL-2.0 OR GPL-2.0-or-later
 * SPDX-FileCopyrightText: Contributors To The `net.splitcells.*` Projects
 */
package net.splitcells.gel.solution.optimization.primitive;

import net.splitcells.dem.utils.random.Randomness;
import net.splitcells.gel.solution.Solution;
import net.splitcells.gel.solution.optimization.OnlineOptimization;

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

    }
}
