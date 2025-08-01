package FilehandlingSample;

import java.io.File;
import java.io.IOException;


public class FolderCreted {
    public static void main(String[] args) throws IOException {
        File op=new File("D:\\myjavafolder\\lavanya");
        File op1=new File("D:\\myjavafolder\\demo.txt");

        //not mandatory to give
        boolean file=op.exists();  //for our reference
        System.out.println(file);  // referece
//        op.mkdir();
//        op.mkdirs();
        op.createNewFile();// throws exception import
        op1.createNewFile();

    }
}
