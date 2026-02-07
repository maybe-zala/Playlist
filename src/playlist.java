import java.util.Scanner;
import java.util.ArrayList;

public class playlist {
    public static void main(String[] args) {
        ArrayList<String>  songs = new ArrayList<>();
        Scanner input = new Scanner (System.in);
        while (true) {
            System.out.println("My Playlist");
            System.out.println("Please choose an option from the list below:");
            System.out.println("1. Add a song");
            System.out.println("2. Remove a song");
            System.out.println("3. View all songs");
            System.out.println("4. Exit");
            System.out.print("> ");



            int choice = input.nextInt();
            if (choice == 1){
                System.out.println("What song would you like to add?");
                System.out.print("> ");
                String song = input.next();
                songs.add(song);
                System.out.println(song + " added to playlist.");
            }
            else if (choice == 2){
                System.out.println("What song would you like to remove?");
                System.out.print("> ");
                String song = input.next();
                songs.remove(song);
                System.out.println(song + " removed from playlist.");
            }
            else if (choice == 3){
                System.out.println(songs);
            }
            else if (choice == 4){
                System.out.println("Goodbye!");
                System.exit(0);
            }
            else {
                System.out.println("Invalid choice.");
            }
        }

    }}
