import java.util.List;

public class Main{
    public static void main(String[] args){
        NotificationService service = new NotificationService( List.of(
                new EmailChannel("asha@example.com"),
                new SmsChannel("98765 00000"),
                new WhatsAppChannel("98765 00000")));

        service.notifyUser("Order placed");
    }
}