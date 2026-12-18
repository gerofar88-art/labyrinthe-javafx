package labyrinth.view;

import javafx.scene.layout.StackPane;
import labyrinth.viewmodel.SlotViewModel;
import labyrinth.viewmodel.TileViewModel;

public class SlotView extends StackPane {
    public SlotView(SlotViewModel slotViewModel, TileViewModel extraTileViewModel) {
        TileView tileView = new TileView(extraTileViewModel);
        getChildren().add(tileView);

    // Affichage au survol
    tileView.visibleProperty().bind(slotViewModel.activeProperty());

        setOnMouseEntered(event -> slotViewModel.magnetize());
        setOnMouseExited(event -> slotViewModel.demagnetize());

        setOnMouseClicked(event -> {
            slotViewModel.moveMaze();
        });

    // Couleur si le mouvement est interdit
    slotViewModel.forbiddenProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                setStyle("-fx-background-color: rgba(198,0,0,0.3);");
            } else {
                setStyle("");
            }
        });
        
        // Transparence souris pour ne pas bloquer les événements du dessous si besoin
        // Mais ici on veut capturer le survol.
    }
}
