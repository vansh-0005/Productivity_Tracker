package utils;

import java.io.*;
import java.util.*;
import model.MoodEntry;

public class FileManager {

    private final String FILE = "data/results.txt"; // now stored in data folder

    public FileManager() {
        try {
            File f = new File("data");
            if(!f.exists()) f.mkdir(); // create data folder if not exist
            File file = new File(FILE);
            if(!file.exists()) file.createNewFile();
        } catch(Exception e) {
            System.out.println("error creating data folder/file: " + e.getMessage());
        }
    }

    public void saveEntry(MoodEntry entry) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE,true));
            bw.write(entry.serialize());
            bw.newLine();
            bw.close();
        } catch (Exception e) {
            System.out.println("error while saving bro: " + e.getMessage());
        }
    }

    public List<MoodEntry> loadEntries() {
        List<MoodEntry> list = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE));
            String line;
            while((line = br.readLine()) != null) {
                MoodEntry m = MoodEntry.deserialize(line);
                if(m!=null) list.add(m);
            }
            br.close();
        } catch (Exception e) {
            // ignore if file missing
        }
        return list;
    }
}
