package services;
import java.util.*;

import model.MoodEntry;

import java.time.LocalDate;

public class TrendAnalyzer {

    public void analyze(List<MoodEntry> list) {
        if (list.isEmpty()) {
            System.out.println("bro nothing to analyze.");
            return;
        }

        int totalHours = 0;
        HashMap<String,Integer> moodCount = new HashMap<>();
        HashMap<String,Integer> distractionCount = new HashMap<>();
        MoodEntry best = null;
        MoodEntry worst = null;

        for (MoodEntry m : list) {
            totalHours += m.getHours();

            moodCount.put(m.getMood(), moodCount.getOrDefault(m.getMood(),0)+1);
            distractionCount.put(m.getDistraction(), distractionCount.getOrDefault(m.getDistraction(),0)+1);

            if (best==null || m.getScore() > best.getScore()) best = m;
            if (worst==null || m.getScore() < worst.getScore()) worst = m;
        }

        double avgHours = (double) totalHours / list.size();

        // most frequent distraction
        String frequentDistraction = "None";
        int maxCount = 0;
        for (String d : distractionCount.keySet()) {
            if (distractionCount.get(d) > maxCount) {
                maxCount = distractionCount.get(d);
                frequentDistraction = d;
            }
        }

        System.out.println("\n===== Weekly Summary =====");
        System.out.println("Total entries: " + list.size());
        System.out.println("Average hours: " + avgHours);
        System.out.println("Mood frequency: " + moodCount);
        System.out.println("Most frequent distraction: " + frequentDistraction + " (" + maxCount + " times)");
        System.out.println("Best day: " + best.getDate() + " | Score: " + best.getScore());
        System.out.println("Worst day: " + worst.getDate() + " | Score: " + worst.getScore());
        System.out.println("ok done. solid analysis.");
    }
}
