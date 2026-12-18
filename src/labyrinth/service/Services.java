package labyrinth.service;

import labyrinth.service.dialog.DialogService;
import labyrinth.service.persistence.PersistenceService;
import labyrinth.service.serialization.SerializationService;

public class Services {
    private final SerializationService serializationService;
    private final DialogService dialogService;
    private final PersistenceService persistenceService;


    public Services(SerializationService serializationService, DialogService dialogService, PersistenceService persistenceService) {
        this.serializationService = serializationService;
        this.dialogService = dialogService;
        this.persistenceService = persistenceService;
    }

    public SerializationService getSerializationService() {
        return serializationService;
    }

    public DialogService getDialogService() {
        return dialogService;
    }

    public PersistenceService getPersistenceService() {
        return persistenceService;
    }
}
