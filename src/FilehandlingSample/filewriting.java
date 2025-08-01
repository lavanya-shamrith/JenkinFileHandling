package FilehandlingSample;

import java.io.FileWriter;
import java.io.IOException;

public class filewriting {
    public static void main(String[] args) throws IOException {
        FileWriter jj= new FileWriter("D:\\myjavafolder\\demo.txt");
        jj.write("hai i am lavanya");
        jj.close();

    }
}
