import Computer.*;
import Computer.Adapter.HdmiVgaAdapter;
import Computer.Adapter.HdmiVgaAdapterh;

public class test {
    public static void main(String[] args) {
        UniteCentral uniteCentral = new UniteCentral();
        uniteCentral.setVga(new Ecran());
        uniteCentral.print("Hello World");
        uniteCentral.setVga(new VideoProjecteur());
        uniteCentral.print("Bonjour");

        HdmiVgaAdapter hdmiVgaAdapter = new HdmiVgaAdapter();
        hdmiVgaAdapter.setHdmi(new TV());
        uniteCentral.setVga(hdmiVgaAdapter);
        hdmiVgaAdapter.print("Bonsoir Master II -  Design pattern");

        HdmiVgaAdapterh hdmiVgaAdapterh = new HdmiVgaAdapterh();
        hdmiVgaAdapter.setHdmi(new TV());
        uniteCentral.setVga(hdmiVgaAdapterh);
        hdmiVgaAdapter.print("test decorateur base sur  heritage");

        uniteCentral.setVga(new SuperVideoProjecteur());
        uniteCentral.print("OK");

        HdmiVgaAdapter hdmiVgaAdapter2 = new HdmiVgaAdapter();
        hdmiVgaAdapter2.setHdmi(new SuperVideoProjecteur());
        uniteCentral.setVga(hdmiVgaAdapter2);
        hdmiVgaAdapter2.print("test");
    }
}
