# Project Statement – Daily Productivity Tracker

## 1. Problem Statement
Bro, in our busy lives it’s easy to lose track of how productive we are each day.  
People struggle to monitor their mood, hours studied, and distractions, and there’s no simple way to get weekly insights.  
This project solves that by letting users log daily entries and analyze weekly trends to improve productivity.

---

## 2. Scope of the Project
- Track daily mood, study hours, and main distraction  
- Analyze productivity over a week: best/worst day, average hours, frequent distractions  
- Modular design for easy maintenance and future features  
- Console-based, lightweight, and works on any machine with Java installed  

---

## 3. Target Users
- Students wanting to track daily study hours and mood  
- Professionals looking for a simple productivity log  
- Anyone who wants weekly insights into their work/study habits  

---

## 4. High-level Features
1. **Add Daily Entry**  
   - Mood (Happy / Neutral / Sad)  
   - Hours studied  
   - Main distraction  

2. **Show All Entries**  
   - Displays all saved entries in chronological order  

3. **Analyze Weekly Trend**  
   - Calculates average study hours  
   - Shows mood frequency  
   - Detects most frequent distraction  
   - Identifies best and worst day based on productivity score  

4. **Modular Design**  
   - `model` → stores data  
   - `services` → handles calculations and weekly analysis  
   - `utils` → manages file operations  

## 5. Future Enhancements
- **GUI Version**: Convert console app into a Java Swing/JavaFX application for better user experience.  
- **Graphs & Charts**: Visualize weekly trends with bar charts or line graphs for mood, hours, and distractions.  
- **Notifications & Reminders**: Remind users to add daily entries automatically.  
- **Advanced Analytics**: Add monthly or yearly trends, productivity heatmaps, and score comparisons.  
- **Cloud Sync**: Store entries on the cloud to access across multiple devices.  
- **Export Reports**: Generate PDF/CSV reports for entries and trends.

---

### Notes
- All data is stored in `data/results.txt`  
- Program uses **Vansh-style humanized comments** and clear console prompts  
- Fully modular structure makes future expansion easy
