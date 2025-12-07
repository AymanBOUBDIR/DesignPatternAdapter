package Computer;

public class VideoProjecteur implements VGA{
    @Override
    public void print(String message) {
            System.out.println("*********Video Projector***********");
            System.out.println(message);
            System.out.println("********************");
        }
    }
