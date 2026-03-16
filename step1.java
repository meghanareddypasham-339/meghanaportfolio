package P1;
import java.util.*;

class Player {
    int id;
    String name;
    int score;

    Player(int id, String name, int score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }
}

public class step1 {

    static Player players[] = new Player[50];
    static int count = 0;

    static Stack<Player> undoStack = new Stack<>();
    static Queue<Player> submissionQueue = new LinkedList<>();

    static Scanner sc = new Scanner(System.in);

    // Add Score
    static void addScore() {

        System.out.print("Enter Player ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Player Name: ");
        String name = sc.next();

        System.out.print("Enter Score: ");
        int score = sc.nextInt();

        Player p = new Player(id, name, score);

        players[count] = p;
        count++;

        undoStack.push(p);
        submissionQueue.add(p);

        System.out.println("Score Added!");
    }

    // Display Scores
    static void displayScores() {

        if (count == 0) {
            System.out.println("No scores available");
            return;
        }

        System.out.println("\nAll Scores:");
        for (int i = 0; i < count; i++) {
            System.out.println(players[i].id + " " + players[i].name + " " + players[i].score);
        }
    }

    // Leaderboard
    static void leaderboard() {

        Player temp[] = Arrays.copyOf(players, count);

        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (temp[i].score < temp[j].score) {
                    Player t = temp[i];
                    temp[i] = temp[j];
                    temp[j] = t;
                }
            }
        }

        System.out.println("\n--- Leaderboard ---");
        for (int i = 0; i < count; i++) {
            System.out.println(temp[i].name + " : " + temp[i].score);
        }
    }

    // Search
    static void searchScore() {

        System.out.print("Enter Player ID: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (players[i].id == id) {
                System.out.println("Found: " + players[i].name + " Score: " + players[i].score);
                return;
            }
        }

        System.out.println("Player not found");
    }

    // Update
    static void updateScore() {

        System.out.print("Enter Player ID: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (players[i].id == id) {
                System.out.print("Enter New Score: ");
                players[i].score = sc.nextInt();
                System.out.println("Score Updated");
                return;
            }
        }

        System.out.println("Player not found");
    }

    // Delete
    static void deleteScore() {

        System.out.print("Enter Player ID: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {

            if (players[i].id == id) {

                for (int j = i; j < count - 1; j++) {
                    players[j] = players[j + 1];
                }

                count--;

                System.out.println("Score Deleted");
                return;
            }
        }

        System.out.println("Player not found");
    }

    // Sort Scores
    static void sortScores() {

        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {

                if (players[i].score < players[j].score) {

                    Player t = players[i];
                    players[i] = players[j];
                    players[j] = t;
                }
            }
        }

        System.out.println("Scores Sorted!");
    }

   
    static void highestScore() {

        int max = players[0].score;

        for (int i = 1; i < count; i++) {
            if (players[i].score > max) {
                max = players[i].score;
            }
        }

        System.out.println("Highest Score: " + max);
    }

    // Average Score
    static void averageScore() {

        int sum = 0;

        for (int i = 0; i < count; i++) {
            sum += players[i].score;
        }

        System.out.println("Average Score: " + (sum / count));
    }

    // Undo
    static void undoScore() {

        if (!undoStack.isEmpty()) {

            Player p = undoStack.pop();
            count--;

            System.out.println("Last score undone: " + p.name);
        } else {
            System.out.println("Nothing to undo");
        }
    }

    // Submission Order
    static void showSubmissionOrder() {

        System.out.println("\nSubmission Order:");

        for (Player p : submissionQueue) {
            System.out.println(p.name + " " + p.score);
        }
    }

    public static void main(String[] args) {

        System.out.print("Enter number of players: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            addScore();
        }

        leaderboard();
        highestScore();
        averageScore();

        int choice;

        do {

            System.out.println("\nMENU");
            System.out.println("1 Add Score");
            System.out.println("2 Display All Scores");
            System.out.println("4 Search Score");
            System.out.println("5 Update Score");
            System.out.println("6 Delete Score");
            System.out.println("7 Sort Scores");
            System.out.println("10 Undo Score");
            System.out.println("11 Show Submission Order");
            System.out.println("12 Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addScore();
                    break;

                case 2:
                    displayScores();
                    break;

                case 3:
                    searchScore();
                    break;

                case 4:
                    updateScore();
                    break;

                case 5:
                    deleteScore();
                    break;

                case 6:
                    sortScores();
                    break;

                case 7:
                    undoScore();
                    break;

                case 8:
                    showSubmissionOrder();
                    break;

                case 9:
                    System.out.println("Program Ended");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 9);
    }
}