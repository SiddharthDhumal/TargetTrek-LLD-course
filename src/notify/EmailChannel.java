public class EmailChannel implements Channel {
    private final String address;

    public EmailChannel(String address){
        this.address = address;
    }

    @Override
    public void send(String message){
        System.out.println("Email to " + address + ": " + message);
    }
}