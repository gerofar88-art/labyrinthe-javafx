package labyrinth.service;

import labyrinth.model.Game;
import labyrinth.service.persistence.PersistenceService;

//charger
public class GameInitializer {
    private final PersistenceService persistenceService;
    //constructeur
    public GameInitializer(PersistenceService persistenceService) {
        this.persistenceService = persistenceService;
    }

    public void init(Game game) {
        // Don't auto-load previous game - let user start fresh
        // GameDTO dto= persistenceService.loadLatestGame();
        // if (dto != null) {
        //     game.updateFrom(dto);
        // }
    }
}