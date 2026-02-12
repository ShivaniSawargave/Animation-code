import java.util.*;

class User {
    String name;

    User(String name) {
        this.name = name;
    }
}

class Movie {
    String title;
    String genre;
    String review;

    Movie(String title, String genre) {
        this.title = title;
        this.genre = genre;
        this.review = "";
    }

    void update(String newTitle, String newGenre) {
        this.title = newTitle;
        this.genre = newGenre;
    }

    void addReview(String review) {
        this.review = review;
    }

    public String toString() {
        return "Title: " + title + ", Genre: " + genre + ", Review: " + (review.isEmpty() ? "No reviews yet" : review);
    }
}

public class MovieApp {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<User> users = new ArrayList<>();
    static ArrayList<Movie> movies = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("=== Welcome to MovieApp ===");

        boolean running = true;
        while (running) {
            System.out.println("\nSelect an operation:");
            System.out.println("1. Create a new movie");
            System.out.println("2. Create a new user");
            System.out.println("3. Create a movie review");
            System.out.println("4. Update a movie");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            switch (choice) {
                case 1:
                    createMovie();
                    break;
                case 2:
                    createUser();
                    break;
                case 3:
                    createReview();
                    break;
                case 4:
                    updateMovie();
                    break;
                case 5:
                    running = false;
                    System.out.println("Exiting application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }

    static void createMovie() {
        System.out.print("Enter movie title: ");
        String title = scanner.nextLine();

        System.out.print("Enter movie genre: ");
        String genre = scanner.nextLine();

        movies.add(new Movie(title, genre));
        System.out.println("Movie added successfully!");
    }

    static void createUser() {
        System.out.print("Enter user name: ");
        String name = scanner.nextLine();

        users.add(new User(name));
        System.out.println("User created successfully!");
    }

    static void createReview() {
        if (movies.isEmpty()) {
            System.out.println("No movies available. Create a movie first.");
            return;
        }

        listMovies();
        System.out.print("Enter the movie number to review: ");
        int movieIndex = scanner.nextInt() - 1;
        scanner.nextLine(); // consume newline

        if (movieIndex < 0 || movieIndex >= movies.size()) {
            System.out.println("Invalid movie selection.");
            return;
        }

        System.out.print("Enter your review: ");
        String review = scanner.nextLine();

        movies.get(movieIndex).addReview(review);
        System.out.println("Review added!");
    }

    static void updateMovie() {
        if (movies.isEmpty()) {
            System.out.println("No movies available to update.");
            return;
        }

        listMovies();
        System.out.print("Enter the movie number to update: ");
        int movieIndex = scanner.nextInt() - 1;
        scanner.nextLine(); // consume newline

        if (movieIndex < 0 || movieIndex >= movies.size()) {
            System.out.println("Invalid movie selection.");
            return;
        }

        System.out.print("Enter new title: ");
        String newTitle = scanner.nextLine();

        System.out.print("Enter new genre: ");
        String newGenre = scanner.nextLine();

        movies.get(movieIndex).update(newTitle, newGenre);
        System.out.println("Movie updated successfully!");
    }

    static void listMovies() {
        System.out.println("\n=== Movie List ===");
        for (int i = 0; i < movies.size(); i++) {
            System.out.println((i + 1) + ". " + movies.get(i));
        }
    }
}
