package File;

import java.io.*;

public class FileWritting {
    public static void main(String[] args) throws IOException {

        //writting with file writer
//        FileWriter fw = new FileWriter("G:\\java_practice\\JAVA_FILES\\story.txt");
//
//        String s = "Technology has transformed the way we live, work, and communicate.\n" +"From smartphones to artificial intelligence, innovation continues to shape our daily experiences.\n"+" The internet connects people worldwide, providing instant access to information.\n"+" As technology advances, it offers new opportunities but also raises ethical concerns about privacy, security, and automation.";
//         fw.write(s + "\n" +"ok");
//        System.out.println("Successfully written to file");
//         fw.close();

         //writting with buffered writer

        FileReader fr = new FileReader("G:\\java_practice\\JAVA_FILES\\story.txt");
        BufferedReader br = new BufferedReader(fr);

        FileWriter writer = new FileWriter("G:\\java_practice\\JAVA_FILES\\story2.txt");
        BufferedWriter bw = new BufferedWriter(writer);
        while(true){
            String line = br.readLine();
            if(line == null){
                break;
            }
            bw.write(line);
            bw.newLine();
        }
        bw.write("this is xtra added");
        bw.newLine();
        bw.close();
        fr.close();




    }
}
