import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Recommendation> recommendations = new ArrayList<>();

        // Sample data
        Recommendation teens = new Recommendation("Teen Readers");
        teens.addBook(new Book("Harry Potter and the Sorcerer's Stone", "J.K. Rowling", "Fantasy", 1997));
        teens.addBook(new Book("The Hunger Games", "Suzanne Collins", "Dystopian", 2008));

        Recommendation professionals = new Recommendation("Working Professionals");
        professionals.addBook(new Book("Atomic Habits", "James Clear", "Self-help", 2018));
        professionals.addBook(new Book("Deep Work", "Cal Newport", "Productivity", 2016));

        recommendations.add(teens);
        recommendations.add(professionals);

        boolean running = true;

        while (running) {
            System.out.println("\n=== Book Recommendation System ===");
            System.out.println("1. View recommendations");
            System.out.println("2. Create recommendation from scratch");
            System.out.println("3. Clone recommendation");
            System.out.println("4. Modify recommendation");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    viewRecommendations(recommendations);
                    break;

                case 2:
                    createRecommendation(scanner, recommendations);
                    break;

                case 3:
                    cloneRecommendation(scanner, recommendations);
                    break;

                case 4:
                    modifyRecommendation(scanner, recommendations);
                    break;

                case 5:
                    running = false;
                    System.out.println("Exiting program.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }

    public static void viewRecommendations(ArrayList<Recommendation> recommendations) {
        if (recommendations.isEmpty()) {
            System.out.println("No recommendations available.");
            return;
        }

        for (int i = 0; i < recommendations.size(); i++) {
            System.out.println("\nRecommendation " + (i + 1));
            System.out.println(recommendations.get(i));
        }
    }

    public static void createRecommendation(Scanner scanner, ArrayList<Recommendation> recommendations) {
        System.out.print("Enter target audience: ");
        String audience = scanner.nextLine();

        Recommendation newRecommendation = new Recommendation(audience);

        System.out.print("How many books do you want to add? ");
        int count;

        try {
            count = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println("\nEnter details for book " + (i + 1) + ":");

            System.out.print("Title: ");
            String title = scanner.nextLine();

            System.out.print("Author: ");
            String author = scanner.nextLine();

            System.out.print("Genre: ");
            String genre = scanner.nextLine();

            System.out.print("Publication year: ");
            int year;

            try {
                year = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid year. Book not added.");
                continue;
            }

            newRecommendation.addBook(new Book(title, author, genre, year));
        }

        recommendations.add(newRecommendation);
        System.out.println("Recommendation created successfully.");
    }

    public static void cloneRecommendation(Scanner scanner, ArrayList<Recommendation> recommendations) {
        if (recommendations.isEmpty()) {
            System.out.println("No recommendations available to clone.");
            return;
        }

        System.out.println("\nAvailable recommendations:");
        for (int i = 0; i < recommendations.size(); i++) {
            System.out.println((i + 1) + ". " + recommendations.get(i).getTargetAudience());
        }

        System.out.print("Choose a recommendation to clone: ");
        int index;

        try {
            index = Integer.parseInt(scanner.nextLine()) - 1;
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
            return;
        }

        if (index < 0 || index >= recommendations.size()) {
            System.out.println("Invalid choice.");
            return;
        }

        Recommendation cloned = recommendations.get(index).clone();

        System.out.print("Enter new target audience for the cloned recommendation: ");
        String newAudience = scanner.nextLine();
        cloned.setTargetAudience(newAudience);

        recommendations.add(cloned);
        System.out.println("Recommendation cloned successfully.");
    }

    public static void modifyRecommendation(Scanner scanner, ArrayList<Recommendation> recommendations) {
        if (recommendations.isEmpty()) {
            System.out.println("No recommendations available to modify.");
            return;
        }

        System.out.println("\nAvailable recommendations:");
        for (int i = 0; i < recommendations.size(); i++) {
            System.out.println((i + 1) + ". " + recommendations.get(i).getTargetAudience());
        }

        System.out.print("Choose a recommendation to modify: ");
        int index;

        try {
            index = Integer.parseInt(scanner.nextLine()) - 1;
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
            return;
        }

        if (index < 0 || index >= recommendations.size()) {
            System.out.println("Invalid choice.");
            return;
        }

        Recommendation selected = recommendations.get(index);

        System.out.println("\n1. Change target audience");
        System.out.println("2. Add a book");
        System.out.println("3. Remove a book");
        System.out.print("Choose an action: ");

        int action;
        try {
            action = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
            return;
        }

        switch (action) {
            case 1:
                System.out.print("Enter new target audience: ");
                String newAudience = scanner.nextLine();
                selected.setTargetAudience(newAudience);
                System.out.println("Target audience updated.");
                break;

            case 2:
                System.out.print("Title: ");
                String title = scanner.nextLine();

                System.out.print("Author: ");
                String author = scanner.nextLine();

                System.out.print("Genre: ");
                String genre = scanner.nextLine();

                System.out.print("Publication year: ");
                int year;

                try {
                    year = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid year.");
                    return;
                }

                selected.addBook(new Book(title, author, genre, year));
                System.out.println("Book added.");
                break;

            case 3:
                System.out.println(selected);
                System.out.print("Enter the book number to remove: ");
                int removeIndex;

                try {
                    removeIndex = Integer.parseInt(scanner.nextLine()) - 1;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number.");
                    return;
                }

                selected.removeBook(removeIndex);
                System.out.println("Book removed if the number was valid.");
                break;

            default:
                System.out.println("Invalid action.");
        }
    }
}