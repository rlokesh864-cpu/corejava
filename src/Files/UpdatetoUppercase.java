package Files;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class UpdatetoUppercase {
    public static void main(String[] args) {
        File file = new File("F:\\Lokesh\\Core Java\\S.txt");
        try {
            StringBuilder content = new StringBuilder();
            try 
                (BufferedReader br = new BufferedReader(new FileReader(file))){
                    String line;
                    while ((line = br.readLine()) != null) {
                        content.append(line.toUpperCase()).append(System.lineSeparator());
                    }
                }
                try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                    bw.write(content.toString());
                }
                System.out.println("File content successfully updated to UPPERCASE!");
            } 
            catch (IOException e) {

                System.out.println("Error: " +e.getMessage());
            }
        }
    }

