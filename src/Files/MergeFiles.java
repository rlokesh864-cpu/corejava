package Files;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class MergeFiles {
    public static void main(String[] args) {
        String file1 = "F:\\Lokesh\\Core Java\\S1.txt";
        String file2 = "F:\\Lokesh\\Core Java\\S2.txt";
        String mergedFile = "F:\\Lokesh\\Core Java\\S.txt"; 
        try (
            BufferedReader br1 = new BufferedReader(new FileReader(file1));
            BufferedReader br2 = new BufferedReader(new FileReader(file2));
            BufferedWriter bw = new BufferedWriter(new FileWriter(mergedFile))
        ) {
            String line;
                while ((line = br1.readLine()) != null) {
                    bw.write(line);
                    bw.newLine();
                }
                while ((line = br2.readLine()) != null) {
                    bw.write(line);
                    bw.newLine();
                }   
                System.out.println("Files merged successfully into " + mergedFile);
        }
        catch (IOException e){
            System.out.println("An error occurred while merging files.");
            e.printStackTrace();
        } 
    }
}
