/*
 * This file is licensed under the MIT License, part of Roughly Enough Items.
 * Copyright (c) 2018, 2019, 2020, 2021, 2022, 2023 shedaniel
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package me.shedaniel.rei.impl.client;

import me.shedaniel.rei.impl.client.gui.PressedTarget;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RecipeInteractionTest {
    private static final String GIVE = "/give {player_name} {item_identifier}{nbt} {count}";

    @Test
    void survivalCommandUsesPlayerAndRegistryId() {
        assertEquals("give Alex minecraft:stone", GiveCommand.format(GIVE, "Alex", "minecraft:stone", 1));
        assertEquals("give Alex mod:block 64", GiveCommand.format(GIVE, "Alex", "mod:block", 64));
    }

    @Test
    void customCommandUsesLiteralSubstitutions() {
        assertEquals("item A$1 stone:1", GiveCommand.format("item {player_name} {item_name}:{count}",
                "A$1", "minecraft:stone", 1));
    }

    @Test
    void separateButtonsCanBeReleasedInEitherOrderOnlyOnce() {
        var clicks = new PressedTarget<String>();
        clicks.press(1, "recipe");
        clicks.press(3, "usage");
        assertEquals("usage", clicks.release(3));
        assertNull(clicks.release(3));
        assertEquals("recipe", clicks.release(1));
        assertNull(clicks.release(1));
    }

    @Test
    void rebuildingScreenCancelsOldPress() {
        var clicks = new PressedTarget<String>();
        clicks.press(3, "old");
        clicks.clear();
        assertNull(clicks.release(3));
        clicks.press(3, "first");
        clicks.press(3, "next");
        assertEquals("next", clicks.release(3));
    }
}
