package Computer;

public class SuperVideoProjecteur implements VGA,Hdmi {

    @Override
    public void view(byte[] data) {
        String message = new String(data);
        System.out.println(".......... Super VP HDMI ..........");
        System.out.println(message);
        System.out.println("..........Super VP HDMI ..........");
    }

    @Override
    public void print(String message) {
        System.out.println(".......... Super VP Vga ..........");
        System.out.println(message);
        System.out.println(".......... Super VP VGA ..........");
    }
}
