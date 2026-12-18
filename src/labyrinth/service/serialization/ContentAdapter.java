package labyrinth.service.serialization;

import com.google.gson.*;
import labyrinth.model.Content;
import labyrinth.model.None;
import labyrinth.model.StartingPosition;
import labyrinth.model.Treasure;
import java.lang.reflect.Type;

public class ContentAdapter implements JsonSerializer<Content>, JsonDeserializer<Content> {

    @Override
    public JsonElement serialize(Content src, Type typeOfSrc, JsonSerializationContext context) {
        JsonObject obj = context.serialize(src).getAsJsonObject();
        String type = "none";
        if (src instanceof StartingPosition) type = "startingPosition";
        else if (src instanceof Treasure) type = "treasure";
        
        obj.addProperty("type", type);
        return obj;
    }

    @Override
    public Content deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        JsonObject obj = json.getAsJsonObject();
        String type = obj.get("type").getAsString();

        return switch (type) {
            case "none" -> context.deserialize(json, None.class);
            case "startingPosition" -> context.deserialize(json, StartingPosition.class);
            case "treasure" -> context.deserialize(json, Treasure.class);
            default -> throw new JsonParseException("type inconnu: " + type);
        };
    }
}