package labyrinth.service.dialog;

import labyrinth.util.observable.ObservableValue;


public interface DialogService {
    MessageRequest displayMessage(String message);
    FileRequest requestFile();
    ObservableValue<MessageRequest> messageRequestProperty();
    ObservableValue<FileRequest> fileRequestProperty();

    ProfilesManagerRequest requestShowProfilesManager();
    ObservableValue<ProfilesManagerRequest> profilesManagerRequestProperty();
}
