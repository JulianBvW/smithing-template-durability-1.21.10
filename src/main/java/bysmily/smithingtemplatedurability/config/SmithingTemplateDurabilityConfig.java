package bysmily.smithingtemplatedurability.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import net.fabricmc.loader.api.FabricLoader;

import static bysmily.smithingtemplatedurability.SmithingTemplateDurability.LOGGER;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class SmithingTemplateDurabilityConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final String FILE_NAME = "smithing-template-durability-config";
    private static final File CONFIG_FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), FILE_NAME);

    public int baseDurability = 64;
    public int repairAmount = 8;
    public Map<String, Integer> materialDamageAmounts = new HashMap<>();

    public SmithingTemplateDurabilityConfig() {
        materialDamageAmounts.put("leather", 8);
        materialDamageAmounts.put("copper", 16);
        materialDamageAmounts.put("iron", 32);
        materialDamageAmounts.put("gold", 16);
        materialDamageAmounts.put("diamond", 56);
        materialDamageAmounts.put("netherite", 64);
        materialDamageAmounts.put("default", 56);
    }

    // Read config
    public static SmithingTemplateDurabilityConfig load() {
        if (!CONFIG_FILE.exists()) {
            SmithingTemplateDurabilityConfig config = new SmithingTemplateDurabilityConfig();
            config.save();
            return config;
        }

        try (FileReader reader = new FileReader(CONFIG_FILE)) {
            return GSON.fromJson(reader, SmithingTemplateDurabilityConfig.class);
        } catch (IOException | JsonSyntaxException | JsonIOException e) {
            LOGGER.error("Failed to load config!", e);
            return new SmithingTemplateDurabilityConfig();
        }
    }

    // Write config
    public void save() {
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            GSON.toJson(this, writer);
        } catch (IOException e) {
            LOGGER.error("Failed to save config!", e);
        }
    }
}
