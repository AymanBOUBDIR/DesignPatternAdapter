package Computer.Adapter;

import Computer.Hdmi;
import Computer.TV;
import Computer.VGA;

public class HdmiVgaAdapterh extends TV implements VGA{

    @Override
    public void print(String message) {
            System.out.println("******* Adapter *******");
            byte[] data = message.getBytes();
            super.view(data);
            System.out.println("******* / Adapter *******");
        }

    }
