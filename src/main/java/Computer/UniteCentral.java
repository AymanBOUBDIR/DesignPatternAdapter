package Computer;

public class UniteCentral {

    private  VGA vga;
    public  void print (String message){

            System.out.println("********************");
            System.out.println(message);
            System.out.println("********************");
        }
  public void setVga(VGA vga) {
        this.vga = vga;
  }
    }


