package net.alumi.mfca;

import net.alumi.mfca.config.MFCAConfig;
import fabric.net.conczin.mca.MCA;
import fabric.net.conczin.mca.entity.ai.Traits;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.ResourceLocation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MFCA implements ModInitializer {
	public static final String MOD_ID = "mfca";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Hello Fabric world!");
		MFCAConfig.load();
	}

	public static ResourceLocation id(String path) {
		return new ResourceLocation(MOD_ID, path);
	}

	public static final Traits.Trait FEMBOY = Traits.register(
			MCA.locate("femboy"), 2f, 2f, true
	);
}
