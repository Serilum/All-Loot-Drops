package com.serilum.alllootdrops.config;

import com.serilum.collective.config.DuskConfig;
import com.serilum.alllootdrops.util.Reference;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class ConfigHandler extends DuskConfig {
	public static HashMap<String, List<String>> configMetaData = new HashMap<String, List<String>>();

	@Entry public static boolean keepOriginalLootQuantityIfHigher = true;
	@Entry(min = 1, max = 128) public static int lootQuantity = 1;
	@Entry public static boolean lootingEnchantAffectsQuantity = true;
	@Entry(min = 0, max = 1.0) public static double lootingEnchantExtraQuantityChance = 0.5;
	@Entry(registry = "entity_type", filter = "mobs") public static String entityTypesToIgnore = "";
	@Entry(registry = "item") public static String itemsToIgnore = "";

	public static void initConfig() {
		configMetaData.put("keepOriginalLootQuantityIfHigher", Arrays.asList(
			"If for example Iron Golems drop more iron than the default lootQuantity setting, keep that original amount instead of nerfing it."
		));
		configMetaData.put("lootQuantity", Arrays.asList(
			"Determines the amount of loot dropped by each mob."
		));
		configMetaData.put("lootingEnchantAffectsQuantity", Arrays.asList(
			"If enabled, the looting enchant has a chance to increase the quantity of loot dropped. Per level a roll is done with the chance from 'lootingEnchantExtraQuantityChance'. If the roll succeeds, 1 is added to the loot amount. Items that don't stack are not affected."
		));
		configMetaData.put("lootingEnchantExtraQuantityChance", Arrays.asList(
			"The chance a roll succeeds in adding 1 to the total loot amount."
		));
		configMetaData.put("entityTypesToIgnore", Arrays.asList(
			"Mobs that keep their normal drops, comma separated. For example 'artifacts:mimic'. A '*' works as a wildcard, like 'artifacts:*'."
		));
		configMetaData.put("itemsToIgnore", Arrays.asList(
			"Items the mod never adds to a mob's drops, comma separated. When a mob drops one normally, that drop is left as it is. A '*' works as a wildcard."
		));

		DuskConfig.init(Reference.NAME, Reference.MOD_ID, ConfigHandler.class);
	}
}