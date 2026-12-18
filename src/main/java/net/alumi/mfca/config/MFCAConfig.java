package net.alumi.mfca.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.alumi.mfca.MFCA;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public class MFCAConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance()
            .getConfigDir()
            .resolve(MFCA.MOD_ID + ".json");

    private static MFCAConfig instance = new MFCAConfig();

    public boolean useFemaleVoiceForFemboy = true;

    public static MFCAConfig get() {
        return instance;
    }

    public static void load() {
        MFCAConfig config = new MFCAConfig();

        if (Files.exists(CONFIG_PATH)) {
            try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
                MFCAConfig loaded = GSON.fromJson(reader, MFCAConfig.class);
                if (loaded != null) {
                    config = loaded;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        instance = config;
        config.save();
    }

    public void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
                GSON.toJson(this, writer);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
