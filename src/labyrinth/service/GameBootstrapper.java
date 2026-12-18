package labyrinth.service;

import labyrinth.model.Game;


public class GameBootstrapper {

    private final Services services;

    public GameBootstrapper(Services services){
        this.services= services;
    }

    public Game bootstrap() {
        //crere un jeu
        Game game = new Game();

        // inisialiser BDD
        GameInitializer initializer = new GameInitializer(services.getPersistenceService());
        initializer.init(game);

        // Attache la sauvgarde
        SaveService saveService = new SaveService(services.getPersistenceService());
        saveService.attach(game);

        return game;
    }
}
