package labyrinth.service.serialization;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import labyrinth.model.Content;
import labyrinth.util.collection.Grid;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

public class JsonSerializationService implements SerializationService{
    private final Gson gson;
    public JsonSerializationService(){
        Type gridType= new TypeToken<Grid<TileDTO>>() {}.getType();
        this.gson = new GsonBuilder().registerTypeAdapter(gridType,new GridAdapter()).registerTypeAdapter(Content.class,
                new ContentAdapter()).create();
    }

    @Override
    public String serialize(GameDTO game) {
        return gson.toJson(game);
    }

    @Override
    public GameDTO deserialize(String data) {
        return gson.fromJson(data, GameDTO.class);
    }
}
