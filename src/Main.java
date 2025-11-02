import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        User user1 = new User("User1", new TaskList());
        User user2 = new User("User2", new TaskList());
        User user3 = new User("User3", new TaskList());
        User[] users = {user1, user2, user3};

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Select an option:");
            for (int i = 0; i < users.length; i++) {
                System.out.println((i + 1) + ": Access todo-list menu for " + users[i].name);
            }
            System.out.println((users.length + 1) + ": Print all users and tasks");
            System.out.println((users.length + 2) + ": Exit");
            System.out.print("> ");

            int choice = scanner.nextInt() - 1;
            User selectedUser;
            if (choice < users.length) {
                selectedUser = users[choice];
                userMenu(scanner, selectedUser);
            }
            else if (choice == users.length) {
                System.out.println();
                scanner.nextLine(); // Buffer
                displayAll(scanner, users);
            }
            else if (choice == users.length + 1) {
                System.out.println("Thank you for using the program!");
                System.exit(0);
            }
            else {
                System.out.println("Invalid option, please try again");
            }
        }

    }

    public static void userMenu(Scanner scanner, User user) {
        while (true) {
            System.out.println("Welcome " + user.name + "\n");

            System.out.println("1: Add a task");
            System.out.println("2: Mark a task as completed");
            System.out.println("3: Show all tasks");
            System.out.println("4: Return to main menu");

            System.out.print("> ");

            int selected = scanner.nextInt();
            switch (selected) {
                case 1 -> {
                    scanner.nextLine(); // Buffer

                    System.out.println("Task description: ");
                    String desc = scanner.nextLine();
                    Task task = new Task(desc);
                    user.todoList.insertIntoList(task);
                    System.out.println("Task added successfully");
                    System.out.println("Press enter to continue...");
                    scanner.nextLine();
                }
                case 2 -> {
                    scanner.nextLine(); // Buffer

                    if (user.todoList.head == null) {
                        System.out.println("No tasks!");
                    }
                    else {
                        while (true) {
                            System.out.println("Choose a task to mark as complete: \n");
                            user.todoList.displayList();
                            System.out.print("> ");
                            selected = scanner.nextInt();
                            if (selected > user.todoList.size) {
                                System.out.println("Invalid option, please try again");
                            } else {
                                user.todoList.nodeAtIndex(selected - 1).value.markAsCompleted();
                                System.out.println("Task successfully marked as completed");
                                break;
                            }
                        }
                    }
                    scanner.nextLine(); // Buffer
                    System.out.print("Press enter to continue...");
                    scanner.nextLine();
                }
                case 3 -> {
                    scanner.nextLine(); // Buffer

                    System.out.println();
                    user.todoList.displayList();
                    System.out.println("Press enter to continue...");
                    scanner.nextLine();
                }
                case 4 -> {
                    return;
                }
                default -> System.out.println("Invalid option, please try again");
            }
        }

    }

    public static void displayAll(Scanner scanner, User[] users) {
        for (User user : users) {
            System.out.println(user.name + ":");
            user.todoList.displayList();
            System.out.println();
        }
        System.out.println("Press enter to continue...");
        scanner.nextLine();
    }
}

