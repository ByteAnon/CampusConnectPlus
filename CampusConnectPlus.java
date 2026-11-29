//CampusConnectPlus scenario

import javax.swing.JOptionPane;

public class CampusConnectPlus {
  static final int POINTS_PER_EVENT = 10;

  //parallel arrays for event names, categories, capacities, participant counts, and if the user is registered in them or not
  static String[] eventNames = {"Sports Fair Swim Meet", "Robotics Workshop", "HFES Winter Social", "Canadian Brass"};

  static String[] eventCategories = {"Sports", "Academic", "Social", "Cultural"};

  static int[] eventCapacities = {20, 25, 40, 60};

  static int[] participantCounts = {20, 19, 32, 56};

  static boolean[] userRegistered = {false, false, false, false};

  //user's total points
  static int totalPoints = 0;
  
  public static void main(String[] args) {
    
  boolean isRunning = true;
    while (isRunning) {
      String eventTracker = "Event Tracker\n" + "1. View Events\n" + "2. Register for an Event\n" + "3. View Curiosity Alerts\n" + "4. View my Summary\n" + "5. Exit\n";

      String input = JOptionPane.showInputDialog(null, eventTracker, "CampusConnect+", JOptionPane.QUESTION_MESSAGE);
      //if the user presses cancel the loop ends
      if (input == null) {
        isRunning = false;
        break;
      }
      
      try {
        int choice = Integer.parseInt(input.trim());
        
        switch (choice) {
          case 1:
              displayEvents();
              break;
          case 2:
              registerForEvent();
              break;
          case 3:
              displayCuriosityAlerts();
              break;
          case 4:
              displaySummary();
              break;
          case 5:
              isRunning = false; 
              JOptionPane.showMessageDialog(null, "Thank you for using CampusConnect+!", "Goodbye", JOptionPane.INFORMATION_MESSAGE);
              break;
          default:
            throw new IllegalArgumentException("Please enter a number between 1 and 5.");
            }
        } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid input! Please enter a number between 1 and 5.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(null, e.getMessage(), "Input Error", JOptionPane.WARNING_MESSAGE);
            }
      } //end of while loop

      
  } //end of main method
// Shows all ongoing events using basic if-else and standard concatenation (no ternary operators)
  public static void displayEvents() {
    String message = "=== Ongoing Campus Events ===\n\n";
    for (int i = 0; i < eventNames.length; i++) {
      int spotsLeft = eventCapacities[i] - participantCounts[i];
      String status;
      if (spotsLeft <= 0) {
          status = "FULL";
      } else {
          status = spotsLeft + " spots left";
      }
            
      String regTag;
      if (userRegistered[i]) {
          regTag = " [REGISTERED]";
      } else {
          regTag = "";
      }
      
      message += (i + 1) + ". " + eventNames[i] + regTag + "\n" 
              + "Category: " + eventCategories[i] + " | Attendance: " 
              + participantCounts[i] + "/" + eventCapacities[i] + " (" + status + ")\n\n";
    }

    JOptionPane.showMessageDialog(null, message, "Campus Events", JOptionPane.INFORMATION_MESSAGE);
  }

  // User registration for events using standard string concatenation (no StringBuilder or prompt.toString)
  public static void registerForEvent() {
    String prompt = "Select an event number to register:\n\n";
    for (int i = 0; i < eventNames.length; i++) {
      prompt += (i + 1) + ". " + eventNames[i] + " (" + participantCounts[i] + "/" + eventCapacities[i] + ")\n";
    }

    String input = JOptionPane.showInputDialog(null, prompt, "Event Registration", JOptionPane.QUESTION_MESSAGE);
    if (input == null) {
      return;
    }

    try {
      int selection = Integer.parseInt(input.trim());
      int index = selection - 1;

      if (index < 0 || index >= eventNames.length) {
        JOptionPane.showMessageDialog(null, "Event number out of range (1 - " + eventNames.length + ").", "Error", JOptionPane.WARNING_MESSAGE);
        return;
      }

      if (userRegistered[index]) {
        JOptionPane.showMessageDialog(null, "You are already registered for this event!", "Notice", JOptionPane.INFORMATION_MESSAGE);
        return;
      }

      if (participantCounts[index] >= eventCapacities[index]) {
        JOptionPane.showMessageDialog(null, "Capacity Alert! This event is full.", "Full", JOptionPane.WARNING_MESSAGE);
        return;
      }

      participantCounts[index]++;
      userRegistered[index] = true;
      totalPoints += POINTS_PER_EVENT;

      JOptionPane.showMessageDialog(null, "Registration Confirmed!\nYou earned +" + POINTS_PER_EVENT + " points.\nTotal Points: " + totalPoints, "Success", JOptionPane.INFORMATION_MESSAGE);

    } catch (NumberFormatException e) {
      JOptionPane.showMessageDialog(null, "Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
    }
  }

  // Curiosity Alerts from attendance
  public static void displayCuriosityAlerts() {
    int maxIndex = 0;
    for (int i = 1; i < participantCounts.length; i++) {
      if (participantCounts[i] > participantCounts[maxIndex]) {
        maxIndex = i;
      }
    }

    String topCategory = getMostAttendedCategory();
    String alert = "=== Curiosity Alerts ===\n\n"
                 + "Most Attended Event: " + eventNames[maxIndex] + " (" + participantCounts[maxIndex] + " participants)\n\n"
                 + "Trending Category: " + topCategory;

    JOptionPane.showMessageDialog(null, alert, "Curiosity Alerts", JOptionPane.INFORMATION_MESSAGE);
  }

  // Helper method to find top category using a single loop and basic if-else (no nested loops)
  public static String getMostAttendedCategory() {
    int sportsTotal = 0;
    int academicTotal = 0;
    int socialTotal = 0;
    int culturalTotal = 0;

    for (int i = 0; i < eventCategories.length; i++) {
      if (eventCategories[i].equalsIgnoreCase("Sports")) {
        sportsTotal += participantCounts[i];
      } else if (eventCategories[i].equalsIgnoreCase("Academic")) {
        academicTotal += participantCounts[i];
      } else if (eventCategories[i].equalsIgnoreCase("Social")) {
        socialTotal += participantCounts[i];
      } else if (eventCategories[i].equalsIgnoreCase("Cultural")) {
        culturalTotal += participantCounts[i];
      }
    }

    String bestCategory = "Sports";
    int highest = sportsTotal;

    if (academicTotal > highest) {
      highest = academicTotal;
      bestCategory = "Academic";
    }
    if (socialTotal > highest) {
      highest = socialTotal;
      bestCategory = "Social";
    }
    if (culturalTotal > highest) {
      highest = culturalTotal;
      bestCategory = "Cultural";
    }

    return bestCategory;
  }

  // Display personal summary using standard string concatenation (no StringBuilder)
  public static void displaySummary() {
    String list = "";
    int count = 0;

    for (int i = 0; i < userRegistered.length; i++) {
      if (userRegistered[i]) {
        list += " - " + eventNames[i] + "\n";
        count++;
      }
    }

    if (count == 0) {
      list += " - None yet.\n";
    }

    String summary = "=== Your Summary ===\n\n"
                   + "Registered Events (" + count + "):\n" + list + "\n"
                   + "Total Points: " + totalPoints + "\n"
                   + "Top Category: " + getMostAttendedCategory();

    JOptionPane.showMessageDialog(null, summary, "Summary", JOptionPane.INFORMATION_MESSAGE);
  }

} //end
