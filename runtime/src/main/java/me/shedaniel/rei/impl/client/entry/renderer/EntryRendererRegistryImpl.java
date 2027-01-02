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

package me.shedaniel.rei.impl.client.entry.renderer;

import me.shedaniel.rei.api.client.entry.renderer.EntryRenderer;
import me.shedaniel.rei.api.client.entry.renderer.EntryRendererProvider;
import me.shedaniel.rei.api.client.entry.renderer.EntryRendererRegistry;
import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.common.entry.EntryStack;
import me.shedaniel.rei.api.common.entry.type.EntryType;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class EntryRendererRegistryImpl implements EntryRendererRegistry {
    // Registration is rare. Publish immutable lists so the render thread never observes a mutation.
    private volatile Map<EntryType<?>, List<EntryRendererProvider<?>>> providers = Map.of();

    @Override
    public synchronized <T> void register(EntryType<T> type, EntryRendererProvider<T> provider) {
        var next = new IdentityHashMap<>(providers);
        var chain = new ArrayList<>(next.getOrDefault(type, List.of()));
        chain.add(provider);
        next.put(type, List.copyOf(chain));
        providers = next;
    }

    @Override
    public <T> EntryRenderer<T> get(EntryStack<T> stack) {
        EntryRenderer<T> renderer = stack.getDefinition().getRenderer();
        var chain = providers.get(stack.getType());
        if (chain == null) return renderer;
        for (int i = 0; i < chain.size(); i++) {
            // register() binds each provider to the same entry type as its key.
            @SuppressWarnings("unchecked")
            var provider = (EntryRendererProvider<T>) chain.get(i);
            renderer = Objects.requireNonNull(provider.provide(stack, renderer));
        }
        return renderer;
    }

    @Override
    public synchronized void startReload() {
        providers = Map.of();
    }

    @Override
    public void acceptPlugin(REIClientPlugin plugin) {
        plugin.registerEntryRenderers(this);
    }
}
