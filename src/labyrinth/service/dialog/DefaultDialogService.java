package labyrinth.service.dialog;

import labyrinth.util.observable.ObservableValue;
import labyrinth.util.observable.SimpleObservableValue;

public class DefaultDialogService implements DialogService {
    private final SimpleObservableValue<MessageRequest> messageRequest = new SimpleObservableValue<>(null);
    private final SimpleObservableValue<FileRequest> fileRequest = new SimpleObservableValue<>(null);
    private final SimpleObservableValue<ProfilesManagerRequest> profilesManagerRequest = new SimpleObservableValue<>(null);

    @Override
    public MessageRequest displayMessage(String message) {
        MessageRequest request = new MessageRequest(message);
        messageRequest.setValue(request);
        return request;
    }

    @Override
    public FileRequest requestFile() {
        FileRequest request = new FileRequest();
        fileRequest.setValue(request);
        return request;
    }

    @Override
    public ProfilesManagerRequest requestShowProfilesManager() {
        ProfilesManagerRequest request = new ProfilesManagerRequest();
        profilesManagerRequest.setValue(request);
        return request;
    }

    @Override
    public ObservableValue<MessageRequest> messageRequestProperty() {
        return messageRequest.asReadOnly();
    }

    @Override
    public ObservableValue<FileRequest> fileRequestProperty() {
        return fileRequest.asReadOnly();
    }

    @Override
    public ObservableValue<ProfilesManagerRequest> profilesManagerRequestProperty() {
        return profilesManagerRequest.asReadOnly();
    }
}
