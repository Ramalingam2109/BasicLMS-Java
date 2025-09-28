import java.util.Scanner;

public class LMS {
    public static void main(String[] args) {
        String[] learnerNames = new String[100];
        int[] learnerAges = new int[100];
        int[] learnerXP = new int[100];
        Scanner sc = new Scanner(System.in);
        int learnerCount = 0;
        int maxSize = 100;
        int userChoice = 0;
        do {
            System.out.println("1. Add new user");
            System.out.println("2. List all users");
            System.out.println("3. Calculate average xp's");
            System.out.println();
            userChoice = sc.nextInt();

            if (userChoice == 1) {
                if (learnerCount < maxSize) {
                    System.out.println("Enter the name of the student");
                    String name = sc.next();
                    System.out.println("Enter the age of " + name);  // Fixed prompt
                    int age = sc.nextInt();

                    if (age < 18 || age > 30) {
                        System.out.println("Sorry " + name + ", age not valid.");
                    } else {
                        // CORRECT: Use learnerCount as index
                        learnerAges[learnerCount] = age;
                        learnerNames[learnerCount] = name;
                        System.out.println("Enter the xps of the learner");
                        learnerXP[learnerCount] = sc.nextInt();
                        learnerCount++;  // Increment after adding
                    }
                } else {
                    System.out.println("No more space for learners");
                }
            } else if (userChoice == 2) {
                if (learnerCount == 0) {
                    System.out.println("No learners to display");
                } else {
                    // CORRECT: Only iterate through actual data
                    for (int i = 0; i < learnerCount; i++) {
                        System.out.println("name " + learnerNames[i] + "|xp" + learnerXP[i] + "|age" + learnerAges[i]);
                    }
                }
            } else if (userChoice == 3) {
                if (learnerCount > 0) {
                    int totalLearnerXP = 0;
                    for (int i = 0; i < learnerCount; i++) {  // CORRECT: < instead of <=
                        totalLearnerXP += learnerXP[i];
                    }
                    int averageXP = totalLearnerXP / learnerCount;
                    System.out.println("Average XP: " + averageXP);  // Added output
                } else {
                    System.out.println("No learners to calculate average");
                }
            } else if (userChoice == 4) {
                System.out.println("Thanks for enquiring for LMS");

            } else {
                System.out.println("Enter a valid input");
            }
        } while (userChoice != 4);
    }
}
