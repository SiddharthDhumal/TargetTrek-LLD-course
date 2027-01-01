public class WhatsAppChannel implements Channel {
    private final String phone;

    public WhatsAppChannel(String phone){
        this.phone = phone;
    }

    @Override
    public void send(String message){
        System.out.println("WhatsApp to " + phone + ": " + message);
    }
}