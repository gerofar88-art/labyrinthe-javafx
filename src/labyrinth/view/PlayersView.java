package labyrinth.view;

import javafx.geometry.Insets;
import javafx.scene.layout.VBox;
import labyrinth.viewmodel.GameViewModel;
import labyrinth.viewmodel.PlayerViewModel;

public class PlayersView extends VBox {
    public PlayersView(GameViewModel gameViewModel) {
        setSpacing(20);
        setPadding(new Insets(10));
        setMinWidth(200);
        
        for (PlayerViewModel pvm : gameViewModel.getPlayersViewModel()) {
            PlayerView playerView = new PlayerView(pvm);
            getChildren().add(playerView);
            
            // Mise en avant du joueur actif
            pvm.activeProperty().addListener((obs, old, active) -> updateHighlight(playerView, pvm, gameViewModel));
            gameViewModel.currentPlayerProperty().addListener((obs, old, id) -> updateHighlight(playerView, pvm, gameViewModel));
            updateHighlight(playerView, pvm, gameViewModel);
        }
        
        setStyle("-fx-background-color: #f4f4f4; -fx-border-color: lightgrey; -fx-border-width: 0 0 0 1;");
    }


    private void updateHighlight(PlayerView view, PlayerViewModel pvm, GameViewModel gvm) {
        if (pvm.isActive() && gvm.currentPlayerProperty().getValue() == pvm.getIndex()) {
            view.setStyle("-fx-background-color: rgba(255, 255, 0, 0.2); -fx-border-color: gold; -fx-border-width: 2;");
        } else {
            view.setStyle("-fx-border-color: lightgrey; -fx-border-width: 0 0 1 0;");
        }
    }
}
