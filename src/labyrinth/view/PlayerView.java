package labyrinth.view;

import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import labyrinth.viewmodel.PlayerViewModel;

public class PlayerView extends HBox {
    public PlayerView(PlayerViewModel playerViewModel) {
        setSpacing(10);
        setPadding(new Insets(5));
        setAlignment(Pos.CENTER_LEFT);
        
        ImageView avatar = new ImageView();
        avatar.setFitWidth(40);
        avatar.setFitHeight(40);
        avatar.setImage(ImageManager.getInstance().getImage("img/tiles/player" + (playerViewModel.getIndex() + 1) + ".png"));
        
        Label nameLabel = new Label();
        nameLabel.textProperty().bind(playerViewModel.nameProperty());
        
        Button addPlayerBtn = new Button("+ Joueur");
        Button addBotBtn = new Button("+ Bot");
        Button removeBtn = new Button("-");
        
        addPlayerBtn.setOnAction(e -> playerViewModel.addPlayer());
        addBotBtn.setOnAction(e -> playerViewModel.addBot());
        removeBtn.setOnAction(e -> playerViewModel.removePlayer());
        
        avatar.visibleProperty().bind(playerViewModel.activeProperty());
        nameLabel.visibleProperty().bind(playerViewModel.activeProperty());
        
        HBox setupControls = new HBox(2, addPlayerBtn, addBotBtn);
        setupControls.visibleProperty().bind(playerViewModel.activeProperty().map(a -> !a));
        setupControls.managedProperty().bind(playerViewModel.activeProperty().map(a -> !a));
        
        removeBtn.visibleProperty().bind(playerViewModel.activeProperty());
        removeBtn.managedProperty().bind(playerViewModel.activeProperty());

        addPlayerBtn.disableProperty().bind(playerViewModel.lockedProperty());
        addBotBtn.disableProperty().bind(playerViewModel.lockedProperty());
        removeBtn.disableProperty().bind(playerViewModel.lockedProperty());

        getChildren().addAll(avatar, nameLabel, setupControls, removeBtn);
        setStyle("-fx-border-color: lightgrey; -fx-border-width: 0 0 1 0;");
    }
}
