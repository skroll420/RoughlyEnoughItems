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

package me.shedaniel.rei.impl.client.gui.config.components;

import me.shedaniel.rei.impl.client.gui.config.ConfigAccess;
import me.shedaniel.rei.impl.client.gui.config.options.CompositeOption;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

final class StringOptionScreen extends Screen {
    private final ConfigAccess access;
    private final CompositeOption<String> option;
    private String draft;

    StringOptionScreen(ConfigAccess access, CompositeOption<String> option) {
        super(option.getName());
        this.access = access;
        this.option = option;
        this.draft = access.get(option);
    }

    @Override
    public void init() {
        int w = Math.min(width - 32, 520);
        int x = (width - w) / 2;
        int y = height / 2 - 10;
        int third = (w - 8) / 3;
        EditBox input = addRenderableWidget(new EditBox(font, x, y, w, 20, title));
        input.setMaxLength(Math.max(1024, draft.length()));
        input.setValue(draft);
        Button done = addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> {
            access.set(option, draft);
            onClose();
        }).bounds(x, y + 28, third, 20).build());
        addRenderableWidget(Button.builder(Component.translatable("controls.reset"), button ->
                input.setValue(access.getDefault(option))).bounds(x + third + 4, y + 28, third, 20).build());
        addRenderableWidget(Button.builder(CommonComponents.GUI_CANCEL, button -> onClose())
                .bounds(x + w - third, y + 28, third, 20).build());
        input.setResponder(value -> {
            draft = value;
            done.active = valid();
        });
        done.active = valid();
        setInitialFocus(input);
    }

    private boolean valid() {
        if (!option.getId().equals("cheats.give_command")) return true;
        return draft.strip().length() <= 256 && (draft.contains("{item_identifier}") || draft.contains("{item_name}"));
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
        graphics.centeredText(font, title, width / 2, height / 2 - 32, 0xFFFFFFFF);
        if (!valid()) graphics.centeredText(font, "{item_identifier} / {item_name}   •   256", width / 2, height / 2 + 46, 0xFFFF8888);
    }

    @Override
    public void onClose() {
        minecraft.gui.setScreen((Screen) access);
    }
}
