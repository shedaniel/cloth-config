/*
 * This file is part of Cloth Config.
 * Copyright (C) 2020 - 2021 shedaniel
 *
 * This program is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 3 of the License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program; if not, write to the Free Software Foundation,
 * Inc., 51 Franklin Street, Fifth Floor, Boston, MA  02110-1301, USA.
 */

package me.shedaniel.autoconfig.gui.registry.api;

import me.shedaniel.clothconfig2.api.AbstractConfigListEntry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jetbrains.annotations.ApiStatus;

import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;

@Environment(EnvType.CLIENT)
public interface GuiRegistryAccess extends GuiProvider, GuiTransformer {
    default List<AbstractConfigListEntry> getAndTransform(
            String i18n,
            Field field,
            Object config,
            Object defaults,
            GuiRegistryAccess registry
    ) {
        runPreHook(i18n, field, config, defaults, registry);
        List<AbstractConfigListEntry> guis = transform(get(i18n, field, config, defaults, registry), i18n, field, config, defaults, registry);
        runPostHook(Collections.unmodifiableList(guis), i18n, field, config, defaults, registry);
        return guis;
    }
    
    @ApiStatus.Internal
    void runPreHook(
            String i18n,
            Field field,
            Object config,
            Object defaults,
            GuiRegistryAccess registry
    );
    
    @ApiStatus.Internal
    void runPostHook(
            List<AbstractConfigListEntry> guis,
            String i18n,
            Field field,
            Object config,
            Object defaults,
            GuiRegistryAccess registry
    );
}
