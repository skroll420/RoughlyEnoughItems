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

package me.shedaniel.rei.impl.common.plugins;

import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.concurrent.RejectedExecutionException;

import static org.junit.jupiter.api.Assertions.*;

class ReloadTasksTest {
    private final ReloadTasks tasks = new ReloadTasks();

    @Test
    void immediateCompletionNeverLeavesAPhantomTask() {
        for (int i = 0; i < 1000; i++) {
            tasks.submit(Runnable::run, cancelled -> assertEquals(1, tasks.size()));
            assertEquals(0, tasks.size());
        }
    }

    @Test
    void cancellationSkipsQueuedWorkWithoutCancellingReplacement() {
        var queue = new ArrayDeque<Runnable>();
        tasks.submit(queue::add, cancelled -> fail("cancelled task executed"));
        tasks.cancelAll();
        tasks.submit(queue::add, cancelled -> assertFalse(cancelled.getAsBoolean()));
        assertEquals(2, tasks.size());
        assertEquals(1, tasks.activeCount());
        queue.remove().run();
        queue.remove().run();
        assertEquals(0, tasks.size());
    }

    @Test
    void runningTaskSeesCancellation() {
        tasks.submit(Runnable::run, cancelled -> {
            tasks.cancelAll();
            assertTrue(cancelled.getAsBoolean());
            assertEquals(1, tasks.size());
        });
        assertEquals(0, tasks.size());
    }

    @Test
    void failuresAndRejectedSubmissionsReleaseTheSlot() {
        assertThrows(IllegalStateException.class, () ->
                tasks.submit(Runnable::run, cancelled -> { throw new IllegalStateException(); }));
        assertEquals(0, tasks.size());
        assertThrows(RejectedExecutionException.class, () ->
                tasks.submit(r -> { throw new RejectedExecutionException(); }, cancelled -> fail()));
        assertEquals(0, tasks.size());
    }
}
