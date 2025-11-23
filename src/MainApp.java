import java.util.*;

import model.MoodEntry;
import services.ProductivityCalculator;
import services.TrendAnalyzer;
import utils.FileManager;

public class MainApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        FileManager fileManager = new FileManager();
        ProductivityCalculator calculator = new ProductivityCalculator();
        TrendAnalyzer analyzer = new TrendAnalyzer();

        while(true) {
            System.out.println("\n===== DAILY PRODUCTIVITY TRACKER =====");
            System.out.println("1. Add today's entry");
            System.out.println("2. Show all entries");
            System.out.println("3. Analyze weekly trend");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            int ch = sc.nextInt();
            sc.nextLine(); // remove leftover newline

            if(ch==1) {
                System.out.print("Mood (Happy / Neutral / Sad): ");
                String mood = sc.nextLine();

                int hours = -1;
                while(hours < 0) {
                    System.out.print("Hours studied today (0 or positive integer): ");
                    String s = sc.nextLine().trim();
                    try { hours = Integer.parseInt(s); if(hours<0) System.out.println("Enter non-negative number."); }
                    catch(Exception e){ System.out.println("Invalid number bro."); }
                }

                System.out.print("Main distraction today: ");
                String distraction = sc.nextLine();

                MoodEntry entry = new MoodEntry(mood, hours, distraction);

                int score = calculator.calculateScore(mood,hours,distraction);
                entry.setScore(score);

                fileManager.saveEntry(entry);
                System.out.println("ok saved. Your productivity score: " + score);

            } else if(ch==2) {
                List<MoodEntry> list = fileManager.loadEntries();
                if(list.isEmpty()) System.out.println("bro you have no entries yet.");
                else {
                    System.out.println("\n--- All Entries ---");
                    for(MoodEntry m : list) System.out.println(m);
                }

            } else if(ch==3) {
                List<MoodEntry> list = fileManager.loadEntries();
                analyzer.analyze(list);

            } else if(ch==4) {
                System.out.println("bye.");
                break;

            } else System.out.println("Invalid choice bro.");
        }

        sc.close();
    }
}
