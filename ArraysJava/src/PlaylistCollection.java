
import java.util.ArrayList;
import java.util.Scanner;

public class PlaylistCollection {

    public static void main(String[] args) {

        // Create Scanner object to read user input.
        Scanner scanner = new Scanner(System.in);

        // Create an ArrayList to store song titles.
        // Unlike arrays, ArrayList can grow and shrink dynamically.
        ArrayList<String> songs = new ArrayList<>();

        int choice;

        // Display menu until the user chooses Exit.
        do {

            System.out.println("\n===== PLAYLIST MENU =====");
            System.out.println("1. Add Song");
            System.out.println("2. Remove Song");
            System.out.println("3. Display Songs");
            System.out.println("4. Show Number of Songs");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            // Consume the leftover newline.
            scanner.nextLine();

            switch (choice) {

                case 1:

                    // Add a new song to the ArrayList.
                    System.out.print("Enter song title: ");
                    String song = scanner.nextLine();

                    songs.add(song);

                    System.out.println("Song added successfully!");

                    // Demonstrate dynamic growth.
                    System.out.println("Total songs: " + songs.size());

                    break;

                case 2:

                    // Remove a song by its title.
                    System.out.print("Enter song title to remove: ");
                    String removeSong = scanner.nextLine();

                    if (songs.remove(removeSong)) {
                        System.out.println("Song removed successfully!");
                    } else {
                        System.out.println("Song not found!");
                    }

                    break;

                case 3:

                    // Display all songs using a loop.
                    System.out.println("\n===== YOUR PLAYLIST =====");

                    if (songs.isEmpty()) {
                        System.out.println("Playlist is empty.");
                    } else {

                        for (int i = 0; i < songs.size(); i++) {

                            System.out.println(
                                    (i + 1) + ". " + songs.get(i)
                            );
                        }
                    }

                    break;

                case 4:

                    // Display the current number of songs.
                    System.out.println("Total songs in playlist: "
                            + songs.size());

                    break;

                case 5:

                    System.out.println("Exiting playlist. Goodbye!");

                    break;

                default:

                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        // Close Scanner.
        scanner.close();
    }
}

/*
 ARRAY VS ARRAYLIST COMPARISON:

 1. Array:
    - Has a fixed size after creation.
    - Cannot grow or shrink dynamically.
    - Can store primitive and reference types.
    - Example: String[] songs = new String[5];

 2. ArrayList:
    - Can grow and shrink dynamically.
    - Provides add(), remove(), get() and size() methods.
    - Stores objects (primitive values use wrapper classes).
    - Example: ArrayList<String> songs = new ArrayList<>();

 CONCLUSION:
 ArrayList is useful when the number of elements is not fixed.
*/
