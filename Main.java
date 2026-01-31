import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        TextEditorService editor = new TextEditorService();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== UNDO REDO TEXT EDITOR =====");
            System.out.println("1. Type text");
            System.out.println("2. Undo");
            System.out.println("3. Redo");
            System.out.println("4. Show current text");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter text: ");
                    String input = sc.nextLine();
                    editor.typeText(input);
                    break;

                case 2:
                    editor.undo();
                    break;

                case 3:
                    editor.redo();
                    break;

                case 4:
                    System.out.println("Current Text: " + editor.getText());
                    break;

                case 5:
                    System.out.println("Exiting editor.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}
