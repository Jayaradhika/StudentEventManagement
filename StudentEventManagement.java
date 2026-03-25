import java.util.*;

class Event {
    int eventId;
    String eventName;
    List<String> students;

    Event(int id, String name) {
        this.eventId = id;
        this.eventName = name;
        this.students = new ArrayList<>();
    }
}

public class StudentEventManagement {
    static ArrayList<Event> events = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice = 0;

        do {
            System.out.println("\n--- Student Event Management System ---");
            System.out.println("1. Add Event");
            System.out.println("2. Register Student");
            System.out.println("3. View Events");
            System.out.println("4. View Registered Students");
            System.out.println("5. Delete Event");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine(); // clear buffer

                switch (choice) {
                    case 1: addEvent(); break;
                    case 2: registerStudent(); break;
                    case 3: viewEvents(); break;
                    case 4: viewStudents(); break;
                    case 5: deleteEvent(); break;
                    case 6: System.out.println("Exiting..."); break;
                    default: System.out.println("Invalid choice!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number!");
                sc.nextLine(); // clear wrong input
            }

        } while (choice != 6);
    }

    static void addEvent() {
        try {
            System.out.print("Enter Event ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Event Name: ");
            String name = sc.nextLine();

            events.add(new Event(id, name));
            System.out.println("Event added successfully!");
        } catch (InputMismatchException e) {
            System.out.println("Invalid input!");
            sc.nextLine();
        }
    }

    static void registerStudent() {
        try {
            System.out.print("Enter Event ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            for (Event e : events) {
                if (e.eventId == id) {
                    System.out.print("Enter Student Name: ");
                    String student = sc.nextLine();
                    e.students.add(student);
                    System.out.println("Student registered!");
                    return;
                }
            }
            System.out.println("Event not found!");
        } catch (InputMismatchException e) {
            System.out.println("Invalid input!");
            sc.nextLine();
        }
    }

    static void viewEvents() {
        if (events.isEmpty()) {
            System.out.println("No events available.");
            return;
        }

        for (Event e : events) {
            System.out.println("ID: " + e.eventId + ", Name: " + e.eventName);
        }
    }

    static void viewStudents() {
        try {
            System.out.print("Enter Event ID: ");
            int id = sc.nextInt();

            for (Event e : events) {
                if (e.eventId == id) {
                    if (e.students.isEmpty()) {
                        System.out.println("No students registered.");
                    } else {
                        System.out.println("Students in " + e.eventName + ":");
                        for (String s : e.students) {
                            System.out.println("- " + s);
                        }
                    }
                    return;
                }
            }
            System.out.println("Event not found!");
        } catch (InputMismatchException e) {
            System.out.println("Invalid input!");
            sc.nextLine();
        }
    }

    static void deleteEvent() {
        try {
            System.out.print("Enter Event ID to delete: ");
            int id = sc.nextInt();

            Iterator<Event> it = events.iterator();
            while (it.hasNext()) {
                Event e = it.next();
                if (e.eventId == id) {
                    it.remove();
                    System.out.println("Event deleted!");
                    return;
                }
            }
            System.out.println("Event not found!");
        } catch (InputMismatchException e) {
            System.out.println("Invalid input!");
            sc.nextLine();
        }
    }
}