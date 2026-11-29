//CampusConnectPlus scenario

import javax.swing.JOptionPane;

public class CampusConnectPlus {
  static final int POINTS_PER_EVENT = 10;

  //parallel arrays for event names, categories, capacities, participant counts, and if the user is registered in them or not
  static String[] eventNames = {"Sports Fair Swim Meet", "Robotics Workshop", "HFES Winter Social", "Canadian Brass"};

  static String[] eventCategories = {"Sports", "Academic", "Social", "Cultural"};

  static int[] eventCapacities = {20, 25, 40, 60};

  static int[] participantCounts = {15, 19, 32, 56};

  static boolean[] userRegistered = {false, false, false, false};

  //user's total points
  static int totalPoints = 0;
  
  public static void main(String[] args) {
    
  boolean isRunning = true;
    while (isRunning) {
      String eventTracker = "Event Tracker\n" + "1. View Events\n" + "2. Register for an Event\n" + "3. View Curiosity Alerts\n" + "4. View my Summary\n" + "5. Exit\n";

      String input = JOptionPane.showInputDialog(null, eventTracker, "CampusConnect+", JOptionPane.QUESTION_MESSAGE);

      //TODO make methods for displayEvents, registerForEvent, displayCuriosityAlerts, displaySummary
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
  }

