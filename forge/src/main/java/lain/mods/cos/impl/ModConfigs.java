package lain.mods.cos.impl;

import lain.mods.cos.impl.client.ButtonStyles;
import lain.mods.cos.impl.client.ToggleStyles;
import lain.mods.cos.init.ModConstants;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Config(modid = ModConstants.MODID)
@Mod.EventBusSubscriber(modid = ModConstants.MODID)
public class ModConfigs {
    @Config.Comment("Whether or not to hide the button for opening Cosmetic Armor Inventory")
    @Config.LangKey("cos.config.CosArmorGuiButton_Hidden")
    public static boolean CosArmorGuiButton_Hidden = false;

    @Config.Comment("The horizontal pixel distance from the origin point of player inventory gui")
    @Config.LangKey("cos.config.CosArmorGuiButton_Left")
    public static int CosArmorGuiButton_Left = 66;

    @Config.Comment("The vertical pixel distance from the origin point of player inventory gui")
    @Config.LangKey("cos.config.CosArmorGuiButton_Top")
    public static int CosArmorGuiButton_Top = 69;

    @Config.Comment("Whether or not to hide the button for toggling the mod temporarily on client side")
    @Config.LangKey("cos.config.CosArmorToggleButton_Hidden")
    public static boolean CosArmorToggleButton_Hidden = false;

    @Config.Comment("The horizontal pixel distance from the origin point of player inventory gui")
    @Config.LangKey("cos.config.CosArmorToggleButton_Left")
    public static int CosArmorToggleButton_Left = 59;

    @Config.Comment("The vertical pixel distance from the origin point of player inventory gui")
    @Config.LangKey("cos.config.CosArmorToggleButton_Top")
    public static int CosArmorToggleButton_Top = 72;

    @Config.Comment("Whether or not to hide the button for opening Cosmetic Armor Inventory in Creative Inventory")
    @Config.LangKey("cos.config.CosArmorCreativeGuiButton_Hidden")
    public static boolean CosArmorCreativeGuiButton_Hidden = false;

    @Config.Comment("The horizontal pixel distance from the origin point of creative inventory gui")
    @Config.LangKey("cos.config.CosArmorCreativeGuiButton_Left")
    public static int CosArmorCreativeGuiButton_Left = 96;

    @Config.Comment("The vertical pixel distance from the origin point of creative inventory gui")
    @Config.LangKey("cos.config.CosArmorCreativeGuiButton_Top")
    public static int CosArmorCreativeGuiButton_Top = 40;

    @Config.Comment("Style of the Toggle Buttons")
    @Config.LangKey("cos.config.CosArmorToggleStyle")
    public static ToggleStyles CosArmorToggleStyle = ToggleStyles.DEFAULT;

    @Config.Comment("Style of the Toggle Button when it's not active, only applied if CUSTOM_COLOR is used")
    @Config.LangKey("cos.config.CosArmorToggleStyle_Inactive")
    @Config.RangeInt(min = 0, max = 0xFFFFFF)
    public static int CosArmorToggleStyle_Inactive = 0x2C2C2C;

    @Config.Comment("Style of the Toggle Button when it's active, only applied if CUSTOM_COLOR is used")
    @Config.LangKey("cos.config.CosArmorToggleStyle_Active")
    @Config.RangeInt(min = 0, max = 0xFFFFFF)
    public static int CosArmorToggleStyle_Active = 0xF0F0F0;

    @Config.Comment("Style of the Cosmetic Armor Button")
    @Config.LangKey("cos.config.CosArmorButtonStyle")
    public static ButtonStyles CosArmorButtonStyle = ButtonStyles.DEFAULT;

    @Config.Comment("Style of the Cosmetic Armor Button when it's not active, only applied if CUSTOM_COLOR is used")
    @Config.LangKey("cos.config.CosArmorButtonStyle_Inactive")
    @Config.RangeInt(min = 0, max = 0xFFFFFF)
    public static int CosArmorButtonStyle_Inactive = 0x2C2C2C;

    @Config.Comment("Style of the Cosmetic Armor Button when it's active, only applied if CUSTOM_COLOR is used")
    @Config.LangKey("cos.config.CosArmorButtonStyle_Active")
    @Config.RangeInt(min = 0, max = 0xFFFFFF)
    public static int CosArmorButtonStyle_Active = 0xF0F0F0;

    @Config.Comment("The starting color for the gradient on the Cosmetic Armor Button, while it is active")
    @Config.LangKey("cos.config.CosArmorButtonActiveGradientStart")
    @Config.RangeInt(min = 0, max = 0xFFFFFF)
    public static int CosArmorButtonActiveGradientStart = 0xE9E9E9;

