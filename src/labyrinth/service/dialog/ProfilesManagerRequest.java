package labyrinth.service.dialog;

public class ProfilesManagerRequest {
    private Runnable onShow;

    public void show(){
        if(onShow != null){
            onShow.run();
        }
    }

    public void setOnShow(Runnable onShow){
        this.onShow= onShow;
    }
}
