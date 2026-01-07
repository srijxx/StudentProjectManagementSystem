import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== STUDENT PROJECT MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Project");
            System.out.println("2. View Projects");
            System.out.println("3. Update Project");
            System.out.println("4. Delete Project");
            System.out.println("5. Search Project");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Student Name: ");
                String studentName = sc.nextLine();

                System.out.print("Project Title: ");
                String title = sc.nextLine();

                System.out.print("Domain: ");
                String domain = sc.nextLine();

                System.out.print("Guide Name: ");
                String guide = sc.nextLine();

                System.out.print("Team Members: ");
                String teamMembers = sc.nextLine();

                System.out.print("Description: ");
                String description = sc.nextLine();

                System.out.print("Progress (%): ");
                int progress = sc.nextInt();

                Project p = new Project(
                        studentName, title, domain,
                        guide, teamMembers, description, progress
                );

                ProjectDAO.addProject(p);

            } else if (choice == 2) {
                ProjectDAO.viewProjects();

            } else if (choice == 3) {

                System.out.print("Enter Project ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.println("1. Update Progress");
                System.out.println("2. Update Domain");
                System.out.println("3. Update Guide");
                System.out.print("Choose option: ");
                int opt = sc.nextInt();
                sc.nextLine();

                if (opt == 1) {
                    System.out.print("Enter new progress: ");
                    int prog = sc.nextInt();
                    ProjectDAO.updateProgress(id, prog);

                } else if (opt == 2) {
                    System.out.print("Enter new domain: ");
                    String dom = sc.nextLine();
                    ProjectDAO.updateDomain(id, dom);

                } else if (opt == 3) {
                    System.out.print("Enter new guide: ");
                    String g = sc.nextLine();
                    ProjectDAO.updateGuide(id, g);

                } else {
                    System.out.println("Invalid option");
                }

            } else if (choice == 4) {

                System.out.print("Enter Project ID to delete: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Are you sure? (yes/no): ");
                String confirm = sc.nextLine();

                if (confirm.equalsIgnoreCase("yes")) {
                    ProjectDAO.deleteProject(id);
                } else {
                    System.out.println("Delete cancelled.");
                }

            } else if (choice == 5) {

                System.out.print("Enter student name or domain: ");
                String key = sc.nextLine();
                ProjectDAO.searchProject(key);

            } else if (choice == 6) {
                System.out.println("Thank you!");
                break;

            } else {
                System.out.println("Invalid choice");
            }
        }

        sc.close();
    }
}
