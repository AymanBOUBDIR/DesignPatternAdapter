package Computer.Adapter;

import Computer.Hdmi;
import Computer.VGA;

public class HdmiVgaAdapter implements VGA {
    private Hdmi hdmi;
    @Override
    public void print(String message) {
            System.out.println("******* Adapter *******");
            byte[] data = message.getBytes();
            hdmi.view(data);
            System.out.println("******* / Adapter *******");
        }

        public void setHdmi(Hdmi hdmi) {
            this.hdmi = hdmi;
        }
    }
