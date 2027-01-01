import java.util.List;

public class NotificationService {
    private final List<Channel>channels;

    public NotificationService(List<Channel> channels){
        this.channels = channels;
    }

    public void notifyUser(String message){
        for(Channel channel:channels){
            channel.send(message);
        }
    }
}