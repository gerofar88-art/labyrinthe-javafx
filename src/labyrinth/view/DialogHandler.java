package labyrinth.view;

import javafx.scene.control.Alert;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import labyrinth.service.dialog.DialogService;
import labyrinth.service.dialog.FileRequest;
import labyrinth.service.dialog.MessageRequest;
import java.io.File;

public class DialogHandler {
    private final Stage stage;
    private final ProfilesManagerWindow profilesManagerWindow;

    public DialogHandler(DialogService service, Stage stage, ProfilesManagerWindow profilesManagerWindow) {
        this.stage = stage;
        this.profilesManagerWindow = profilesManagerWindow; // ← ajouter cette ligne

        service.messageRequestProperty().addListener((obs, old, req) -> {
            if (req != null) handleMessage(req);
        });

        service.fileRequestProperty().addListener((obs, old, req) -> {
            if (req != null) handleFileRequest(req);
        });

        service.profilesManagerRequestProperty().addListener((obs, old, req) -> {
            if (req != null) profilesManagerWindow.show();
        });
    }

    private void handleMessage(MessageRequest req) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.initOwner(stage);
        alert.setHeaderText(null);
        alert.setContentText(req.getMessage());
        alert.showAndWait();
        req.done();
    }

    private void handleFileRequest(FileRequest req) {
        FileChooser chooser = new FileChooser();
        chooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("Fichiers JSON", "*.json")
        );
        File file = chooser.showOpenDialog(stage);
        req.setFile(file);
    }
}
