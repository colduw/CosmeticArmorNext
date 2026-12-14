package lain.mods.cos.impl;

import lain.mods.cos.impl.client.ButtonStyles;
import lain.mods.cos.impl.client.ToggleStyles;
import lain.mods.cos.init.ModConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ComponentPath;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.components.events.ContainerEventHandler;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.layouts.*;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.navigation.FocusNavigationEvent;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.common.ForgeConfigSpec.BooleanValue;
import net.minecraftforge.common.ForgeConfigSpec.IntValue;
import net.minecraftforge.common.ForgeConfigSpec.EnumValue;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;

import javax.annotation.Nonnull;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ModConfigs {
    public static BooleanValue CosArmorGuiButton_Hidden;
    public static IntValue CosArmorGuiButton_Left;
    public static IntValue CosArmorGuiButton_Top;

    public static BooleanValue CosArmorToggleButton_Hidden;
    public static IntValue CosArmorToggleButton_Left;
    public static IntValue CosArmorToggleButton_Top;

    public static BooleanValue CosArmorCreativeGuiButton_Hidden;
    public static IntValue CosArmorCreativeGuiButton_Left;
    public static IntValue CosArmorCreativeGuiButton_Top;

    public static EnumValue<ToggleStyles> CosArmorToggleStyle;
    public static IntValue CosArmorToggleStyle_Inactive;
    public static IntValue CosArmorToggleStyle_Active;

    public static EnumValue<ButtonStyles> CosArmorButtonStyle;
    public static IntValue CosArmorButtonStyle_Inactive;
    public static IntValue CosArmorButtonStyle_Active;

    public static IntValue CosArmorButtonActiveGradientStart;
    public static IntValue CosArmorButtonActiveGradientEnd;
    public static IntValue CosArmorButtonInactiveGradientStart;
    public static IntValue CosArmorButtonInactiveGradientEnd;
    public static IntValue CosArmorToggleActiveGradientStart;
    public static IntValue CosArmorToggleActiveGradientEnd;
    public static IntValue CosArmorToggleInactiveGradientStart;
    public static IntValue CosArmorToggleInactiveGradientEnd;

    public static IntValue CosArmorTextColor;
    public static IntValue CosArmorCraftingTextColor;

    public static BooleanValue CosArmorVerticalSlots;
    public static IntValue CosArmorRecipeBook_Left;
    public static IntValue CosArmorRecipeBook_Top;

    public static BooleanValue CosArmorKeepThroughDeath;
    public static BooleanValue CosArmorDisableRecipeBook;
    public static BooleanValue CosArmorDisableCosHatCommand;
    public static BooleanValue CosArmorDisableUpdateChecks;
    public static BooleanValue CosArmorDisableGraveStoneCorpseCompat;

    public static void registerConfigs() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, new ForgeConfigSpec.Builder() {
            {
                comment("These settings only affects client").push("Client");
                CosArmorGuiButton_Hidden = comment("Whether or not to hide the button for opening Cosmetic Armor Inventory")
                        .translation("cos.config.CosArmorGuiButton_Hidden")
                        .define("CosArmorGuiButton_Hidden", false);
                CosArmorGuiButton_Left = comment("The horizontal pixel distance from the origin point of player inventory gui")
                        .translation("cos.config.CosArmorGuiButton_Left")
                        .defineInRange("CosArmorGuiButton_Left", 66, Integer.MIN_VALUE, Integer.MAX_VALUE);
                CosArmorGuiButton_Top = comment("The vertical pixel distance from the origin point of player inventory gui")
                        .translation("cos.config.CosArmorGuiButton_Top")
                        .defineInRange("CosArmorGuiButton_Top", 69, Integer.MIN_VALUE, Integer.MAX_VALUE);
                CosArmorToggleButton_Hidden = comment("Whether or not to hide the button for toggling the mod temporarily on client side")
                        .translation("cos.config.CosArmorToggleButton_Hidden")
                        .define("CosArmorToggleButton_Hidden", false);
                CosArmorToggleButton_Left = comment("The horizontal pixel distance from the origin point of player inventory gui")
                        .translation("cos.config.CosArmorToggleButton_Left")
                        .defineInRange("CosArmorToggleButton_Left", 59, Integer.MIN_VALUE, Integer.MAX_VALUE);
                CosArmorToggleButton_Top = comment("The vertical pixel distance from the origin point of player inventory gui")
                        .translation("cos.config.CosArmorToggleButton_Top")
                        .defineInRange("CosArmorToggleButton_Top", 72, Integer.MIN_VALUE, Integer.MAX_VALUE);
                CosArmorCreativeGuiButton_Hidden = comment("Whether or not to hide the button for opening Cosmetic Armor Inventory in Creative Inventory")
                        .translation("cos.config.CosArmorCreativeGuiButton_Hidden")
                        .define("CosArmorCreativeGuiButton_Hidden", false);
                CosArmorCreativeGuiButton_Left = comment("The horizontal pixel distance from the origin point of creative inventory gui")
                        .translation("cos.config.CosArmorCreativeGuiButton_Left")
                        .defineInRange("CosArmorCreativeGuiButton_Left", 96, Integer.MIN_VALUE, Integer.MAX_VALUE);
                CosArmorCreativeGuiButton_Top = comment("The vertical pixel distance from the origin point of creative inventory gui")
                        .translation("cos.config.CosArmorCreativeGuiButton_Top")
                        .defineInRange("CosArmorCreativeGuiButton_Top", 40, Integer.MIN_VALUE, Integer.MAX_VALUE);
                CosArmorTextColor = comment("Color of the Cosmetic Armor Button Text when Hovered")
                        .translation("cos.config.CosArmorTextColor")
                        .defineInRange("CosArmorTextColor", 0xFFFFFF, 0, 0xFFFFFF);
                CosArmorCraftingTextColor = comment("Color of the drawn Crafting Text")
                        .translation("cos.config.CosArmorCraftingTextColor")
                        .defineInRange("CosArmorCraftingTextColor", 0x404040, 0, 0xFFFFFF);
                CosArmorDisableUpdateChecks = comment("Whether or not to disable the update check messages whenever a world is joined")
                        .translation("cos.config.CosArmorDisableUpdateChecks")
                        .define("CosArmorDisableUpdateChecks", false);
                CosArmorVerticalSlots = comment("Whether or not to show the cosmetic armor slots vertically or not")
                        .translation("cos.config.CosArmorVerticalSlots")
                        .define("CosArmorVerticalSlots", false);
                CosArmorRecipeBook_Left = comment("The horizontal pixel distance of the recipe book from the origin point of the inventory gui")
                        .translation("cos.config.CosArmorRecipeBook_Left")
                        .defineInRange("CosArmorRecipeBook_Left", 76, Integer.MIN_VALUE, Integer.MAX_VALUE);
                CosArmorRecipeBook_Top = comment("The vertical pixel distance of the recipe book from the origin point of the inventory gui")
                        .translation("cos.config.CosArmorRecipeBook_Top")
                        .defineInRange("CosArmorRecipeBook_Top", 27, Integer.MIN_VALUE, Integer.MAX_VALUE);

                    comment("Button Styling").push("ButtonStyling");
                    CosArmorToggleStyle = comment("Style of the Toggle Buttons")
                            .translation("cos.config.CosArmorToggleStyle")
                            .defineEnum("CosArmorToggleStyle", ToggleStyles.DEFAULT);
                    CosArmorToggleStyle_Inactive = comment("Style of the Toggle Button when it's not active, only applied if CUSTOM_COLOR is used")
                            .translation("cos.config.CosArmorToggleStyle_Inactive")
                            .defineInRange("CosArmorToggleStyle_Inactive", 0x2C2C2C, 0, 0xFFFFFF);
                    CosArmorToggleStyle_Active = comment("Style of the Toggle Button when it's active, only applied if CUSTOM_COLOR is used")
                            .translation("cos.config.CosArmorToggleStyle_Active")
                            .defineInRange("CosArmorToggleStyle_Active", 0xF0F0F0, 0, 0xFFFFFF);
                    CosArmorButtonStyle = comment("Style of the Cosmetic Armor Button")
                            .translation("cos.config.CosArmorButtonStyle")
                            .defineEnum("CosArmorButtonStyle", ButtonStyles.DEFAULT);
                    CosArmorButtonStyle_Inactive = comment("Style of the Cosmetic Armor Button when it's not active, only applied if CUSTOM_COLOR is used")
                            .translation("cos.config.CosArmorButtonStyle_Inactive")
                            .defineInRange("CosArmorButtonStyle_Inactive", 0x2C2C2C, 0, 0xFFFFFF);
                    CosArmorButtonStyle_Active = comment("Style of the Cosmetic Armor Button when it's active, only applied if CUSTOM_COLOR is used")
                            .translation("cos.config.CosArmorButtonStyle_Active")
                            .defineInRange("CosArmorButtonStyle_Active", 0xF0F0F0, 0, 0xFFFFFF);

                    comment("Gradient Button Styling").push("GradientButtonStyling");
                    CosArmorButtonActiveGradientStart = comment("The starting color for the gradient on the Cosmetic Armor Button, while it is active")
                            .translation("cos.config.CosArmorButtonActiveGradientStart")
                            .defineInRange("CosArmorButtonActiveGradientStart", 0xE9E9E9, 0, 0xFFFFFF);
                    CosArmorButtonActiveGradientEnd = comment("The ending color for the gradient on the Cosmetic Armor Button, while it is active")
                            .translation("cos.config.CosArmorButtonActiveGradientEnd")
                            .defineInRange("CosArmorButtonActiveGradientEnd", 0x9A9A9A, 0, 0xFFFFFF);
                    CosArmorButtonInactiveGradientStart = comment("The starting color for the gradient on the Cosmetic Armor Button, while it is inactive")
                            .translation("cos.config.CosArmorButtonInactiveGradientStart")
                            .defineInRange("CosArmorButtonInactiveGradientStart", 0x707070, 0, 0xFFFFFF);
                    CosArmorButtonInactiveGradientEnd = comment("The ending color for the gradient on the Cosmetic Armor Button, while it is inactive")
                            .translation("cos.config.CosArmorButtonInactiveGradientEnd")
                            .defineInRange("CosArmorButtonInactiveGradientEnd", 0x454545, 0, 0xFFFFFF);
                    CosArmorToggleActiveGradientStart = comment("The starting color for the gradient on the Cosmetic Armor Toggle Button, while it is active")
                            .translation("cos.config.CosArmorToggleActiveGradientStart")
                            .defineInRange("CosArmorToggleActiveGradientStart", 0xE9E9E9, 0, 0xFFFFFF);
                    CosArmorToggleActiveGradientEnd = comment("The ending color for the gradient on the Cosmetic Armor Toggle Button, while it is active")
                            .translation("cos.config.CosArmorToggleActiveGradientEnd")
                            .defineInRange("CosArmorToggleActiveGradientEnd", 0x9A9A9A, 0, 0xFFFFFF);
                    CosArmorToggleInactiveGradientStart = comment("The starting color for the gradient on the Cosmetic Armor Toggle Button, while it is inactive")
                            .translation("cos.config.CosArmorToggleInactiveGradientStart")
                            .defineInRange("CosArmorToggleInactiveGradientStart", 0x707070, 0, 0xFFFFFF);
                    CosArmorToggleInactiveGradientEnd = comment("The ending color for the gradient on the Cosmetic Armor Toggle Button, while it is inactive")
                            .translation("cos.config.CosArmorToggleInactiveGradientEnd")
                            .defineInRange("CosArmorToggleInactiveGradientEnd", 0x454545, 0, 0xFFFFFF);
                    pop(2);
                pop();
            }
        }.build());
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, new ForgeConfigSpec.Builder() {
            {
                comment("These settings affects both server and client").push("Common");
                CosArmorKeepThroughDeath = comment("Whether or not to keep items in cosmetic armor slots in the event of player death")
                        .translation("cos.config.CosArmorKeepThroughDeath")
                        .define("CosArmorKeepThroughDeath", false);
                CosArmorDisableRecipeBook = comment("Whether or not to disable the Recipe Book in the Cosmetic Armor Inventory")
                        .translation("cos.config.CosArmorDisableRecipeBook")
                        .define("CosArmorDisableRecipeBook", false);
                CosArmorDisableCosHatCommand = comment("Whether or not to disable the /coshat command")
                        .translation("cos.config.CosArmorDisableCosHatCommand")
                        .define("CosArmorDisableCosHatCommand", false);
                CosArmorDisableGraveStoneCorpseCompat = comment("Whether or not to disable GraveStones / Corpse compatibility")
                        .translation("cos.config.CosArmorDisableGraveStoneCorpseCompat")
                        .define("CosArmorDisableGraveStoneCorpseCompat", false);
                pop();
            }
        }.build());
    }

    public static void registerConfigScreen() {
        ConfigMenu.register();
    }

    // my hope is that whoever sees this config menu will immediately want to switch to the fabric
    // or neoforge build
    public static class ConfigMenu extends Screen {
        public final Screen parent;
        public ConfigMenu(Screen parent) {
            super(Component.translatable("cos.key.category"));
            this.parent = parent;
        }

        public static void register() {
            ModLoadingContext.get().registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class, () -> new ConfigScreenHandler.ConfigScreenFactory((minecraft, screen) -> new ConfigMenu(screen)));
        }

        @Override
        protected void init() {
            GridLayout.RowHelper clientLayout = new GridLayout().createRowHelper(1);

            int maxWidth = width / 2 - 20;

            // CosArmorGuiButton_Hidden
            Checkbox CosArmorGuiButtonHidden = createCheckbox(CosArmorGuiButton_Hidden, "cos.config.CosArmorGuiButton_Hidden", maxWidth);
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(CosArmorGuiButtonHidden);

            // CosArmorGuiButton_Left
            EditBox CosArmorGuiButtonLeft = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorGuiButton_Left"));
            CosArmorGuiButtonLeft.setValue(CosArmorGuiButton_Left.get().toString());
            CosArmorGuiButtonLeft.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorGuiButton_Left.tooltip")));
            CosArmorGuiButtonLeft.setResponder(s -> {
                try {
                    CosArmorGuiButton_Left.set(Integer.parseInt(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorGuiButton_Left could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorGuiButtonLeft.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorGuiButtonLeft);

            // CosArmorGuiButton_Top
            EditBox CosArmorGuiButtonTop = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorGuiButton_Top"));
            CosArmorGuiButtonTop.setValue(CosArmorGuiButton_Top.get().toString());
            CosArmorGuiButtonTop.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorGuiButton_Top.tooltip")));
            CosArmorGuiButtonTop.setResponder(s -> {
                try {
                    CosArmorGuiButton_Top.set(Integer.parseInt(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorGuiButton_Top could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorGuiButtonTop.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorGuiButtonTop);

            // CosArmorToggleButton_Hidden
            Checkbox CosArmorToggleButtonHidden = createCheckbox(CosArmorToggleButton_Hidden, "cos.config.CosArmorToggleButton_Hidden", maxWidth);
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(CosArmorToggleButtonHidden);

            // CosArmorToggleButton_Left
            EditBox CosArmorToggleButtonLeft = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorToggleButton_Left"));
            CosArmorToggleButtonLeft.setValue(CosArmorToggleButton_Left.get().toString());
            CosArmorToggleButtonLeft.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorToggleButton_Left.tooltip")));
            CosArmorToggleButtonLeft.setResponder(s -> {
                try {
                    CosArmorToggleButton_Left.set(Integer.parseInt(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorToggleButton_Left could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorToggleButtonLeft.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorToggleButtonLeft);

            // CosArmorToggleButton_Top
            EditBox CosArmorToggleButtonTop = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorToggleButton_Top"));
            CosArmorToggleButtonTop.setValue(CosArmorToggleButton_Top.get().toString());
            CosArmorToggleButtonTop.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorToggleButton_Top.tooltip")));
            CosArmorToggleButtonTop.setResponder(s -> {
                try {
                    CosArmorToggleButton_Top.set(Integer.parseInt(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorToggleButton_Top could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorToggleButtonTop.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorToggleButtonTop);

            // CosArmorCreativeGuiButton_Hidden
            Checkbox CosArmorCreativeGuiButtonHidden = createCheckbox(CosArmorCreativeGuiButton_Hidden,"cos.config.CosArmorCreativeGuiButton_Hidden", maxWidth);
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(CosArmorCreativeGuiButtonHidden);

            // CosArmorCreativeGuiButton_Left
            EditBox CosArmorCreativeGuiButtonLeft = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorCreativeGuiButton_Left"));
            CosArmorCreativeGuiButtonLeft.setValue(CosArmorCreativeGuiButton_Left.get().toString());
            CosArmorCreativeGuiButtonLeft.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorCreativeGuiButton_Left.tooltip")));
            CosArmorCreativeGuiButtonLeft.setResponder(s -> {
                try {
                    CosArmorCreativeGuiButton_Left.set(Integer.parseInt(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorCreativeGuiButton_Left could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorCreativeGuiButtonLeft.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorCreativeGuiButtonLeft);

            // CosArmorCreativeGuiButton_Top
            EditBox CosArmorCreativeGuiButtonTop = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorCreativeGuiButton_Top"));
            CosArmorCreativeGuiButtonTop.setValue(CosArmorCreativeGuiButton_Top.get().toString());
            CosArmorCreativeGuiButtonTop.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorCreativeGuiButton_Top.tooltip")));
            CosArmorCreativeGuiButtonTop.setResponder(s -> {
                try {
                    CosArmorCreativeGuiButton_Top.set(Integer.parseInt(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorCreativeGuiButton_Top could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorCreativeGuiButtonTop.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorCreativeGuiButtonTop);

            // CosArmorTextColor
            EditBox CosArmorTextColorButton = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorTextColor"));
            CosArmorTextColorButton.setValue(CosArmorTextColor.get().toString());
            CosArmorTextColorButton.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorTextColor.tooltip")));
            CosArmorTextColorButton.setResponder(s -> {
                try {
                    CosArmorTextColor.set(Integer.decode(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorTextColor could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorTextColorButton.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorTextColorButton);

            // CosArmorCraftingTextColor
            EditBox CosArmorCraftingTextColorButton = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorCraftingTextColor"));
            CosArmorCraftingTextColorButton.setValue(CosArmorCraftingTextColor.get().toString());
            CosArmorCraftingTextColorButton.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorCraftingTextColor.tooltip")));
            CosArmorCraftingTextColorButton.setResponder(s -> {
                try {
                    CosArmorCraftingTextColor.set(Integer.decode(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorCraftingTextColor could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorCraftingTextColorButton.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorCraftingTextColorButton);

            // CosArmorDisableUpdateChecks
            Checkbox CosArmorDisableUpdateChecksBox = createCheckbox(CosArmorDisableUpdateChecks, "cos.config.CosArmorDisableUpdateChecks", maxWidth);
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(CosArmorDisableUpdateChecksBox);

            // CosArmorVerticalSlots
            Checkbox CosArmorVerticalSlotsBox = createCheckbox(CosArmorVerticalSlots, "cos.config.CosArmorVerticalSlots", maxWidth);
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(CosArmorVerticalSlotsBox);

            // CosArmorRecipeBook_Left
            EditBox CosArmorRecipeBookButtonLeft = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorRecipeBook_Left"));
            CosArmorRecipeBookButtonLeft.setValue(CosArmorRecipeBook_Left.get().toString());
            CosArmorRecipeBookButtonLeft.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorRecipeBook_Left.tooltip")));
            CosArmorRecipeBookButtonLeft.setResponder(s -> {
                try {
                    CosArmorRecipeBook_Left.set(Integer.parseInt(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorRecipeBook_Left could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorRecipeBookButtonLeft.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorRecipeBookButtonLeft);

            // CosArmorRecipeBook_Top
            EditBox CosArmorRecipeBookButtonTop = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorRecipeBook_Top"));
            CosArmorRecipeBookButtonTop.setValue(CosArmorRecipeBook_Top.get().toString());
            CosArmorRecipeBookButtonTop.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorRecipeBook_Top.tooltip")));
            CosArmorRecipeBookButtonTop.setResponder(s -> {
                try {
                    CosArmorRecipeBook_Top.set(Integer.parseInt(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorRecipeBook_Top could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorRecipeBookButtonTop.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorRecipeBookButtonTop);

            // ButtonStyling
            Button goToButtonStylingMenu = Button.builder(Component.translatable("cosmeticarmorreworked.configuration.ButtonStyling"), button -> minecraft.setScreen(new ButtonStylingMenu(this)))
                    .width(100)
                    .build();
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(goToButtonStylingMenu);

            /// COMMON
            GridLayout.RowHelper commonLayout = new GridLayout().createRowHelper(1);

            // CosArmorKeepThroughDeath
            Checkbox CosArmorKeepThroughDeathButton = createCheckbox(CosArmorKeepThroughDeath, "cos.config.CosArmorKeepThroughDeath", maxWidth);
            commonLayout.addChild(SpacerElement.height(15));
            commonLayout.addChild(CosArmorKeepThroughDeathButton);

            // CosArmorDisableRecipeBook
            Checkbox CosArmorDisableRecipeBookButton = createCheckbox(CosArmorDisableRecipeBook, "cos.config.CosArmorDisableRecipeBook", maxWidth);
            commonLayout.addChild(SpacerElement.height(15));
            commonLayout.addChild(CosArmorDisableRecipeBookButton);

            // CosArmorDisableCosHatCommand
            Checkbox CosArmorDisableCosHatCommandButton = createCheckbox(CosArmorDisableCosHatCommand, "cos.config.CosArmorDisableCosHatCommand", maxWidth);
            commonLayout.addChild(SpacerElement.height(15));
            commonLayout.addChild(CosArmorDisableCosHatCommandButton);

            // CosArmorDisableGraveStoneCorpseCompat
            Checkbox CosArmorDisableGraveStoneCorpseCompatButton = createCheckbox(CosArmorDisableGraveStoneCorpseCompat, "cos.config.CosArmorDisableGraveStoneCorpseCompat", maxWidth);
            commonLayout.addChild(SpacerElement.height(15));
            commonLayout.addChild(CosArmorDisableGraveStoneCorpseCompatButton);

            /// CLIENT
            ScrollableLayout clientScroll = new ScrollableLayout(minecraft, clientLayout.getGrid(), 100);
            clientScroll.setMaxHeight(height - 50);
            clientScroll.setPosition(20, 20);
            clientScroll.arrangeElements();
            clientScroll.visitWidgets(this::addRenderableWidget);

            /// COMMON
            ScrollableLayout commonScroll = new ScrollableLayout(minecraft, commonLayout.getGrid(), 100);
            commonScroll.setMinWidth(width / 2 - 100);
            commonScroll.setMaxHeight(height - 50);
            commonScroll.setPosition(width / 2 + 20, 20);
            commonScroll.arrangeElements();
            commonScroll.visitWidgets(this::addRenderableWidget);

            Button backButton = Button.builder(Component.translatable("gui.back"), button -> onClose())
                    .pos(0, height - 20)
                    .build();

            addRenderableWidget(backButton);
        }

        @Nonnull
        private Checkbox createCheckbox(BooleanValue value, String translationKey, int maxWidth) {
            Checkbox thisCheckbox = new Checkbox(0, 0, maxWidth - 40, 20, Component.translatable(translationKey), value.get()) {
                @Override
                public void onPress() {
                    super.onPress();
                    value.set(selected());
                }
            };
            thisCheckbox.setTooltip(Tooltip.create(Component.translatable(translationKey + ".tooltip")));
            return thisCheckbox;
        }

        @Override
        public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
            renderBackground(graphics);
            super.render(graphics, mouseX, mouseY, partialTicks);

            graphics.drawString(font, Component.translatable("cosmeticarmorreworked.configuration.Client"), 80, 30 - font.lineHeight - 10, 0xFFFFFFFF, true);
            graphics.drawString(font, Component.translatable("cosmeticarmorreworked.configuration.Common"), width / 2 + 35, 30 - font.lineHeight - 10, 0xFFFFFFFF, true);
        }

        @Override
        public void onClose() {
            CosArmorGuiButton_Hidden.save();
            CosArmorKeepThroughDeath.save();
            minecraft.setScreen(parent);
        }
    }

    public static class ButtonStylingMenu extends Screen {
        public final Screen parent;
        public ButtonStylingMenu(Screen parent) {
            super(Component.translatable("cos.key.category"));
            this.parent = parent;
        }

        @Override
        public void init() {
            GridLayout.RowHelper clientLayout = new GridLayout().createRowHelper(1);

            int maxWidth = width / 2;

            // CosArmorToggleStyle
            CycleButton<ToggleStyles> CosArmorToggleStyleButton = CycleButton.<ToggleStyles>builder(b -> Component.translatable("cos.config.CosArmorToggleStyle."+b.name()))
                    .withValues(ToggleStyles.values())
                    .withInitialValue(CosArmorToggleStyle.get())
                    .withTooltip(t -> Tooltip.create(Component.translatable("cos.config.CosArmorToggleStyle.tooltip")))
                    .create(0, 0, 200, 20, Component.translatable("cos.config.CosArmorToggleStyle"),
                            (btn, value) -> CosArmorToggleStyle.set(value));
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(CosArmorToggleStyleButton);

            // CosArmorToggleStyle_Inactive
            EditBox CosArmorToggleStyleInactiveButton = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorToggleStyle_Inactive"));
            CosArmorToggleStyleInactiveButton.setValue(CosArmorToggleStyle_Inactive.get().toString());
            CosArmorToggleStyleInactiveButton.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorToggleStyle_Inactive.tooltip")));
            CosArmorToggleStyleInactiveButton.setResponder(s -> {
                try {
                    CosArmorToggleStyle_Inactive.set(Integer.decode(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorToggleStyle_Inactive could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorToggleStyleInactiveButton.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorToggleStyleInactiveButton);

            // CosArmorToggleStyle_Active
            EditBox CosArmorToggleStyleActiveButton = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorToggleStyle_Active"));
            CosArmorToggleStyleActiveButton.setValue(CosArmorToggleStyle_Active.get().toString());
            CosArmorToggleStyleActiveButton.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorToggleStyle_Active.tooltip")));
            CosArmorToggleStyleActiveButton.setResponder(s -> {
                try {
                    CosArmorToggleStyle_Active.set(Integer.decode(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorToggleStyle_Active could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorToggleStyleActiveButton.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorToggleStyleActiveButton);

            // CosArmorButtonStyle
            CycleButton<ButtonStyles> CosArmorButtonStyleButton = CycleButton.<ButtonStyles>builder(b -> Component.translatable("cos.config.CosArmorButtonStyle."+b.name()))
                    .withValues(ButtonStyles.values())
                    .withInitialValue(CosArmorButtonStyle.get())
                    .withTooltip(t -> Tooltip.create(Component.translatable("cos.config.CosArmorButtonStyle.tooltip")))
                    .create(0, 0, 200, 20, Component.translatable("cos.config.CosArmorButtonStyle"),
                            (btn, value) -> CosArmorButtonStyle.set(value));
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(CosArmorButtonStyleButton);

            // CosArmorButtonStyle_Inactive
            EditBox CosArmorButtonStyleInactiveButton = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorButtonStyle_Inactive"));
            CosArmorButtonStyleInactiveButton.setValue(CosArmorButtonStyle_Inactive.get().toString());
            CosArmorButtonStyleInactiveButton.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorButtonStyle_Inactive.tooltip")));
            CosArmorButtonStyleInactiveButton.setResponder(s -> {
                try {
                    CosArmorButtonStyle_Inactive.set(Integer.decode(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorButtonStyle_Inactive could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorButtonStyleInactiveButton.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorButtonStyleInactiveButton);

            // CosArmorButtonStyle_Active
            EditBox CosArmorButtonStyleActiveButton = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorButtonStyle_Active"));
            CosArmorButtonStyleActiveButton.setValue(CosArmorButtonStyle_Active.get().toString());
            CosArmorButtonStyleActiveButton.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorButtonStyle_Active.tooltip")));
            CosArmorButtonStyleActiveButton.setResponder(s -> {
                try {
                    CosArmorButtonStyle_Active.set(Integer.decode(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorButtonStyle_Active could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorButtonStyleActiveButton.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorButtonStyleActiveButton);

            // GradientButtonStyling
            Button goToButtonStylingMenu = Button.builder(Component.translatable("cosmeticarmorreworked.configuration.GradientButtonStyling"), button -> minecraft.setScreen(new GradientButtonStylingMenu(this)))
                    .width(200)
                    .build();
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(goToButtonStylingMenu);

            /// CLIENT
            ScrollableLayout clientScroll = new ScrollableLayout(minecraft, clientLayout.getGrid(), 100);
            clientScroll.setMinWidth(maxWidth);
            clientScroll.setMaxHeight(height - 50);
            clientScroll.setPosition(width / 4, 20);
            clientScroll.arrangeElements();
            clientScroll.visitWidgets(this::addRenderableWidget);

            Button backButton = Button.builder(Component.translatable("gui.back"), button -> onClose())
                    .pos(0, height - 20)
                    .build();

            addRenderableWidget(backButton);
        }

        @Override
        public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
            renderBackground(graphics);
            super.render(graphics, mouseX, mouseY, partialTicks);

            graphics.drawString(font, Component.translatable("cosmeticarmorreworked.configuration.ButtonStyling"), width / 2 - 30, 30 - font.lineHeight - 10, 0xFFFFFFFF, true);
        }

        @Override
        public void onClose() {
            minecraft.setScreen(parent);
        }
    }

    public static class GradientButtonStylingMenu extends Screen {
        public final Screen parent;
        public GradientButtonStylingMenu(Screen parent) {
            super(Component.translatable("cos.key.category"));
            this.parent = parent;
        }

        @Override
        public void init() {
            GridLayout.RowHelper clientLayout = new GridLayout().createRowHelper(1);

            int maxWidth = width / 2;

            // CosArmorButtonActiveGradientStart
            EditBox CosArmorButtonActiveGradientStartButton = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorButtonActiveGradientStart"));
            CosArmorButtonActiveGradientStartButton.setValue(CosArmorButtonActiveGradientStart.get().toString());
            CosArmorButtonActiveGradientStartButton.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorButtonActiveGradientStart.tooltip")));
            CosArmorButtonActiveGradientStartButton.setResponder(s -> {
                try {
                    CosArmorButtonActiveGradientStart.set(Integer.decode(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorButtonActiveGradientStart could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorButtonActiveGradientStartButton.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorButtonActiveGradientStartButton);

            // CosArmorButtonActiveGradientEnd
            EditBox CosArmorButtonActiveGradientEndButton = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorButtonActiveGradientEnd"));
            CosArmorButtonActiveGradientEndButton.setValue(CosArmorButtonActiveGradientEnd.get().toString());
            CosArmorButtonActiveGradientEndButton.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorButtonActiveGradientEnd.tooltip")));
            CosArmorButtonActiveGradientEndButton.setResponder(s -> {
                try {
                    CosArmorButtonActiveGradientEnd.set(Integer.decode(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorButtonActiveGradientEnd could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorButtonActiveGradientEndButton.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorButtonActiveGradientEndButton);

            // CosArmorButtonInactiveGradientStart
            EditBox CosArmorButtonInactiveGradientStartButton = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorButtonInactiveGradientStart"));
            CosArmorButtonInactiveGradientStartButton.setValue(CosArmorButtonInactiveGradientStart.get().toString());
            CosArmorButtonInactiveGradientStartButton.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorButtonInactiveGradientStart.tooltip")));
            CosArmorButtonInactiveGradientStartButton.setResponder(s -> {
                try {
                    CosArmorButtonInactiveGradientStart.set(Integer.decode(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorButtonInactiveGradientStart could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorButtonInactiveGradientStartButton.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorButtonInactiveGradientStartButton);

            // CosArmorButtonInactiveGradientEnd
            EditBox CosArmorButtonInactiveGradientEndButton = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorButtonInactiveGradientEnd"));
            CosArmorButtonInactiveGradientEndButton.setValue(CosArmorButtonInactiveGradientEnd.get().toString());
            CosArmorButtonInactiveGradientEndButton.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorButtonInactiveGradientEnd.tooltip")));
            CosArmorButtonInactiveGradientEndButton.setResponder(s -> {
                try {
                    CosArmorButtonInactiveGradientEnd.set(Integer.decode(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorButtonInactiveGradientEnd could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorButtonInactiveGradientEndButton.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorButtonInactiveGradientEndButton);

            // CosArmorToggleActiveGradientStart
            EditBox CosArmorToggleActiveGradientStartButton = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorToggleActiveGradientStart"));
            CosArmorToggleActiveGradientStartButton.setValue(CosArmorToggleActiveGradientStart.get().toString());
            CosArmorToggleActiveGradientStartButton.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorToggleActiveGradientStart.tooltip")));
            CosArmorToggleActiveGradientStartButton.setResponder(s -> {
                try {
                    CosArmorToggleActiveGradientStart.set(Integer.decode(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorToggleActiveGradientStart could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorToggleActiveGradientStartButton.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorToggleActiveGradientStartButton);

            // CosArmorToggleActiveGradientEnd
            EditBox CosArmorToggleActiveGradientEndButton = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorToggleActiveGradientEnd"));
            CosArmorToggleActiveGradientEndButton.setValue(CosArmorToggleActiveGradientEnd.get().toString());
            CosArmorToggleActiveGradientEndButton.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorToggleActiveGradientEnd.tooltip")));
            CosArmorToggleActiveGradientEndButton.setResponder(s -> {
                try {
                    CosArmorToggleActiveGradientEnd.set(Integer.decode(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorToggleActiveGradientEnd could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorToggleActiveGradientEndButton.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorToggleActiveGradientEndButton);

            // CosArmorToggleInactiveGradientStart
            EditBox CosArmorToggleInactiveGradientStartButton = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorToggleInactiveGradientStart"));
            CosArmorToggleInactiveGradientStartButton.setValue(CosArmorToggleInactiveGradientStart.get().toString());
            CosArmorToggleInactiveGradientStartButton.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorToggleInactiveGradientStart.tooltip")));
            CosArmorToggleInactiveGradientStartButton.setResponder(s -> {
                try {
                    CosArmorToggleInactiveGradientStart.set(Integer.decode(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorToggleInactiveGradientStart could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorToggleInactiveGradientStartButton.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorToggleInactiveGradientStartButton);

            // CosArmorToggleInactiveGradientEnd
            EditBox CosArmorToggleInactiveGradientEndButton = new EditBox(font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorToggleInactiveGradientEnd"));
            CosArmorToggleInactiveGradientEndButton.setValue(CosArmorToggleInactiveGradientEnd.get().toString());
            CosArmorToggleInactiveGradientEndButton.setTooltip(Tooltip.create(Component.translatable("cos.config.CosArmorToggleInactiveGradientEnd.tooltip")));
            CosArmorToggleInactiveGradientEndButton.setResponder(s -> {
                try {
                    CosArmorToggleInactiveGradientEnd.set(Integer.decode(s));
                } catch (Exception e) {
                    ModObjects.logger.warn("CosArmorToggleInactiveGradientEnd could not be parsed as number: {}", e.getMessage());
                }
            });
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(new MultiLineTextWidget(CosArmorToggleInactiveGradientEndButton.getMessage(), font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorToggleInactiveGradientEndButton);

            /// CLIENT
            ScrollableLayout clientScroll = new ScrollableLayout(minecraft, clientLayout.getGrid(), 100);
            clientScroll.setMinWidth(maxWidth);
            clientScroll.setMaxHeight(height - 50);
            clientScroll.setPosition(width / 4, 20);
            clientScroll.arrangeElements();
            clientScroll.visitWidgets(this::addRenderableWidget);

            Button backButton = Button.builder(Component.translatable("gui.back"), button -> onClose())
                    .pos(0, height - 20)
                    .build();

            addRenderableWidget(backButton);
        }

        @Override
        public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
            renderBackground(graphics);
            super.render(graphics, mouseX, mouseY, partialTicks);

            graphics.drawString(font, Component.translatable("cosmeticarmorreworked.configuration.GradientButtonStyling"), width / 2 - 30, 30 - font.lineHeight - 10, 0xFFFFFFFF, true);
        }

        @Override
        public void onClose() {
            minecraft.setScreen(parent);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class ScrollableLayout implements Layout {
        final Layout content;
        private final ScrollableLayout.Container container;
        private int minWidth;
        private int maxHeight;

        public ScrollableLayout(Minecraft mc, Layout layout, int i) {
            content = layout;
            container = new ScrollableLayout.Container(mc, 0, i);
        }

        public void setMinWidth(int minWidth) {
            this.minWidth = minWidth;
            container.setWidth(Math.max(content.getWidth(), minWidth));
        }

        public void setMaxHeight(int maxHeight) {
            this.maxHeight = maxHeight;
            container.setHeight(Math.min(content.getHeight(), maxHeight));
        }

        @Override
        public void arrangeElements() {
            content.arrangeElements();
            int i = content.getWidth();
            container.setWidth(Math.max(i + 20, minWidth));
            container.setHeight(Math.min(content.getHeight(), maxHeight));
        }

        @Override
        public void visitChildren(Consumer<LayoutElement> consumer) {
            consumer.accept(container);
        }

        @Override
        public void setX(int x) {
            container.setX(x);
        }

        @Override
        public void setY(int y) {
            container.setY(y);
        }

        @Override
        public int getX() {
            return container.getX();
        }

        @Override
        public int getY() {
            return container.getY();
        }

        @Override
        public int getWidth() {
            return container.getWidth();
        }

        @Override
        public int getHeight() {
            return container.getHeight();
        }

        @OnlyIn(Dist.CLIENT)
        class Container extends AbstractWidget implements ContainerEventHandler {
            private final Minecraft minecraft;
            private final List<AbstractWidget> children = new ArrayList<>();
            private double scrollAmount;
            private boolean scrolling;
            private boolean isDragging;
            private GuiEventListener focused;

            Container(Minecraft mc, int i, int i1) {
                super(0, 0, i, i1, CommonComponents.EMPTY);
                minecraft = mc;
                content.visitWidgets(children::add);
            }

            protected double scrollAmount() {
                return scrollAmount;
            }

            protected int contentHeight() {
                return content.getHeight();
            }

            @Override
            protected void renderWidget(GuiGraphics graphics, int x, int y, float partialTicks) {
                graphics.enableScissor(getX(), getY(), getX() + width, getY() + height);

                for (AbstractWidget abstractwidget : children) {
                    abstractwidget.render(graphics, x, y, partialTicks);
                }

                graphics.disableScissor();
                renderScrollbar(graphics);
            }

            protected int scrollerHeight() {
                return Mth.clamp((int)((float)(height * height) / contentHeight()), 32, height - 8);
            }

            protected int scrollBarX() {
                return getX() + width - 6;
            }

            public int maxScrollAmount() {
                return Math.max(0, contentHeight() - height);
            }

            protected int scrollBarY() {
                return Math.max(getY(), (int) scrollAmount * (height - scrollerHeight()) / maxScrollAmount() + getY());
            }

            protected boolean scrollbarVisible() {
                return maxScrollAmount() > 0;
            }

            protected void renderScrollbar(GuiGraphics graphics) {
                if (scrollbarVisible()) {
                    int i = scrollBarX();
                    int j = scrollerHeight();
                    int k = scrollBarY();
                    graphics.blit(new ResourceLocation(ModConstants.MODID, "textures/gui/sprites/widget/scroller_background.png"), i, getY(), 6, getHeight(), 0, 0, 6, 32, 6, 32);
                    graphics.blit(new ResourceLocation(ModConstants.MODID, "textures/gui/sprites/widget/scroller.png"), i, k, 6, j, 0, 0, 6, 32, 6, 32);
                }
            }

            @Override
            protected void updateWidgetNarration(NarrationElementOutput output) {
                if (focused instanceof AbstractWidget widget) {
                    widget.updateNarration(output);
                }
            }

            @Override
            public void setFocused(GuiEventListener listener) {
                if (focused != null) {
                    focused.setFocused(false);
                }

                if (listener != null) {
                    listener.setFocused(true);
                }
                focused = listener;

                if (listener != null && minecraft.getLastInputType().isKeyboard()) {
                    int i = listener.getRectangle().top() - getRectangle().top();
                    int j = listener.getRectangle().bottom() - getRectangle().bottom();
                    if (i < 0) {
                        setScrollAmount(scrollAmount() + i - 14.0);
                    } else if (j > 0) {
                        setScrollAmount(scrollAmount() + j + 14.0);
                    }
                }
            }

            @Override
            public void setX(int x) {
                super.setX(x);
                content.setX(x + 10);
            }

            @Override
            public void setY(int y) {
                super.setY(y);
                content.setY(y - (int) scrollAmount());
            }

            public void setScrollAmount(double scrollAmount) {
                this.scrollAmount = Mth.clamp(scrollAmount, 0.0, maxScrollAmount());
                content.setY(getRectangle().top() - (int) scrollAmount());
            }

            @Override
            public List<? extends GuiEventListener> children() {
                return children;
            }

            @Override
            public boolean mouseScrolled(double v, double v1, double v2) {
                if (visible) {
                    setScrollAmount(scrollAmount() - v2 * 10);
                    return true;
                }

                return false;
            }

            @Override
            public GuiEventListener getFocused() {
                return focused;
            }

            @Override
            public boolean mouseClicked(double v, double v1, int i) {
                scrolling = scrollbarVisible()
                        && isValidClickButton(i)
                        && v >= scrollBarX()
                        && v <= scrollBarX() + 6
                        && v1 >= getY()
                        && v1 < getY() + getHeight();

                return scrolling || isMouseOver(v, v1) && ContainerEventHandler.super.mouseClicked(v, v1, i);
            }

            @Override
            public boolean mouseReleased(double v, double v1, int i) {
                scrolling = false;
                return ContainerEventHandler.super.mouseReleased(v, v1, i);
            }

            @Override
            public boolean mouseDragged(double v, double v1, int i1, double v2, double v3) {
                if (scrolling) {
                    if (v1 < getY()) {
                        setScrollAmount(0.0);
                    } else if (v1 > getY() + getHeight()) {
                        setScrollAmount(maxScrollAmount());
                    } else {
                        double d0 = Math.max(1, maxScrollAmount());
                        int i = scrollerHeight();
                        double d1 = Math.max(1.0, d0 / (height - i));
                        setScrollAmount(scrollAmount() + v3 * d1);
                    }

                    return true;
                }
                return ContainerEventHandler.super.mouseDragged(v, v1, i1, v2, v3);
            }

            @Override
            public void setFocused(boolean focused) {
                ContainerEventHandler.super.setFocused(focused);
            }

            @Override
            public ComponentPath nextFocusPath(FocusNavigationEvent navigationEvent) {
                return ContainerEventHandler.super.nextFocusPath(navigationEvent);
            }

            @Override
            public boolean isDragging() {
                return isDragging;
            }

            @Override
            public void setDragging(boolean dragging) {
                isDragging = dragging;
            }
        }
    }
}