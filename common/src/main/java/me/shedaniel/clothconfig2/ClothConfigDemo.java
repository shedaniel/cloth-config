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

package me.shedaniel.clothconfig2;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.platform.InputConstants;
import me.shedaniel.autoconfig.util.Utils;
import me.shedaniel.clothconfig2.api.*;
import me.shedaniel.clothconfig2.gui.entries.*;
import me.shedaniel.clothconfig2.impl.builders.DropdownMenuBuilder;
import me.shedaniel.clothconfig2.impl.builders.SubCategoryBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Util;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.*;
import java.util.stream.Collectors;

public class ClothConfigDemo {
    public static ConfigBuilder getConfigBuilderWithDemo() {
        class Pair<T, R> {
            final T t;
            final R r;
            
            public Pair(T t, R r) {
                this.t = t;
                this.r = r;
            }
            
            public T getLeft() {
                return t;
            }
            
            public R getRight() {
                return r;
            }
            
            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (o == null || getClass() != o.getClass()) return false;
                
                Pair<?, ?> pair = (Pair<?, ?>) o;
                
                if (!Objects.equals(t, pair.t)) return false;
                return Objects.equals(r, pair.r);
            }
            
            @Override
            public int hashCode() {
                int result = t != null ? t.hashCode() : 0;
                result = 31 * result + (r != null ? r.hashCode() : 0);
                return result;
            }
        }
    
        enum DependencyDemoEnum implements SelectionListEntry.Translatable {
            EXCELLENT, GOOD, OKAY, BAD, HORRIBLE;

            @Override
            public String getKey() {
                return "text.cloth-config.demo.enum." + name().toLowerCase(Locale.ROOT);
            }
        }
        
