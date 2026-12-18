package labyrinth.service.dialog;

import java.io.File;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

public class FileRequest {
    private final CompletableFuture<File> fileFuture = new CompletableFuture<>();


    public void setFile(File file) {
        fileFuture.complete(file);
    }

    public CompletionStage<File> getFile() {
        return fileFuture;
    }
}
