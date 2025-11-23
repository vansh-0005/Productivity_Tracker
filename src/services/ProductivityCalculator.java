package services;
public class ProductivityCalculator {

    // ok bro this calculates productivity score 0-100
    public int calculateScore(String mood, int hours, String distraction) {
        int score = 0;

        // mood points
        if (mood.equalsIgnoreCase("Happy")) score += 30;
        else if (mood.equalsIgnoreCase("Neutral")) score += 20;
        else score += 10;

        // hours contribution
        score += hours * 5;

        // distraction impact
        if (distraction.length() < 5) score += 20;
        else score += 10;

        if (score > 100) score = 100; // max 100
        return score;
    }
}
