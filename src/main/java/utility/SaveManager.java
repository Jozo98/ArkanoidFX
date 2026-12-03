package utility;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.File;
import java.io.IOException;

public class SaveManager {

    private static final ObjectMapper objectMapper = new ObjectMapper();
    private static final File JSON = new File("src/main/resources/gameData.json");

    public static int loadHighscore() throws IOException {
        JsonNode node = objectMapper.readTree(JSON);
        return node.get("highscore").asInt();
    }

    public static void saveHighscore(int highscore) throws IOException {
        ObjectNode node = (ObjectNode) objectMapper.readTree(JSON);
        node.put("highscore", highscore);
        objectMapper.writeValue(JSON, node);
    }

    public static void saveLevel(int aktuellesLevel) throws IOException {
        ObjectNode node = (ObjectNode) objectMapper.readTree(JSON);
        node.put("aktuellesLevel", aktuellesLevel);
        objectMapper.writeValue(JSON, node);
    }

    public static int loadLevel() throws IOException {
        JsonNode node = objectMapper.readTree(JSON);
        return node.get("aktuellesLevel").asInt();
    }

    public static void resetGame() throws IOException {
        ObjectNode node = (ObjectNode) objectMapper.readTree(JSON);
        node.put("aktuellesLevel", 0);
        objectMapper.writeValue(JSON, node);
    }
}
