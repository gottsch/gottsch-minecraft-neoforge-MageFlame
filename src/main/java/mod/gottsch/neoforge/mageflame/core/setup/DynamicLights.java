/*
 * This file is part of Mage Flame.
 * Copyright (c) 2025 Mark Gottschling (gottsch)
 *
 * Mage Flame is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Mage Flame is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURCoordsE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Mage Flame.  If not, see <http://www.gnu.org/licenses/lgpl>.
 */
package mod.gottsch.neoforge.mageflame.core.setup;

/**
 * Light levels of the summoned entities.
 *
 * Keep this class free of the dynamic lights API. The scroll tooltips read it, so a type that the
 * installed dynamic lights mod doesn't have crashes the client when it joins a world. The light
 * handlers are registered in MageFlame.clientSetup().
 *
 * Created by Mark Gottschling on 1/11/2025
 */
public class DynamicLights {
    public static final int MAGE_FLAME_LUMINANCE = 9;
    public static final int LESSER_REVELATION_LUMINANCE = 11;
    public static final int GREATER_REVELATION_LUMINANCE = 13;
    public static final int WINGED_TORCH_LUMINANCE = 15;
    public static final int EMBER_HOUND_LUMINANCE = 15;
    public static final int BUBBLE_FLAME_LUMINANCE = 14;
    public static final int GLOWGLOB_LUMINANCE = 9;
    public static final int MIN_EMBER_HOUND_LUMINANCE = 6;

    /** the light fades out over the last minute of a lifespan */
    public static final int FADE_TICKS = 1200;

    private DynamicLights() {}

    /**
     * @param luminance the full light level
     * @param lifespan the remaining lifespan in ticks
     * @return the light level at this point of the lifespan, never less than 1
     */
    public static int fade(int luminance, int lifespan) {
        if (lifespan >= FADE_TICKS) {
            return luminance;
        }
        return Math.max(1, Math.round(luminance * lifespan / (float) FADE_TICKS));
    }
}