        ConfigBuilder builder = ConfigBuilder.create().setTitle(Component.translatable("title.cloth-config.config"));
        builder.setGlobalized(true);
        builder.setGlobalizedExpanded(false);
        ConfigEntryBuilder entryBuilder = builder.entryBuilder();
        ConfigCategory testing = builder.getOrCreateCategory(Component.translatable("category.cloth-config.testing"));
        testing.addEntry(entryBuilder.startKeyCodeField(Component.translatable("text.cloth-config.demo.key"), InputConstants.UNKNOWN).setDefaultValue(InputConstants.UNKNOWN).build());
        testing.addEntry(entryBuilder.startModifierKeyCodeField(Component.translatable("text.cloth-config.demo.modifier_key"), ModifierKeyCode.of(InputConstants.Type.KEYBOARD.getOrCreate(InputConstants.KEY_O), Modifier.of(false, true, false))).setDefaultValue(ModifierKeyCode.of(InputConstants.Type.KEYBOARD.getOrCreate(InputConstants.KEY_O), Modifier.of(false, true, false))).build());
        testing.addEntry(entryBuilder.startDoubleList(Component.translatable("text.cloth-config.demo.double_list"), Arrays.asList(1d, 2d, 3d)).setDefaultValue(Arrays.asList(1d, 2d, 3d)).build());
        testing.addEntry(entryBuilder.startLongList(Component.translatable("text.cloth-config.demo.long_list"), Arrays.asList(1L, 2L, 3L)).setDefaultValue(Arrays.asList(1L, 2L, 3L)).setInsertButtonEnabled(false).build());
        testing.addEntry(entryBuilder.startStrList(Component.translatable("text.cloth-config.demo.string_list"), Arrays.asList("abc", "xyz")).setTooltip(Component.translatable("text.cloth-config.demo.string_list.tooltip")).setDefaultValue(Arrays.asList("abc", "xyz")).build());
        SubCategoryBuilder colors = entryBuilder.startSubCategory(Component.translatable("text.cloth-config.demo.colors")).setExpanded(true);
        colors.add(entryBuilder.startColorField(Component.translatable("text.cloth-config.demo.color_field"), 0x00ffff).setDefaultValue(0x00ffff).build());
        colors.add(entryBuilder.startColorField(Component.translatable("text.cloth-config.demo.alpha_color_field"), 0xff00ffff).setDefaultValue(0xff00ffff).setAlphaMode(true).build());
        colors.add(entryBuilder.startColorField(Component.translatable("text.cloth-config.demo.alpha_color_field"), 0xffffffff).setDefaultValue(0xffff0000).setAlphaMode(true).build());
        if (Minecraft.getInstance().level != null) {
            colors.add(entryBuilder.startDropdownMenu(Component.translatable("text.cloth-config.demo.lol_apple"), DropdownMenuBuilder.TopCellElementBuilder.ofItemObject(Items.APPLE), DropdownMenuBuilder.CellCreatorBuilder.ofItemObject()).setDefaultValue(Items.APPLE).setSelections(BuiltInRegistries.ITEM.stream().sorted(Comparator.comparing(Item::toString)).collect(Collectors.toCollection(LinkedHashSet::new))).setSaveConsumer(item -> System.out.println("save this " + item)).build());
            colors.add(entryBuilder.startDropdownMenu(Component.translatable("text.cloth-config.demo.lol_apple"), DropdownMenuBuilder.TopCellElementBuilder.ofItemObject(Items.APPLE), DropdownMenuBuilder.CellCreatorBuilder.ofItemObject()).setDefaultValue(Items.APPLE).setSelections(BuiltInRegistries.ITEM.stream().sorted(Comparator.comparing(Item::toString)).collect(Collectors.toCollection(LinkedHashSet::new))).setSaveConsumer(item -> System.out.println("save this " + item)).build());
            colors.add(entryBuilder.startDropdownMenu(Component.translatable("text.cloth-config.demo.lol_apple"), DropdownMenuBuilder.TopCellElementBuilder.ofItemObject(Items.APPLE), DropdownMenuBuilder.CellCreatorBuilder.ofItemObject()).setDefaultValue(Items.APPLE).setSelections(BuiltInRegistries.ITEM.stream().sorted(Comparator.comparing(Item::toString)).collect(Collectors.toCollection(LinkedHashSet::new))).setSaveConsumer(item -> System.out.println("save this " + item)).build());
            colors.add(entryBuilder.startDropdownMenu(Component.translatable("text.cloth-config.demo.lol_apple"), DropdownMenuBuilder.TopCellElementBuilder.ofItemObject(Items.APPLE), DropdownMenuBuilder.CellCreatorBuilder.ofItemObject()).setDefaultValue(Items.APPLE).setSelections(BuiltInRegistries.ITEM.stream().sorted(Comparator.comparing(Item::toString)).collect(Collectors.toCollection(LinkedHashSet::new))).setSaveConsumer(item -> System.out.println("save this " + item)).build());
            colors.add(entryBuilder.startDropdownMenu(Component.translatable("text.cloth-config.demo.lol_apple"), DropdownMenuBuilder.TopCellElementBuilder.ofItemObject(Items.APPLE), DropdownMenuBuilder.CellCreatorBuilder.ofItemObject()).setDefaultValue(Items.APPLE).setSelections(BuiltInRegistries.ITEM.stream().sorted(Comparator.comparing(Item::toString)).collect(Collectors.toCollection(LinkedHashSet::new))).setSaveConsumer(item -> System.out.println("save this " + item)).build());
            SubCategoryBuilder innerColors = entryBuilder.startSubCategory(Component.translatable("text.cloth-config.demo.inner_colors")).setExpanded(true);
            innerColors.add(entryBuilder.startDropdownMenu(Component.translatable("text.cloth-config.demo.lol_apple"), DropdownMenuBuilder.TopCellElementBuilder.ofItemObject(Items.APPLE), DropdownMenuBuilder.CellCreatorBuilder.ofItemObject()).setDefaultValue(Items.APPLE).setSelections(BuiltInRegistries.ITEM.stream().sorted(Comparator.comparing(Item::toString)).collect(Collectors.toCollection(LinkedHashSet::new))).setSaveConsumer(item -> System.out.println("save this " + item)).build());
            innerColors.add(entryBuilder.startDropdownMenu(Component.translatable("text.cloth-config.demo.lol_apple"), DropdownMenuBuilder.TopCellElementBuilder.ofItemObject(Items.APPLE), DropdownMenuBuilder.CellCreatorBuilder.ofItemObject()).setDefaultValue(Items.APPLE).setSelections(BuiltInRegistries.ITEM.stream().sorted(Comparator.comparing(Item::toString)).collect(Collectors.toCollection(LinkedHashSet::new))).setSaveConsumer(item -> System.out.println("save this " + item)).build());
            innerColors.add(entryBuilder.startDropdownMenu(Component.translatable("text.cloth-config.demo.lol_apple"), DropdownMenuBuilder.TopCellElementBuilder.ofItemObject(Items.APPLE), DropdownMenuBuilder.CellCreatorBuilder.ofItemObject()).setDefaultValue(Items.APPLE).setSelections(BuiltInRegistries.ITEM.stream().sorted(Comparator.comparing(Item::toString)).collect(Collectors.toCollection(LinkedHashSet::new))).setSaveConsumer(item -> System.out.println("save this " + item)).build());
            SubCategoryBuilder innerInnerColors = entryBuilder.startSubCategory(Component.translatable("text.cloth-config.demo.inner_inner_colors")).setExpanded(true);
            innerInnerColors.add(entryBuilder.startDropdownMenu(Component.translatable("text.cloth-config.demo.lol_apple"), DropdownMenuBuilder.TopCellElementBuilder.ofItemObject(Items.APPLE), DropdownMenuBuilder.CellCreatorBuilder.ofItemObject()).setDefaultValue(Items.APPLE).setSelections(BuiltInRegistries.ITEM.stream().sorted(Comparator.comparing(Item::toString)).collect(Collectors.toCollection(LinkedHashSet::new))).setSaveConsumer(item -> System.out.println("save this " + item)).build());
            innerInnerColors.add(entryBuilder.startDropdownMenu(Component.translatable("text.cloth-config.demo.lol_apple"), DropdownMenuBuilder.TopCellElementBuilder.ofItemObject(Items.APPLE), DropdownMenuBuilder.CellCreatorBuilder.ofItemObject()).setDefaultValue(Items.APPLE).setSelections(BuiltInRegistries.ITEM.stream().sorted(Comparator.comparing(Item::toString)).collect(Collectors.toCollection(LinkedHashSet::new))).setSaveConsumer(item -> System.out.println("save this " + item)).build());
            innerInnerColors.add(entryBuilder.startDropdownMenu(Component.translatable("text.cloth-config.demo.lol_apple"), DropdownMenuBuilder.TopCellElementBuilder.ofItemObject(Items.APPLE), DropdownMenuBuilder.CellCreatorBuilder.ofItemObject()).setDefaultValue(Items.APPLE).setSelections(BuiltInRegistries.ITEM.stream().sorted(Comparator.comparing(Item::toString)).collect(Collectors.toCollection(LinkedHashSet::new))).setSaveConsumer(item -> System.out.println("save this " + item)).build());
            innerColors.add(innerInnerColors.build());
            colors.add(innerColors.build());
        }
        testing.addEntry(colors.build());
        testing.addEntry(entryBuilder.startDropdownMenu(Component.translatable("text.cloth-config.demo.suggestion_random_int"), DropdownMenuBuilder.TopCellElementBuilder.of(10,
                s -> {
                    try {
                        return Integer.parseInt(s);
                    } catch (NumberFormatException ignored) {
                        
                    }
                    return null;
                })).setDefaultValue(10).setSelections(Lists.newArrayList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)).build());
        testing.addEntry(entryBuilder.startDropdownMenu(Component.translatable("text.cloth-config.demo.selection_random_int"), DropdownMenuBuilder.TopCellElementBuilder.of(10,
                s -> {
                    try {
                        return Integer.parseInt(s);
                    } catch (NumberFormatException ignored) {
                        
                    }
                    return null;
                })).setDefaultValue(5).setSuggestionMode(false).setSelections(Lists.newArrayList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)).build());
        testing.addEntry(new NestedListListEntry<Pair<Integer, Integer>, MultiElementListEntry<Pair<Integer, Integer>>>(
                Component.translatable("text.cloth-config.demo.nice"),
                Lists.newArrayList(new Pair<>(10, 10), new Pair<>(20, 40)),
                false,
                Optional::empty,
                list -> {},
                () -> Lists.newArrayList(new Pair<>(10, 10), new Pair<>(20, 40)),
                entryBuilder.getResetButtonKey(),
                true,
                true,
                (elem, nestedListListEntry) -> {
                    if (elem == null) {
                        Pair<Integer, Integer> newDefaultElemValue = new Pair<>(10, 10);
                        return new MultiElementListEntry<>(Component.translatable("text.cloth-config.demo.pair"), newDefaultElemValue,
                                Lists.newArrayList(entryBuilder.startIntField(Component.translatable("text.cloth-config.demo.left"), newDefaultElemValue.getLeft()).setDefaultValue(10).build(),
                                        entryBuilder.startIntField(Component.translatable("text.cloth-config.demo.right"), newDefaultElemValue.getRight()).setDefaultValue(10).build()),
                                true);
                    } else {
                        return new MultiElementListEntry<>(Component.translatable("text.cloth-config.demo.pair"), elem,
                                Lists.newArrayList(entryBuilder.startIntField(Component.translatable("text.cloth-config.demo.left"), elem.getLeft()).setDefaultValue(10).build(),
                                        entryBuilder.startIntField(Component.translatable("text.cloth-config.demo.right"), elem.getRight()).setDefaultValue(10).build()),
                                true);
                    }
                }
        ));
        
        SubCategoryBuilder depends = entryBuilder.startSubCategory(Component.translatable("text.cloth-config.demo.dependencies")).setExpanded(true);
        BooleanListEntry dependency = entryBuilder.startBooleanToggle(Component.translatable("text.cloth-config.demo.cool_toggle"), false).setTooltip(Component.translatable("text.cloth-config.demo.cool_toggle.tooltip")).build();
        depends.add(dependency);
        Collection<BooleanListEntry> toggles = new LinkedList<>();
        toggles.add(entryBuilder.startBooleanToggle(Component.translatable("text.cloth-config.demo.requirement.work_when_cool"), true)
                .setRequirement(Requirement.isTrue(dependency)).build());
        toggles.add(entryBuilder.startBooleanToggle(Component.translatable("text.cloth-config.demo.requirement.appear_when_cool"), true)
                .setDisplayRequirement(Requirement.isTrue(dependency)).build());
        depends.addAll(toggles);
        depends.add(entryBuilder.startBooleanToggle(Component.translatable("text.cloth-config.demo.requirement.work_when_both"), true)
                .setRequirement(Requirement.all(
                        toggles.stream()
                                .map(toggle -> Requirement.matches(dependency, toggle))
                                .toArray(Requirement[]::new)))
                .build());
        SubCategoryBuilder dependantSub = entryBuilder.startSubCategory(Component.translatable("text.cloth-config.demo.requirement.subcategory"))
                .setRequirement(Requirement.isTrue(dependency));
        dependantSub.add(entryBuilder.startTextDescription(Component.translatable("text.cloth-config.demo.requirement.subcategory.description")).build());
        dependantSub.add(entryBuilder.startBooleanToggle(Component.translatable("text.cloth-config.demo.example_entry"), true).build());
        dependantSub.add(entryBuilder.startBooleanToggle(Component.translatable("text.cloth-config.demo.another_example"), true).build());
        depends.add(dependantSub.build());
        depends.add(entryBuilder.startLongList(Component.translatable("text.cloth-config.demo.even_lists"), Arrays.asList(1L, 2L, 3L)).setDefaultValue(Arrays.asList(1L, 2L, 3L))
                .setRequirement(Requirement.isTrue(dependency)).build());
        EnumListEntry<DependencyDemoEnum> enumDependency = entryBuilder.startEnumSelector(Component.translatable("text.cloth-config.demo.enum_selector"), DependencyDemoEnum.class, DependencyDemoEnum.OKAY).build();
        depends.add(enumDependency);
        IntegerSliderEntry intDependency = entryBuilder.startIntSlider(Component.translatable("text.cloth-config.demo.int_slider"), 50, -100, 100).build();
        depends.add(intDependency);
        depends.add(entryBuilder.startBooleanToggle(Component.translatable("text.cloth-config.demo.requirement.work_when_good"), true).setTooltip(Component.translatable("text.cloth-config.demo.requirement.select_good_tooltip"))
                .setRequirement(Requirement.isValue(enumDependency, DependencyDemoEnum.EXCELLENT, DependencyDemoEnum.GOOD))
                .build());
        depends.add(entryBuilder.startBooleanToggle(Component.translatable("text.cloth-config.demo.requirement.need_good_and_cool"), true).setTooltip(Component.translatable("text.cloth-config.demo.requirement.need_good_and_cool_tooltip"))
                .setRequirement(Requirement.all(
                        Requirement.isTrue(dependency),
                        Requirement.isValue(enumDependency, DependencyDemoEnum.EXCELLENT, DependencyDemoEnum.GOOD)))
                .build());
        depends.add(entryBuilder.startBooleanToggle(Component.translatable("text.cloth-config.demo.requirement.work_when_extreme"), true)
                .setTooltip(Component.translatable("text.cloth-config.demo.requirement.move_slider_tooltip"))
                .setRequirement(Requirement.any(
                        () -> intDependency.getValue() < -70,
                        () -> intDependency.getValue() > 70))
                .build());
    
        testing.addEntry(depends.build());
       
        if (Minecraft.getInstance().level != null) {
            testing.addEntry(entryBuilder.startTextDescription(
                    Component.translatable("text.cloth-config.testing.1",
                            Component.literal("ClothConfig").withStyle(s -> s.withBold(true).withHoverEvent(new HoverEvent.ShowItem(ItemStackTemplate.fromNonEmptyStack(Util.make(new ItemStack(Items.WOOL.pink()), stack -> {
                                stack.set(DataComponents.CUSTOM_NAME, Component.literal("(\u30FB\u2200\u30FB)"));
                                stack.enchant(VanillaRegistries.createWorldLookup().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.EFFICIENCY), 10);
                            }))))),
                            Component.translatable("text.cloth-config.testing.2").withStyle(s -> {
                                try {
                                    return s.withColor(ChatFormatting.BLUE).withHoverEvent(new HoverEvent.ShowText(Component.literal("https://shedaniel.gitbook.io/cloth-config/"))).withClickEvent(new ClickEvent.OpenUrl(new URI("https://shedaniel.gitbook.io/cloth-config/")));
                                } catch (URISyntaxException e) {
                                    throw new RuntimeException(e);
                                }
                            }),
                            Component.translatable("text.cloth-config.testing.3").withStyle(s -> s.withColor(ChatFormatting.GREEN).withClickEvent(new ClickEvent.OpenFile(Utils.getConfigFolder().getParent().resolve("options.txt").toString())))
                    )
            ).build());
        }
        builder.transparentBackground();
        return builder;
    }
}
