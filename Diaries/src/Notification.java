public abstract class Notification {

    public String message;

    public Notification(String message){
        this.message = message;
    }

    public abstract void sendMessage();

}


