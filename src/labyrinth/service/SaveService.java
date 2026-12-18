package labyrinth.service;

import labyrinth.model.Game;
import labyrinth.model.GameState;
import labyrinth.service.persistence.PersistenceService;
import labyrinth.service.serialization.GameDTO;

public class SaveService {
    private final PersistenceService persistenceService;

    public SaveService(PersistenceService persistenceService){
        this.persistenceService = persistenceService;
    }

    public void attach(Game game){
        game.stateProperty().addListener(observable -> {
            if (game.getState()== GameState.TURN_END){
                persistenceService.saveGame(new GameDTO(game));
            }
        });
    }
}