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

import com.google.common.base.Suppliers;
import dev.architectury.platform.Platform;
import dev.architectury.utils.Env;
import me.shedaniel.rei.RoughlyEnoughItemsCore;
import me.shedaniel.rei.api.client.config.ConfigObject;
import me.shedaniel.rei.api.common.plugins.PluginManager;
import me.shedaniel.rei.api.common.plugins.REIPlugin;
import me.shedaniel.rei.api.common.registry.ReloadStage;
import me.shedaniel.rei.impl.common.InternalLogger;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.*;
import java.util.function.Supplier;

@ApiStatus.Internal
public class ReloadManagerImpl {
    private static final Supplier<Executor> RELOAD_PLUGINS = Suppliers.memoize(() -> Executors.newSingleThreadScheduledExecutor(task -> {
        Thread thread = new Thread(task, "REI-ReloadPlugins");
        thread.setDaemon(true);
        thread.setUncaughtExceptionHandler(($, exception) -> {
            if (exception instanceof InterruptedException) {
                InternalLogger.getInstance().debug("Interrupted while reloading plugins, could be caused by a new request to reload plugins!", new UncaughtException(exception));
                return;
            }
            
            InternalLogger.getInstance().throwException(new UncaughtException(exception));
        });
        return thread;
    }));
    
    private static final ReloadTasks RELOAD_TASKS = new ReloadTasks();

    private static boolean usesREIThread() {
        if (Platform.getEnvironment() == Env.CLIENT) {
            return usesREIThreadClient();
        } else {
            return false;
        }
    }
    
    @Environment(EnvType.CLIENT)
    private static boolean usesREIThreadClient() {
        return ConfigObject.getInstance().doesRegisterRecipesInAnotherThread();
    }
    
    public static int countRunningReloadTasks() {
        return RELOAD_TASKS.size();
    }
    
    public static int countUninterruptedRunningReloadTasks() {
        return RELOAD_TASKS.activeCount();
    }
    
    public static void reloadPlugins(@Nullable ReloadStage start, ReloadInterruptionContext interruptionContext) {
        InternalLogger.getInstance().debug("Starting Reload Plugins of stage " + start, new Throwable());
        if (start == ReloadStage.START || start == null) {
            terminateReloadTasks();
        }
        if (usesREIThread() || RELOAD_TASKS.size() > 0) {
            // Even after changing the thread setting, finish existing work before starting a new reload.
            RELOAD_TASKS.submit(RELOAD_PLUGINS.get(), cancelled ->
                    reloadPlugins0(start, () -> cancelled.getAsBoolean() || interruptionContext.isInterrupted()));
        } else {
            reloadPlugins0(start, interruptionContext);
        }
    }

    private static void reloadPlugins0(@Nullable ReloadStage stage, ReloadInterruptionContext interruptionContext) {
        if (stage == null) {
            for (ReloadStage reloadStage : ReloadStage.values()) {
                reloadPlugins0(reloadStage, interruptionContext);
            }
        } else {
            reloadPlugins0(PluginReloadContext.of(stage, interruptionContext));
        }
    }
    
    private static void reloadPlugins0(PluginReloadContext context) {
        if (context.stage() == ReloadStage.START) RoughlyEnoughItemsCore.PERFORMANCE_LOGGER.clear();
        try {
            for (PluginManager<? extends REIPlugin<?>> instance : PluginManager.getActiveInstances()) {
                instance.view().pre(context);
            }
            for (PluginManager<? extends REIPlugin<?>> instance : PluginManager.getActiveInstances()) {
                instance.view().reload(context);
            }
            for (PluginManager<? extends REIPlugin<?>> instance : PluginManager.getActiveInstances()) {
                instance.view().post(context);
            }
        } catch (InterruptedException e) {
            InternalLogger.getInstance().debug("Interrupted while reloading plugins, could be caused by a new request to reload plugins!", e);
        } catch (Throwable throwable) {
            InternalLogger.getInstance().throwException(throwable);
        }
    }
    
    public static void terminateReloadTasks() {
        // Cancellation is cooperative. Never block the client waiting for a plugin on the worker.
        RELOAD_TASKS.cancelAll();
    }

    private static class UncaughtException extends Exception {
        public UncaughtException(Throwable cause) {
            super(cause);
        }
    }
}
