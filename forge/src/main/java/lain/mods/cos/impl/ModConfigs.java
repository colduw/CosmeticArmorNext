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
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.jetbrains.annotations.Nullable;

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
            ModLoadingContext.get().registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class, () -> new ConfigScreenHandler.ConfigScreenFactory(((minecraft, screen) -> new ConfigMenu(screen))));
        }

        @Override
        protected void init() {
            GridLayout.RowHelper clientLayout = new GridLayout().createRowHelper(1);

            int maxWidth = (this.width / 2) - 20;

            // CosArmorGuiButton_Hidden
            Checkbox CosArmorGuiButtonHidden = createCheckbox(CosArmorGuiButton_Hidden, "cos.config.CosArmorGuiButton_Hidden", maxWidth);
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(CosArmorGuiButtonHidden);

            // CosArmorGuiButton_Left
            EditBox CosArmorGuiButtonLeft = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorGuiButton_Left"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorGuiButtonLeft.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorGuiButtonLeft);

            // CosArmorGuiButton_Top
            EditBox CosArmorGuiButtonTop = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorGuiButton_Top"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorGuiButtonTop.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorGuiButtonTop);

            // CosArmorToggleButton_Hidden
            Checkbox CosArmorToggleButtonHidden = createCheckbox(CosArmorToggleButton_Hidden, "cos.config.CosArmorToggleButton_Hidden", maxWidth);
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(CosArmorToggleButtonHidden);

            // CosArmorToggleButton_Left
            EditBox CosArmorToggleButtonLeft = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorToggleButton_Left"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorToggleButtonLeft.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorToggleButtonLeft);

            // CosArmorToggleButton_Top
            EditBox CosArmorToggleButtonTop = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorToggleButton_Top"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorToggleButtonTop.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorToggleButtonTop);

            // CosArmorCreativeGuiButton_Hidden
            Checkbox CosArmorCreativeGuiButtonHidden = createCheckbox(CosArmorCreativeGuiButton_Hidden,"cos.config.CosArmorCreativeGuiButton_Hidden", maxWidth);
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(CosArmorCreativeGuiButtonHidden);

            // CosArmorCreativeGuiButton_Left
            EditBox CosArmorCreativeGuiButtonLeft = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorCreativeGuiButton_Left"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorCreativeGuiButtonLeft.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorCreativeGuiButtonLeft);

            // CosArmorCreativeGuiButton_Top
            EditBox CosArmorCreativeGuiButtonTop = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorCreativeGuiButton_Top"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorCreativeGuiButtonTop.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorCreativeGuiButtonTop);

            // CosArmorTextColor
            EditBox CosArmorTextColorButton = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorTextColor"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorTextColorButton.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorTextColorButton);

            // CosArmorCraftingTextColor
            EditBox CosArmorCraftingTextColorButton = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorCraftingTextColor"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorCraftingTextColorButton.getMessage(), this.font).setMaxWidth(maxWidth));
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
            EditBox CosArmorRecipeBookButtonLeft = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorRecipeBook_Left"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorRecipeBookButtonLeft.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorRecipeBookButtonLeft);

            // CosArmorRecipeBook_Top
            EditBox CosArmorRecipeBookButtonTop = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorRecipeBook_Top"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorRecipeBookButtonTop.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorRecipeBookButtonTop);

            // ButtonStyling
            Button goToButtonStylingMenu = Button.builder(Component.translatable("cosmeticarmorreworked.configuration.ButtonStyling"), button -> this.minecraft.setScreen(new ButtonStylingMenu(this)))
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
            ScrollableLayout clientScroll = new ScrollableLayout(this.minecraft, clientLayout.getGrid(), 100);
            clientScroll.setMaxHeight(this.height - 50);
            clientScroll.setPosition(20, 20);
            clientScroll.arrangeElements();
            clientScroll.visitWidgets(this::addRenderableWidget);

            /// COMMON
            ScrollableLayout commonScroll = new ScrollableLayout(this.minecraft, commonLayout.getGrid(), 100);
            commonScroll.setMinWidth((this.width / 2) - 100);
            commonScroll.setMaxHeight(this.height - 50);
            commonScroll.setPosition((this.width / 2) + 20, 20);
            commonScroll.arrangeElements();
            commonScroll.visitWidgets(this::addRenderableWidget);

            Button backButton = Button.builder(Component.translatable("gui.back"), button -> onClose())
                    .pos(0, this.height - 20)
                    .build();

            this.addRenderableWidget(backButton);
        }

        private @Nonnull Checkbox createCheckbox(BooleanValue value, String translationKey, int maxWidth) {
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
            super.renderBackground(graphics);
            super.render(graphics, mouseX, mouseY, partialTicks);

            graphics.drawString(this.font, Component.translatable("cosmeticarmorreworked.configuration.Client"), 80, 30 - this.font.lineHeight - 10, 0xFFFFFFFF, true);
            graphics.drawString(this.font, Component.translatable("cosmeticarmorreworked.configuration.Common"), (this.width / 2) + 35, 30 - this.font.lineHeight - 10, 0xFFFFFFFF, true);
        }

        @Override
        public void onClose() {
            CosArmorGuiButton_Hidden.save();
            CosArmorKeepThroughDeath.save();
            this.minecraft.setScreen(this.parent);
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

            int maxWidth = this.width / 2;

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
            EditBox CosArmorToggleStyleInactiveButton = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorToggleStyle_Inactive"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorToggleStyleInactiveButton.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorToggleStyleInactiveButton);

            // CosArmorToggleStyle_Active
            EditBox CosArmorToggleStyleActiveButton = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorToggleStyle_Active"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorToggleStyleActiveButton.getMessage(), this.font).setMaxWidth(maxWidth));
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
            EditBox CosArmorButtonStyleInactiveButton = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorButtonStyle_Inactive"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorButtonStyleInactiveButton.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorButtonStyleInactiveButton);

            // CosArmorButtonStyle_Active
            EditBox CosArmorButtonStyleActiveButton = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorButtonStyle_Active"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorButtonStyleActiveButton.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorButtonStyleActiveButton);

            // GradientButtonStyling
            Button goToButtonStylingMenu = Button.builder(Component.translatable("cosmeticarmorreworked.configuration.GradientButtonStyling"), button -> this.minecraft.setScreen(new GradientButtonStylingMenu(this)))
                    .width(200)
                    .build();
            clientLayout.addChild(SpacerElement.height(15));
            clientLayout.addChild(goToButtonStylingMenu);

            /// CLIENT
            ScrollableLayout clientScroll = new ScrollableLayout(this.minecraft, clientLayout.getGrid(), 100);
            clientScroll.setMinWidth(maxWidth);
            clientScroll.setMaxHeight(this.height - 50);
            clientScroll.setPosition(this.width / 4, 20);
            clientScroll.arrangeElements();
            clientScroll.visitWidgets(this::addRenderableWidget);

            Button backButton = Button.builder(Component.translatable("gui.back"), button -> onClose())
                    .pos(0, this.height - 20)
                    .build();

            this.addRenderableWidget(backButton);
        }

        @Override
        public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
            super.renderBackground(graphics);
            super.render(graphics, mouseX, mouseY, partialTicks);

            graphics.drawString(this.font, Component.translatable("cosmeticarmorreworked.configuration.ButtonStyling"), (this.width / 2) - 30, 30 - this.font.lineHeight - 10, 0xFFFFFFFF, true);
        }

        @Override
        public void onClose() {
            this.minecraft.setScreen(this.parent);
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

            int maxWidth = this.width / 2;

            // CosArmorButtonActiveGradientStart
            EditBox CosArmorButtonActiveGradientStartButton = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorButtonActiveGradientStart"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorButtonActiveGradientStartButton.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorButtonActiveGradientStartButton);

            // CosArmorButtonActiveGradientEnd
            EditBox CosArmorButtonActiveGradientEndButton = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorButtonActiveGradientEnd"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorButtonActiveGradientEndButton.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorButtonActiveGradientEndButton);

            // CosArmorButtonInactiveGradientStart
            EditBox CosArmorButtonInactiveGradientStartButton = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorButtonInactiveGradientStart"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorButtonInactiveGradientStartButton.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorButtonInactiveGradientStartButton);

            // CosArmorButtonInactiveGradientEnd
            EditBox CosArmorButtonInactiveGradientEndButton = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorButtonInactiveGradientEnd"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorButtonInactiveGradientEndButton.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorButtonInactiveGradientEndButton);

            // CosArmorToggleActiveGradientStart
            EditBox CosArmorToggleActiveGradientStartButton = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorToggleActiveGradientStart"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorToggleActiveGradientStartButton.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorToggleActiveGradientStartButton);

            // CosArmorToggleActiveGradientEnd
            EditBox CosArmorToggleActiveGradientEndButton = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorToggleActiveGradientEnd"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorToggleActiveGradientEndButton.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorToggleActiveGradientEndButton);

            // CosArmorToggleInactiveGradientStart
            EditBox CosArmorToggleInactiveGradientStartButton = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorToggleInactiveGradientStart"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorToggleInactiveGradientStartButton.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorToggleInactiveGradientStartButton);

            // CosArmorToggleInactiveGradientEnd
            EditBox CosArmorToggleInactiveGradientEndButton = new EditBox(this.font, 0, 0, 100, 20, Component.translatable("cos.config.CosArmorToggleInactiveGradientEnd"));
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
            clientLayout.addChild(new MultiLineTextWidget(CosArmorToggleInactiveGradientEndButton.getMessage(), this.font).setMaxWidth(maxWidth));
            clientLayout.addChild(CosArmorToggleInactiveGradientEndButton);

            /// CLIENT
            ScrollableLayout clientScroll = new ScrollableLayout(this.minecraft, clientLayout.getGrid(), 100);
            clientScroll.setMinWidth(maxWidth);
            clientScroll.setMaxHeight(this.height - 50);
            clientScroll.setPosition(this.width / 4, 20);
            clientScroll.arrangeElements();
            clientScroll.visitWidgets(this::addRenderableWidget);

            Button backButton = Button.builder(Component.translatable("gui.back"), button -> onClose())
                    .pos(0, this.height - 20)
                    .build();

            this.addRenderableWidget(backButton);
        }

        @Override
        public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
            super.renderBackground(graphics);
            super.render(graphics, mouseX, mouseY, partialTicks);

            graphics.drawString(this.font, Component.translatable("cosmeticarmorreworked.configuration.GradientButtonStyling"), (this.width / 2) - 30, 30 - this.font.lineHeight - 10, 0xFFFFFFFF, true);
        }

        @Override
        public void onClose() {
            this.minecraft.setScreen(this.parent);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class ScrollableLayout implements Layout {
        final Layout content;
        private final ScrollableLayout.Container container;
        private int minWidth;
        private int maxHeight;

        public ScrollableLayout(Minecraft p_406045_, Layout p_407684_, int p_410064_) {
            this.content = p_407684_;
            this.container = new ScrollableLayout.Container(p_406045_, 0, p_410064_);
        }

        public void setMinWidth(int p_407097_) {
            this.minWidth = p_407097_;
            this.container.setWidth(Math.max(this.content.getWidth(), p_407097_));
        }

        public void setMaxHeight(int p_408817_) {
            this.maxHeight = p_408817_;
            this.container.setHeight(Math.min(this.content.getHeight(), p_408817_));
        }

        @Override
        public void arrangeElements() {
            this.content.arrangeElements();
            int i = this.content.getWidth();
            this.container.setWidth(Math.max(i + 20, this.minWidth));
            this.container.setHeight(Math.min(this.content.getHeight(), this.maxHeight));
        }

        @Override
        public void visitChildren(Consumer<LayoutElement> p_407905_) {
            p_407905_.accept(this.container);
        }

        @Override
        public void setX(int p_406141_) {
            this.container.setX(p_406141_);
        }

        @Override
        public void setY(int p_407828_) {
            this.container.setY(p_407828_);
        }

        @Override
        public int getX() {
            return this.container.getX();
        }

        @Override
        public int getY() {
            return this.container.getY();
        }

        @Override
        public int getWidth() {
            return this.container.getWidth();
        }

        @Override
        public int getHeight() {
            return this.container.getHeight();
        }

        @OnlyIn(Dist.CLIENT)
        class Container extends AbstractWidget implements ContainerEventHandler {
            private final Minecraft minecraft;
            private final List<AbstractWidget> children = new ArrayList<>();
            private double scrollAmount;
            private boolean scrolling;
            private boolean isDragging;
            private GuiEventListener focused;

            public Container(final Minecraft p_407115_, final int p_406032_, final int p_409399_) {
                super(0, 0, p_406032_, p_409399_, CommonComponents.EMPTY);
                this.minecraft = p_407115_;
                ScrollableLayout.this.content.visitWidgets(this.children::add);
            }

            protected double scrollAmount() {
                return this.scrollAmount;
            }

            protected int contentHeight() {
                return ScrollableLayout.this.content.getHeight();
            }

            @Override
            protected void renderWidget(GuiGraphics p_407943_, int p_407166_, int p_410440_, float p_407907_) {
                p_407943_.enableScissor(this.getX(), this.getY(), this.getX() + this.width, this.getY() + this.height);

                for (AbstractWidget abstractwidget : this.children) {
                    abstractwidget.render(p_407943_, p_407166_, p_410440_, p_407907_);
                }

                p_407943_.disableScissor();
                this.renderScrollbar(p_407943_);
            }

            protected int scrollerHeight() {
                return Mth.clamp((int)((float)(this.height * this.height) / this.contentHeight()), 32, this.height - 8);
            }

            protected int scrollBarX() {
                return this.getX() + this.width - 6;
            }

            public int maxScrollAmount() {
                return Math.max(0, this.contentHeight() - this.height);
            }

            protected int scrollBarY() {
                return Math.max(this.getY(), (int)this.scrollAmount * (this.height - this.scrollerHeight()) / this.maxScrollAmount() + this.getY());
            }

            protected boolean scrollbarVisible() {
                return this.maxScrollAmount() > 0;
            }

            protected void renderScrollbar(GuiGraphics p_376117_) {
                if (this.scrollbarVisible()) {
                    int i = this.scrollBarX();
                    int j = this.scrollerHeight();
                    int k = this.scrollBarY();
                    p_376117_.blit(new ResourceLocation(ModConstants.MODID, "textures/gui/sprites/widget/scroller_background.png"), i, this.getY(), 6, this.getHeight(), 0, 0, 6, 32, 6, 32);
                    p_376117_.blit(new ResourceLocation(ModConstants.MODID, "textures/gui/sprites/widget/scroller.png"), i, k, 6, j, 0, 0, 6, 32, 6, 32);
                }
            }

            @Override
            protected void updateWidgetNarration(NarrationElementOutput p_407520_) {
                if (this.focused instanceof AbstractWidget widget) {
                    widget.updateNarration(p_407520_);
                }
            }

            @Override
            public void setFocused(GuiEventListener listener) {
                if (this.focused != null) {
                    this.focused.setFocused(false);
                }

                if (listener != null) {
                    listener.setFocused(true);
                }
                this.focused = listener;

                if (listener != null && this.minecraft.getLastInputType().isKeyboard()) {
                    int i = listener.getRectangle().top() - this.getRectangle().top();
                    int j = listener.getRectangle().bottom() - this.getRectangle().bottom();
                    if (i < 0) {
                        this.setScrollAmount(this.scrollAmount() + i - 14.0);
                    } else if (j > 0) {
                        this.setScrollAmount(this.scrollAmount() + j + 14.0);
                    }
                }
            }

            @Override
            public void setX(int p_408984_) {
                super.setX(p_408984_);
                ScrollableLayout.this.content.setX(p_408984_ + 10);
            }

            @Override
            public void setY(int p_410658_) {
                super.setY(p_410658_);
                ScrollableLayout.this.content.setY(p_410658_ - (int)this.scrollAmount());
            }

            public void setScrollAmount(double p_409837_) {
                this.scrollAmount = Mth.clamp(p_409837_, 0.0, this.maxScrollAmount());
                ScrollableLayout.this.content.setY(this.getRectangle().top() - (int)this.scrollAmount());
            }

            @Override
            public List<? extends GuiEventListener> children() {
                return this.children;
            }

            @Override
            public boolean mouseScrolled(double p_94686_, double p_94687_, double p_94688_) {
                if (!this.visible) {
                    return false;
                } else {
                    this.setScrollAmount(this.scrollAmount() - p_94688_ * 10);
                    return true;
                }
            }

            @Override
            public GuiEventListener getFocused() {
                return this.focused;
            }

            @Override
            public boolean mouseClicked(double p_312130_, double p_311814_, int p_312053_) {
                this.scrolling = this.scrollbarVisible()
                        && this.isValidClickButton(p_312053_)
                        && p_312130_ >= this.scrollBarX()
                        && p_312130_ <= this.scrollBarX() + 6
                        && p_311814_ >= this.getY()
                        && p_311814_ < this.getY() + this.getHeight();

                return this.scrolling || super.isMouseOver(p_312130_, p_311814_) && ContainerEventHandler.super.mouseClicked(p_312130_, p_311814_, p_312053_);
            }

            @Override
            public boolean mouseReleased(double p_311513_, double p_312630_, int p_310317_) {
                this.scrolling = false;
                return ContainerEventHandler.super.mouseReleased(p_311513_, p_312630_, p_310317_);
            }

            @Override
            public boolean mouseDragged(double p_378500_, double p_377082_, int p_376241_, double p_375440_, double p_376263_) {
                if (this.scrolling) {
                    if (p_377082_ < this.getY()) {
                        this.setScrollAmount(0.0);
                    } else if (p_377082_ > this.getY() + this.getHeight()) {
                        this.setScrollAmount(this.maxScrollAmount());
                    } else {
                        double d0 = Math.max(1, this.maxScrollAmount());
                        int i = this.scrollerHeight();
                        double d1 = Math.max(1.0, d0 / (this.height - i));
                        this.setScrollAmount(this.scrollAmount() + p_376263_ * d1);
                    }

                    return true;
                } else {
                    return ContainerEventHandler.super.mouseDragged(p_378500_, p_377082_, p_376241_, p_375440_, p_376263_);
                }
            }

            @Override
            public boolean isFocused() {
                return ContainerEventHandler.super.isFocused();
            }

            @Override
            public void setFocused(boolean p_93693_) {
                ContainerEventHandler.super.setFocused(p_93693_);
            }

            @Override
            public ComponentPath nextFocusPath(FocusNavigationEvent p_265640_) {
                return ContainerEventHandler.super.nextFocusPath(p_265640_);
            }

            @Override
            public boolean isDragging() {
                return this.isDragging;
            }

            @Override
            public void setDragging(boolean p_94720_) {
                this.isDragging = p_94720_;
            }
        }
    }
}