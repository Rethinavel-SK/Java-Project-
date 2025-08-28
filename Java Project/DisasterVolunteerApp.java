import java.util.*;

// Volunteer Class
class Volunteer {
    int id;
    String name;
    int age;
    String contact;
    String skill;
    String location;
    String availability;

    Volunteer(int id, String name, int age, String contact, String skill, String location) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.contact = contact;
        this.skill = skill;
        this.location = location;
        this.availability = "Available";
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + skill + " | " + location + " | " + availability;
    }
}

// Disaster Class
class Disaster {
    int id;
    String name;
    String location;
    String date;
    String description;

    Disaster(int id, String name, String location, String date, String description) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.date = date;
        this.description = description;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + location + " | " + date + " | " + description;
    }
}

// Requirement Class
class Requirement {
    int disasterId;
    String skill;
    int needed;
    int assigned;

    Requirement(int disasterId, String skill, int needed) {
        this.disasterId = disasterId;
        this.skill = skill;
        this.needed = needed;
        this.assigned = 0;
    }

    @Override
    public String toString() {
        return "DisasterID: " + disasterId + " | Skill: " + skill + " | Needed: " + needed + " | Assigned: " + assigned;
    }
}

// SOS Message Class
class SOS {
    int disasterId;
    String message;
    String timestamp;

    SOS(int disasterId, String message) {
        this.disasterId = disasterId;
        this.message = message;
        this.timestamp = new Date().toString();
    }

    @Override
    public String toString() {
        return "DisasterID: " + disasterId + " | " + message + " | " + timestamp;
    }
}

// Main Application
public class DisasterVolunteerApp {
    static Scanner sc = new Scanner(System.in);
    static List<Volunteer> volunteers = new ArrayList<>();
    static List<Disaster> disasters = new ArrayList<>();
    static List<Requirement> requirements = new ArrayList<>();
    static List<SOS> sosMessages = new ArrayList<>();

    static int volunteerIdCounter = 1;
    static int disasterIdCounter = 1;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Disaster Volunteer Coordination System ===");
            System.out.println("1. Register Volunteer");
            System.out.println("2. Add Disaster Event");
            System.out.println("3. Assign Volunteer");
            System.out.println("4. Search Volunteer by Location");
            System.out.println("5. View Disaster History");
            System.out.println("6. Add/View Disaster Requirements");
            System.out.println("7. Send/View SOS Messages");
            System.out.println("8. View Volunteers");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> registerVolunteer();
                case 2 -> addDisaster();
                case 3 -> assignVolunteer();
                case 4 -> searchByLocation();
                case 5 -> viewDisasterHistory();
                case 6 -> manageRequirements();
                case 7 -> manageSOS();
                case 8 -> viewVolunteers();
                case 9 -> { System.out.println("Exiting..."); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // Register Volunteer
    static void registerVolunteer() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Contact: ");
        String contact = sc.nextLine();
        System.out.print("Enter Skill (Doctor/Driver/etc): ");
        String skill = sc.nextLine();
        System.out.print("Enter Location: ");
        String location = sc.nextLine();

        volunteers.add(new Volunteer(volunteerIdCounter++, name, age, contact, skill, location));
        System.out.println("✅ Volunteer Registered Successfully!");
    }

    // Add Disaster
    static void addDisaster() {
        System.out.print("Enter Disaster Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Location: ");
        String location = sc.nextLine();
        System.out.print("Enter Date (DD-MM-YYYY): ");
        String date = sc.nextLine();
        System.out.print("Enter Description: ");
        String desc = sc.nextLine();

        disasters.add(new Disaster(disasterIdCounter++, name, location, date, desc));
        System.out.println("✅ Disaster Added Successfully!");
    }

    // Assign Volunteer
    static void assignVolunteer() {
        System.out.print("Enter Volunteer ID: ");
        int vid = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Disaster ID: ");
        int did = Integer.parseInt(sc.nextLine());

        for (Volunteer v : volunteers) {
            if (v.id == vid) {
                v.availability = "Assigned to Disaster " + did;
                System.out.println("✅ Volunteer Assigned Successfully!");
                return;
            }
        }
        System.out.println("❌ Volunteer not found!");
    }

    // Search Volunteer by Location
    static void searchByLocation() {
        System.out.print("Enter Location to Search: ");
        String loc = sc.nextLine();
        System.out.println("\nVolunteers in " + loc + ":");
        for (Volunteer v : volunteers) {
            if (v.location.equalsIgnoreCase(loc)) {
                System.out.println(v);
            }
        }
    }

    // View Disaster History
    static void viewDisasterHistory() {
        System.out.println("\n=== Disaster History ===");
        for (Disaster d : disasters) {
            System.out.println(d);
        }
    }

    // Manage Requirements
    static void manageRequirements() {
        System.out.println("1. Add Requirement");
        System.out.println("2. View Requirements");
        int choice = Integer.parseInt(sc.nextLine());

        if (choice == 1) {
            System.out.print("Enter Disaster ID: ");
            int did = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Skill Needed: ");
            String skill = sc.nextLine();
            System.out.print("How many needed? ");
            int needed = Integer.parseInt(sc.nextLine());

            requirements.add(new Requirement(did, skill, needed));
            System.out.println("✅ Requirement Added!");
        } else {
            System.out.print("Enter Disaster ID: ");
            int did = Integer.parseInt(sc.nextLine());
            for (Requirement r : requirements) {
                if (r.disasterId == did) {
                    System.out.println(r);
                }
            }
        }
    }

    // Manage SOS Messages
    static void manageSOS() {
        System.out.println("1. Send SOS");
        System.out.println("2. View SOS");
        int choice = Integer.parseInt(sc.nextLine());

        if (choice == 1) {
            System.out.print("Enter Disaster ID: ");
            int did = Integer.parseInt(sc.nextLine());
            System.out.print("Enter SOS Message: ");
            String msg = sc.nextLine();

            sosMessages.add(new SOS(did, msg));
            System.out.println("🚨 SOS Message Sent!");
        } else {
            System.out.println("\n=== SOS Messages ===");
            for (SOS s : sosMessages) {
                System.out.println(s);
            }
        }
    }

    // View Volunteers
    static void viewVolunteers() {
        System.out.println("\n=== Volunteers List ===");
        for (Volunteer v : volunteers) {
            System.out.println(v);
        }
    }
}
