package gym.management;
 
import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
 

class GymManagementSystem {
    private Map<String, User> users;
    private Map<String, Member> members;
    private Map<String, Trainer> trainers;
    private List<Equipment> equipment;
    private User currentUser;
    private Scanner scanner;
    
    // File paths for persistence
    private static final String USERS_FILE = "gym_users.dat";
    private static final String MEMBERS_FILE = "gym_members.dat";
    
    public GymManagementSystem() {
        this.users = new HashMap<>();
        this.members = new HashMap<>();
        this.trainers = new HashMap<>();
        this.equipment = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        initializeSystem();
        loadMembers();
loadTrainers();
loadWorkouts();
    }
    
    private void initializeSystem() {
        // Load data from files
        loadUsersFromFile();
        
        // Create default admin if no users exist
        if (users.isEmpty()) {
            Admin admin = new Admin("admin001", "System Admin", "admin123");
            users.put(admin.getUserId(), admin);
            System.out.println("Default admin created (ID: admin001, Password: admin123)");
        }
        
        // Initialize some equipment
        equipment.add(new Equipment("EQ001", "Treadmill"));
        equipment.add(new Equipment("EQ002", "Elliptical"));
        equipment.add(new Equipment("EQ003", "Bench Press"));
        equipment.add(new Equipment("EQ004", "Squat Rack"));
    }
    
