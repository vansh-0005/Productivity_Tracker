package model;
import java.time.LocalDate;

public class MoodEntry {

    private String mood;
    private int hours;
    private String distraction;
    private LocalDate date;
    private int score; // bro this is your productivity score

    // simple constructor bro
    public MoodEntry(String mood, int hours, String distraction) {
        this.mood = mood;
        this.hours = hours;
        this.distraction = distraction.replace(",", " "); // no commas, bro
        this.date = LocalDate.now(); // today date auto
        this.score = 0; // will calculate later
    }

    // getters
    public int getHours() { return hours; }
    public String getMood() { return mood; }
    public String getDistraction() { return distraction; }
    public LocalDate getDate() { return date; }
    public int getScore() { return score; }

    // allow setting score after calculation
    public void setScore(int score) { this.score = score; }

    // print nicely
    public String toString() {
        return date + " | Mood: " + mood + " | Hours: " + hours + " | Distraction: " + distraction + " | Score: " + score;
    }

    // save to file
    public String serialize() {
        return date + "," + mood + "," + hours + "," + distraction + "," + score;
    }

    // read from file safely
    public static MoodEntry deserialize(String line) {
        try {
            String[] p = line.split(",",5);
            if (p.length < 5) return null;
            LocalDate date = LocalDate.parse(p[0]);
            String mood = p[1];
            int hours = Integer.parseInt(p[2]);
            String distraction = p[3];
            int score = Integer.parseInt(p[4]);
            MoodEntry m = new MoodEntry(mood, hours, distraction);
            m.setScore(score);
            return m;
        } catch (Exception e) {
            return null; // skip bad line
        }
    }
}
