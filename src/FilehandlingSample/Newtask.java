package FilehandlingSample;
//whole of folder ,file,
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Newtask {
    public static void main(String[] args)throws IOException {
        File mm=new File("C:\\Users\\Admin\\Desktop\\range");
        mm.mkdirs();

        //Creating new file
        File mn1=new File("C:\\Users\\Admin\\Desktop\\range\\rolex1.txt");//doc or word or xlx
        mn1.createNewFile();

        //caption in File
        FileWriter bb=new FileWriter("C:\\Users\\Admin\\Desktop\\range\\rolex1.txt");
        bb.write("i am funny");
        bb.close(); //mandatory to run this program

        //FileReader:
        FileReader result=new FileReader("C:\\Users\\Admin\\Desktop\\range\\rolex1.txt");
        int result1=result.read();  //result1 is a temporary storage name
        //  while (result1!=-1){
        System.out.println(result1);
        //  result1=result.read();

        }

        //File Rename:
//        File rename=new File("C:\\Users\\Admin\\Desktop\\range\\rohan.txt");
//        mn1.renameTo(rename); //mn1 is a existing file reference name

      //  File dd= new File("C:\\Users\\Admin\\Desktop\\range\\rohan.txt");
       // dd.delete();





    }


