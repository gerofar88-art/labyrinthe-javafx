package labyrinth.view;

import javafx.collections.ListChangeListener;
import javafx.geometry.Pos;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import labyrinth.viewmodel.TileViewModel;

public class TileView extends StackPane {
    protected final ImageView imageView = new ImageView();
    private final GridPane playersGrid = new GridPane();
    private final ImageView treasureView = new ImageView();

    public TileView(TileViewModel tileViewModel) {
        getChildren().addAll(imageView, treasureView, playersGrid);
        imageView.setPreserveRatio(true);
        treasureView.setFitWidth(30);
        treasureView.setFitHeight(30);
        StackPane.setAlignment(treasureView, Pos.CENTER);
        playersGrid.setAlignment(Pos.CENTER);
        playersGrid.setHgap(2);
        playersGrid.setVgap(2);

        tileViewModel.kindProperty().addListener((obs, o, n) -> updateImage(tileViewModel));
        tileViewModel.directionProperty().addListener((obs, o, n) -> updateImage(tileViewModel));
        updateImage(tileViewModel);

        tileViewModel.treasureProperty().addListener((obs, o, id) -> updateTreasure(id));
        updateTreasure(tileViewModel.getTreasure().isPresent() ? tileViewModel.getTreasure().getAsInt() : null);

        tileViewModel.playersProperty().addListener((ListChangeListener<Integer>) c -> updatePlayers(tileViewModel));
        updatePlayers(tileViewModel);

        imageView.fitWidthProperty().bind(widthProperty());
        imageView.fitHeightProperty().bind(heightProperty());
        setMinWidth(0); setMinHeight(0);
        setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
    }

    private void updateImage(TileViewModel tileViewModel) {
        imageView.setImage(ImageManager.getInstance().getTileImage(tileViewModel.getKind(), tileViewModel.getDirection()));
    }

    private void updateTreasure(Integer id) {
        if (id != null) { /* ... */ } else { treasureView.setImage(null); }
    }

    // Affichage des joueurs sur la tuile
    private void updatePlayers(TileViewModel tileViewModel) {
        playersGrid.getChildren().clear();
        int i = 0;
        for (Integer id : tileViewModel.playersProperty()) {
            ImageView pIcon = new ImageView(ImageManager.getInstance().getImage("img/tiles/player" + (id + 1) + ".png"));
            pIcon.setFitWidth(20); pIcon.setFitHeight(20);
            playersGrid.add(pIcon, i % 2, i / 2);
            i++;
        }
    }
}
