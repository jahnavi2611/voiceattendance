import java.util.*;

public class VoiceAttendance {

    static Scanner sc = new Scanner(System.in);
    static HashMap<Integer, Boolean> attendance = new HashMap<>();

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("  VOICE BASED ATTENDANCE SYSTEM  ");
        System.out.println("=================================");

        while (true) {
            System.out.println("\n1. Start Attendance");
            System.out.println("2. View Attendance");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    startAttendance();
                    break;
                case 2:
                    viewAttendance();
                    break;
                case 3:
                    System.out.println("Thank You!");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    static void startAttendance() {
        System.out.print("\nEnter Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine();

        if (attendance.containsKey(roll)) {
            System.out.println("Attendance already marked!");
            return;
        }

        System.out.print("Speak (type): ");
        String voiceCommand = sc.nextLine();

        if (voiceCommand.toLowerCase().contains("present")) {
            attendance.put(roll, true);
            System.out.println("✅ Attendance Marked Successfully");
        } else {
            System.out.println("❌ Invalid Voice Command");
        }
    }

    static void viewAttendance() {
        System.out.println("\n--- Attendance List ---");

        if (attendance.isEmpty()) {
            System.out.println("No attendance marked yet.");
            return;
        }

        for (int roll : attendance.keySet()) {
            System.out.println("Roll No " + roll + " : Present");
        }
    }
}
