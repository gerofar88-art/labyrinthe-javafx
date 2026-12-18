package labyrinth.view;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;
import labyrinth.viewmodel.CellViewModel;

public class CellView extends TileView {
  public CellView(CellViewModel cellViewModel) {
    super(java.util.Objects.requireNonNull(
        cellViewModel,
        "CellViewModel must not be null when creating a CellView"
    ).getTileViewModel());

    // Action lors du clic
    setOnMouseClicked(e -> {
      if (cellViewModel.activeProperty().getValue()) {
        cellViewModel.movePlayer();
      }
    });

    // Surbrillance au survol si la case est accessible
    DropShadow highlight = new DropShadow(20, Color.GOLD);
    hoverProperty().addListener((obs, oldVal, newVal) -> {
      if (newVal && cellViewModel.activeProperty().getValue()) {
        setEffect(highlight);
      } else {
        setEffect(null);
      }
    });
  }
}