    @Config.Comment("The ending color for the gradient on the Cosmetic Armor Button, while it is active")
    @Config.LangKey("cos.config.CosArmorButtonActiveGradientEnd")
    @Config.RangeInt(min = 0, max = 0xFFFFFF)
    public static int CosArmorButtonActiveGradientEnd = 0x9A9A9A;

    @Config.Comment("The starting color for the gradient on the Cosmetic Armor Button, while it is inactive")
    @Config.LangKey("cos.config.CosArmorButtonInactiveGradientStart")
    @Config.RangeInt(min = 0, max = 0xFFFFFF)
    public static int CosArmorButtonInactiveGradientStart = 0x707070;

    @Config.Comment("The ending color for the gradient on the Cosmetic Armor Button, while it is inactive")
    @Config.LangKey("cos.config.CosArmorButtonInactiveGradientEnd")
    @Config.RangeInt(min = 0, max = 0xFFFFFF)
    public static int CosArmorButtonInactiveGradientEnd = 0x454545;

    @Config.Comment("The starting color for the gradient on the Cosmetic Armor Toggle Button, while it is active")
    @Config.LangKey("cos.config.CosArmorToggleActiveGradientStart")
    @Config.RangeInt(min = 0, max = 0xFFFFFF)
    public static int CosArmorToggleActiveGradientStart = 0xE9E9E9;

    @Config.Comment("The ending color for the gradient on the Cosmetic Armor Toggle Button, while it is active")
    @Config.LangKey("cos.config.CosArmorToggleActiveGradientEnd")
    @Config.RangeInt(min = 0, max = 0xFFFFFF)
    public static int CosArmorToggleActiveGradientEnd = 0x9A9A9A;

    @Config.Comment("The starting color for the gradient on the Cosmetic Armor Toggle Button, while it is inactive")
    @Config.LangKey("cos.config.CosArmorToggleInactiveGradientStart")
    @Config.RangeInt(min = 0, max = 0xFFFFFF)
    public static int CosArmorToggleInactiveGradientStart = 0x707070;

    @Config.Comment("The ending color for the gradient on the Cosmetic Armor Toggle Button, while it is inactive")
    @Config.LangKey("cos.config.CosArmorToggleInactiveGradientEnd")
    @Config.RangeInt(min = 0, max = 0xFFFFFF)
    public static int CosArmorToggleInactiveGradientEnd = 0x454545;

    @Config.Comment("Color of the Cosmetic Armor Button Text when Hovered")
    @Config.LangKey("cos.config.CosArmorTextColor")
    @Config.RangeInt(min = 0, max = 0xFFFFFF)
    public static int CosArmorTextColor = 0xFFFFFF;

    @Config.Comment("Color of the drawn Crafting Text")
    @Config.LangKey("cos.config.CosArmorCraftingTextColor")
    @Config.RangeInt(min = 0, max = 0xFFFFFF)
    public static int CosArmorCraftingTextColor = 0x404040;

    @Config.Comment("Whether or not to show the cosmetic armor slots vertically or not")
    @Config.LangKey("cos.config.CosArmorVerticalSlots")
    public static boolean CosArmorVerticalSlots = false;

    @Config.Comment("The horizontal pixel distance of the recipe book from the origin point of the inventory gui")
    @Config.LangKey("cos.config.CosArmorRecipeBook_Left")
    public static int CosArmorRecipeBook_Left = 76;

    @Config.Comment("The vertical pixel distance of the recipe book from the origin point of the inventory gui")
    @Config.LangKey("cos.config.CosArmorRecipeBook_Top")
    public static int CosArmorRecipeBook_Top = 27;

    @Config.Comment("Whether or not to keep items in cosmetic armor slots in the event of player death")
    @Config.LangKey("cos.config.CosArmorKeepThroughDeath")
    public static boolean CosArmorKeepThroughDeath = false;

    @Config.Comment("Whether or not to disable the Recipe Book in the Cosmetic Armor Inventory")
    @Config.LangKey("cos.config.CosArmorDisableRecipeBook")
    public static boolean CosArmorDisableRecipeBook = false;

    @Config.Comment("Whether or not to disable the /coshat command")
    @Config.LangKey("cos.config.CosArmorDisableCosHatCommand")
    public static boolean CosArmorDisableCosHatCommand = false;

    @Config.Comment("Whether or not to disable the update check messages whenever a world is joined")
    @Config.LangKey("cos.config.CosArmorDisableUpdateChecks")
    public static boolean CosArmorDisableUpdateChecks = false;

    @Config.Comment("Whether or not to disable GraveStones / Corpse compatibility")
    @Config.LangKey("cos.config.CosArmorDisableGraveStoneCorpseCompat")
    public static boolean CosArmorDisableGraveStoneCorpseCompat = false;

    @SubscribeEvent
    public static void syncConf(ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals(ModConstants.MODID)) {
            ConfigManager.sync(ModConstants.MODID, Config.Type.INSTANCE);
        }
    }
}