    // File I/O methods - Exception handling demonstrated
    private void loadUsersFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(USERS_FILE))) {
            users = (Map<String, User>) ois.readObject();
            System.out.println("Users loaded from file successfully");
        } catch (FileNotFoundException e) {
            System.out.println("No existing user data found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading user data: " + e.getMessage());
        }
    }
    private void saveMembers() {
    try (PrintWriter pw = new PrintWriter(new FileWriter("members.txt"))) {
        for (Member m : members.values()) {
            // id,name,password,membershipType,weight,age
            pw.println(m.getUserId() + "," +
                       m.getName() + "," +
                       m.getPassword() + "," +
                       m.getMembership().getPlanType() + "," +
                       m.getMetrics().getOrDefault("weight", 0.0) + "," +
                       (m.getAge() == null ? 0 : m.getAge()));
        }
    } catch (Exception e) {
        System.out.println("Error saving members: " + e.getMessage());
    }
}
    
    private void saveUsersToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(USERS_FILE))) {
            oos.writeObject(users);
            System.out.println("Users saved successfully");
        } catch (IOException e) {
            System.out.println("Error saving user data: " + e.getMessage());
        }
    }
    
    // Login system with exception handling
    public boolean login() throws UnauthorizedAccessException {
        System.out.print("\nEnter User ID: ");
        String userId = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();
        
        User user = users.get(userId);
        if (user == null) {
            throw new UnauthorizedAccessException("User not found: " + userId);
        }
        
        if (!user.authenticate(password)) {
            throw new UnauthorizedAccessException("Invalid password for user: " + userId);
        }
        
        currentUser = user;
        System.out.println("\nLogin successful! Welcome, " + user.getName());
        return true;
    }
    
    // Main menu
    public void showMainMenu() {
        if (currentUser == null) {
            System.out.println("Please login first");
            return;
        }
        
        currentUser.displayDashboard();
        
        if (currentUser instanceof Admin) {
            handleAdminMenu();
        } else if (currentUser instanceof Trainer) {
            handleTrainerMenu();
        } else if (currentUser instanceof Member) {
            handleMemberMenu();
        }
    }
    
    private void handleAdminMenu() {
        System.out.print("\nSelect option: ");
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                createMembership();
                break;
            case 2:
                createTrainer();
                break;
            case 3:
                viewAllMembers();
                break;
            case 4:
                generateSystemReports();
                break;
            case 5:
                System.out.println("System settings...");
                break;
        }
    }
    private void loadMembers() {
    File file = new File("members.txt");
    if (!file.exists()) return;

    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
        String line;

        while ((line = br.readLine()) != null) {
            String[] p = line.split(",");
            if (p.length < 6) continue;

            String id = p[0];
            String name = p[1];
            String password = p[2];
            String plan = p[3];
            Double weight = Double.parseDouble(p[4]);
            Integer age = Integer.parseInt(p[5]);

            Membership ms = new Membership(plan);
            Member m = new Member(id, name, password, ms, weight, age);
            members.put(id, m);
        }
    } catch (Exception e) {
        System.out.println("Error loading members: " + e.getMessage());
    }
}
private void saveTrainers() {
    try (PrintWriter pw = new PrintWriter(new FileWriter("trainers.txt"))) {
        for (Trainer t : trainers.values()) {
            pw.println(t.getUserId() + "," + t.getName() + "," + t.getPassword());
        }
    } catch (Exception e) {
        System.out.println("Error saving trainers: " + e.getMessage());
    }
}
private void loadTrainers() {
    File file = new File("trainers.txt");
    if (!file.exists()) return;

    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
        String line;

        while ((line = br.readLine()) != null) {
            String[] p = line.split(",");
            if (p.length < 3) continue;

            Trainer t = new Trainer(p[0], p[1], p[2]);
            trainers.put(p[0], t);
        }
    } catch (Exception e) {
        System.out.println("Error loading trainers: " + e.getMessage());
    }
}
private void saveWorkouts() {
    try (PrintWriter pw = new PrintWriter(new FileWriter("workouts.txt"))) {

        for (Member m : members.values()) {
            for (Workout w : m.getWorkoutHistory()) {
                pw.println(m.getUserId() + ";" +
                           w.getName() + ";" +
                           w.getDuration() + ";" +
                           w.getCaloriesBurned() + ";" +
                           w.getTimestamp());
            }
        }

    } catch (Exception e) {
        System.out.println("Error saving workouts: " + e.getMessage());
    }
}
private void loadWorkouts() {
    File file = new File("workouts.txt");
    if (!file.exists()) return;

    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
        String line;

        while ((line = br.readLine()) != null) {
            String[] p = line.split(";");
            if (p.length < 5) continue;

            String memberId = p[0];
            String name = p[1];
            int duration = Integer.parseInt(p[2]);
            int calories = Integer.parseInt(p[3]);

            Member m = members.get(memberId);
            if (m != null) {
                m.logWorkout(name, duration, calories);
            }
        }
    } catch (Exception e) {
        System.out.println("Error loading workouts: " + e.getMessage());
    }
}

    private void handleTrainerMenu() {
        Trainer trainer = (Trainer) currentUser;
        System.out.print("\nSelect option: ");
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                viewAssignedMembers(trainer);
                break;
            case 2:
                createWorkoutPlan(trainer);
                break;
            case 3:
                trainer.trackProgress();
                break;
            case 4:
                System.out.println(trainer.viewSchedule());
                break;
        }
    }
    
    private void handleMemberMenu() {
        Member member = (Member) currentUser;
        System.out.print("\nSelect option: ");
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                logMemberWorkout(member);
                break;
            case 2:
                member.trackProgress();
                break;
            case 3:
                viewWorkoutHistory(member);
                break;
            case 4:
                viewTrainerDetails(member);
                break;
        }
    }
    
    // Admin functions
    private void createMembership() {
        try {
            System.out.println("\n=== Create New Member ===");
            System.out.print("Member ID: ");
            String memberId = scanner.nextLine();
            
            if (users.containsKey(memberId)) {
                throw new InvalidMembershipException("Member ID already exists");
            }
            
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();
            System.out.print("Plan (Monthly/Quarterly/Annual/Premium): ");
            String planType = scanner.nextLine();
            System.out.print("Weight (kg): ");
            double weight = getDoubleInput();
            System.out.print("Age: ");
            int age = getIntInput();
            
            // Determine plan duration and price
            int months = planType.equalsIgnoreCase("Monthly") ? 1 : 
                        planType.equalsIgnoreCase("Quarterly") ? 3 :
                        planType.equalsIgnoreCase("Annual") ? 12 : 6;
            double price = months * 50.0;
            
            Membership membership = new Membership(memberId + "_MEM", planType, months, price);
            membership.processPayment(price);
            
            Member member = new Member(memberId, name, password, membership, weight, age);
            users.put(memberId, member);
            members.put(memberId, member);
            
            System.out.println("\nMember created successfully!");
            System.out.println("Membership valid until: " + membership.getEndDate());
            
        } catch (InvalidMembershipException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void createTrainer() {
        System.out.println("\n=== Add New Trainer ===");
        System.out.print("Trainer ID: ");
        String trainerId = scanner.nextLine();
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        List<String> certs = new ArrayList<>();
        System.out.print("Add certifications (comma-separated): ");
        String certsInput = scanner.nextLine();
        if (!certsInput.isEmpty()) {
            certs.addAll(Arrays.asList(certsInput.split(",")));
        }
        
        Trainer trainer = new Trainer(trainerId, name, password, certs);
        users.put(trainerId, trainer);
        trainers.put(trainerId, trainer);
        
        System.out.println("Trainer added successfully!");
    }
    
    private void viewAllMembers() {
        System.out.println("\n=== All Members ===");
        for (Member member : members.values()) {
            System.out.println(member);
            System.out.println("  Membership: " + member.getMembership().getPlanType());
            System.out.println("  Workouts: " + member.getWorkoutHistory().size());
        }
    }
    
    // Vararg method for generating multiple reports
    private void generateSystemReports(String... reportTypes) {
        System.out.println("\n=== SYSTEM REPORTS ===");
        System.out.println("Total Users: " + users.size());
        System.out.println("Total Members: " + members.size());
        System.out.println("Total Trainers: " + trainers.size());
        System.out.println("Total Equipment: " + equipment.size());
        
        int activeMembers = 0;
        for (Member member : members.values()) {
            if (member.getMembership().isValid()) {
                activeMembers++;
            }
        }
        System.out.println("Active Memberships: " + activeMembers);
    }
    
    // Member functions
    private void logMemberWorkout(Member member) {
        System.out.println("\n=== Log Workout ===");
        System.out.print("Exercise Type: ");
        String exerciseType = scanner.nextLine();
        System.out.print("Duration (minutes): ");
        int duration = getIntInput();
        System.out.print("Calories burned (0 for auto-calculate): ");
        int calories = getIntInput();
        
        if (calories > 0) {
            member.logWorkout(exerciseType, duration, calories);
        } else {
            member.logWorkout(exerciseType, duration);
        }
    }
    
    private void viewWorkoutHistory(Member member) {
        System.out.println("\n=== Workout History ===");
        List<Workout> history = member.getWorkoutHistory();
        if (history.isEmpty()) {
            System.out.println("No workouts logged yet.");
        } else {
            for (Workout workout : history) {
                System.out.println(workout);
            }
        }
    }
    
    private void viewTrainerDetails(Member member) {
        System.out.println("\n=== Trainer Information ===");
        System.out.println("Feature under development");
    }
    
    // Trainer functions
    private void viewAssignedMembers(Trainer trainer) {
        System.out.println("\n=== Assigned Members ===");
        System.out.println("Total members handled: " + trainer.getMetrics().get("membersHandled"));
    }
    
    private void createWorkoutPlan(Trainer trainer) {
        System.out.println("\n=== Create Workout Plan ===");
        System.out.print("Member ID: ");
        String memberId = scanner.nextLine();
        
        Member member = members.get(memberId);
        if (member == null) {
            System.out.println("Member not found");
            return;
        }
        
        System.out.println("Creating workout plan for: " + member.getName());
        System.out.print("Exercise 1 name: ");
        String ex1 = scanner.nextLine();
        System.out.print("Sets: ");
        int sets1 = getIntInput();
        System.out.print("Reps: ");
        int reps1 = getIntInput();
        
        Workout workout = new Workout("Custom Plan", 60);
        Workout.Exercise exercise1 = workout.new Exercise(ex1, sets1, reps1);
        
        System.out.print("Add another exercise? (y/n): ");
        if (scanner.nextLine().equalsIgnoreCase("y")) {
            System.out.print("Exercise 2 name: ");
            String ex2 = scanner.nextLine();
            System.out.print("Sets: ");
            int sets2 = getIntInput();
            System.out.print("Reps: ");
            int reps2 = getIntInput();
            
            Workout.Exercise exercise2 = workout.new Exercise(ex2, sets2, reps2);
            workout.addExercises(exercise1, exercise2);
        } else {
            workout.addExercises(exercise1);
        }
        
        System.out.println("Workout plan created successfully!");
    }
    
    // Utility methods
    private int getIntInput() {
        try {
            int value = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            return value;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Clear invalid input
            System.out.println("Invalid input. Please enter a number.");
            return 0;
        }
    }
    
    private double getDoubleInput() {
        try {
            double value = scanner.nextDouble();
            scanner.nextLine(); // Consume newline
            return value;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Clear invalid input
            System.out.println("Invalid input. Please enter a number.");
            return 0.0;
        }
    }
    
    public void logout() {
        if (currentUser != null) {
            System.out.println("\nLogging out " + currentUser.getName());
            saveUsersToFile();
            currentUser = null;
        }
    }
    
    public void shutdown() {
       System.out.println("\nSaving data, please wait...");

    saveMembers();
    saveTrainers();
    saveWorkouts();

    System.out.println("All data saved successfully.");
    System.out.println("System shutting down...");
    
    scanner.close();
    }
    
    // Main method
    public static void main(String[] args) {
        GymManagementSystem system = new GymManagementSystem();
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║       SMART GYM MANAGEMENT SYSTEM      ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        boolean running = true;
        while (running) {
            try {
                if (system.currentUser == null) {
                    System.out.println("\n1. Login");
                    System.out.println("2. Exit");
                    System.out.print("Choose option: ");
                    int choice = scanner.nextInt();
                    scanner.nextLine();
                    
                    switch (choice) {
                        case 1:
                            try {
                                system.login();
                            } catch (UnauthorizedAccessException e) {
                                System.out.println("\nLogin Failed: " + e.getMessage());
                            }
                            break;
                        case 2:
                            running = false;
                            break;
                        default:
                            System.out.println("Invalid option");
                    }
                } else {
                    system.showMainMenu();
                    
                    System.out.println("\n0. Logout");
                    System.out.print("Enter 0 to logout or any other key to continue: ");
                    String input = scanner.nextLine();
                    if (input.equals("0")) {
                        system.logout();
                    }
                }
            } catch (Exception e) {
                System.out.println("\n⚠ Error: " + e.getMessage());
                scanner.nextLine(); // Clear buffer
            }
        }
        
        system.shutdown();
        scanner.close();
        System.out.println("\nThank you for using Smart Gym Management System!");
    }
}