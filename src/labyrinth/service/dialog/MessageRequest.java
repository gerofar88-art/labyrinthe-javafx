package labyrinth.service.dialog;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

public class MessageRequest {
    private final String message;
    private final CompletableFuture<Void> future = new CompletableFuture<>();
    public MessageRequest(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void done() {
        future.complete(null);
    }

    public CompletionStage<Void> onDone() {
        return future;
    }
}
