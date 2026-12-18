package labyrinth.service.serialization;

import com.google.gson.*;
import labyrinth.util.collection.ArrayGrid;
import labyrinth.util.collection.Grid;

import java.lang.reflect.Type;

public class GridAdapter implements JsonSerializer<Grid<TileDTO>>, JsonDeserializer<Grid<TileDTO>>{

    @Override
    public JsonElement serialize(Grid<TileDTO> src, Type typeOfSrc, JsonSerializationContext context) {
        JsonArray res = new JsonArray();
        for (int r = 0; r < src.getHeight(); r++) {
            JsonArray row = new JsonArray();
            for (int c = 0; c < src.getWidth(); c++) {
                row.add(context.serialize(src.get(c, r)));
            }
            res.add(row);
        }
        return res;
    }

    @Override
    public Grid<TileDTO> deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        JsonArray arr = json.getAsJsonArray();
        int h = arr.size();
        int w = h > 0 ? arr.get(0).getAsJsonArray().size() : 0;

        ArrayGrid<TileDTO> res = new ArrayGrid<>(w, h);
        for (int r = 0; r < h; r++) {
            JsonArray row = arr.get(r).getAsJsonArray();
            for (int c = 0; c < w; c++) {
                res.set(c, r, context.deserialize(row.get(c), TileDTO.class));
            }
        }
        return res;
    }
}
