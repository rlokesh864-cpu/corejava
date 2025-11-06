package Files;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class WordOccurance {
    public static void main(String[] args) {
        String filepath = "F:\\Lokesh\\Core Java\\sample.txt";
        String searchWord = "Lokesh";
        int count = 0;
        try(BufferedReader br = new BufferedReader(new FileReader(filepath)))
        {
            String line;
            while((line = br.readLine()) != null)
            {
                String[] words = line.split("\\W+");
                for (String word : words)
                {
                    if (word.equalsIgnoreCase(searchWord)) {
                        count++;
                    }
                }
            } 
            System.out.println("The word \"" + searchWord + "\" occurred " + count + "times.");
        }
        catch(IOException e){
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        }
    }
}
