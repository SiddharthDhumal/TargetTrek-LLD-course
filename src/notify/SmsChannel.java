public class SmsChannel implements Channel {
    private final String phone;

    public SmsChannel(String phone){
        this.phone = phone;
    }

    @Override
    public void send(String message){
        System.out.println("SMS to " + phone + ": " + message);
    }

}