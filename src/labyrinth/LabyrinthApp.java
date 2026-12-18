package labyrinth;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import labyrinth.service.GameBootstrapper;
import labyrinth.service.Services;
import labyrinth.service.dialog.DefaultDialogService;
import labyrinth.service.dialog.DialogService;
import labyrinth.service.persistence.PersistenceService;
import labyrinth.service.persistence.SqlPersistenceService;
import labyrinth.service.serialization.JsonSerializationService;
import labyrinth.service.serialization.SerializationService;
import labyrinth.model.Game;
import labyrinth.view.DialogHandler;
import labyrinth.view.GameView;
import labyrinth.view.ProfilesManagerWindow;
import labyrinth.viewmodel.BaseGameViewModel;

public class LabyrinthApp extends Application {
    @Override
    public void start(Stage stage) {
        SerializationService serializationService = new JsonSerializationService();
        DialogService dialogService = new DefaultDialogService();
        PersistenceService persistenceService = new SqlPersistenceService(serializationService);
        Services services = new Services(serializationService, dialogService, persistenceService);

        Game game = new GameBootstrapper(services).bootstrap();

        BaseGameViewModel gameViewModel = new BaseGameViewModel(game, services);

        ProfilesManagerWindow profilesManagerWindow = new ProfilesManagerWindow(
                gameViewModel.getUserProfilesViewModel()
        );

        new DialogHandler(services.getDialogService(), stage, profilesManagerWindow);

        GameView gameView = new GameView(gameViewModel);
        stage.titleProperty().bind(gameViewModel.titleProperty());
        Scene scene = new Scene(gameView, 1200, 800);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}