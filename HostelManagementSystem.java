import java.util.*;

// ============================================================
//  CLASS 1: Student — Stores individual student information
// ============================================================
class Student {
    // Private fields — Encapsulation: data hidden from outside
    private int    studentId;       // Unique ID auto-assigned
    private String name;            // Full name of student
    private String course;          // e.g., MCA, BTech, MBA
    private int    year;            // Current year of study
    private String contactNo;       // 10-digit mobile number
    private String guardianName;    // Parent/Guardian name
    private int    roomNumber;      // Allocated room (-1 = not yet allocated)
    private double feePaid;         // Amount of fee already paid (in Rs.)
    private double totalFee;        // Total annual hostel fee based on room type

    // Constructor: initializes a Student object with all required data
    public Student(int studentId, String name, String course,
                   int year, String contactNo, String guardianName) {
        this.studentId   = studentId;
        this.name        = name;
        this.course      = course;
        this.year        = year;
        this.contactNo   = contactNo;
        this.guardianName= guardianName;
        this.roomNumber  = -1;      // -1 means no room allocated yet
        this.feePaid     = 0.0;     // No fee paid at the time of registration
        this.totalFee    = 0.0;     // Set when room is allocated
    }

    // ── Getter methods: used to read private field values ──────────────────────
    public int    getStudentId()    { return studentId; }
    public String getName()         { return name; }
    public String getCourse()       { return course; }
    public int    getYear()         { return year; }
    public String getContactNo()    { return contactNo; }
    public String getGuardianName() { return guardianName; }
    public int    getRoomNumber()   { return roomNumber; }
    public double getFeePaid()      { return feePaid; }
    public double getTotalFee()     { return totalFee; }

    // ── Setter methods: used to update private field values ────────────────────
    public void setRoomNumber(int roomNumber) { this.roomNumber = roomNumber; }
    public void setTotalFee(double totalFee)  { this.totalFee  = totalFee;  }

    // payFee(): adds the payment amount to feePaid, validates against balance
    public String payFee(double amount) {
        double balance = totalFee - feePaid;  // Calculate remaining fee balance
        if (amount <= 0)
            return "ERROR: Payment amount must be greater than zero.";
        if (amount > balance)
            return "ERROR: Amount Rs." + amount + " exceeds balance Rs." + balance;
        feePaid += amount;          // Add payment to running total
        return "SUCCESS: Rs." + amount + " paid. Balance remaining: Rs." + (totalFee - feePaid);
    }

    // isFeePaid(): returns true if full fee has been paid (no balance)
    public boolean isFeePaid() { return feePaid >= totalFee; }

    // displayInfo(): prints a formatted student profile to terminal
    public void displayInfo() {
        System.out.println("  +--------------------------------------------------+");
        System.out.printf ("  | Student ID    : %-31d |\n", studentId);
        System.out.printf ("  | Name          : %-31s |\n", name);
        System.out.printf ("  | Course        : %-31s |\n", course);
        System.out.printf ("  | Year          : %-31d |\n", year);
        System.out.printf ("  | Contact No.   : %-31s |\n", contactNo);
        System.out.printf ("  | Guardian      : %-31s |\n", guardianName);
        System.out.printf ("  | Room Number   : %-31s |\n",
                           (roomNumber == -1 ? "Not Allocated" : String.valueOf(roomNumber)));
        System.out.printf ("  | Total Fee     : Rs. %-27.2f |\n", totalFee);
        System.out.printf ("  | Fee Paid      : Rs. %-27.2f |\n", feePaid);
        System.out.printf ("  | Balance       : Rs. %-27.2f |\n", (totalFee - feePaid));
        System.out.printf ("  | Status        : %-31s |\n",
                           isFeePaid() ? "Fee Cleared" : "Fee Pending");
        System.out.println("  +--------------------------------------------------+");
    }

    // toString(): returns a one-line summary for table-style listing
    @Override
    public String toString() {
        return String.format("%-6d | %-20s | %-10s | Yr%-2d | Room %-4s | Paid: Rs.%-8.0f | Bal: Rs.%-8.0f",
                studentId, name, course, year,
                (roomNumber == -1 ? "N/A" : String.valueOf(roomNumber)),
                feePaid, (totalFee - feePaid));
    }
}

// ============================================================
//  CLASS 2: Room — Represents a single hostel room
// ============================================================
class Room {
    private int           roomNumber;    // Room identifier (101, 102, ... 120)
    private String        roomType;      // "Single", "Double", or "Triple"
    private int           capacity;      // Max students allowed
    private int           occupancy;     // Current number of students in room
    private double        monthlyRent;   // Rent per student per month (in Rs.)
    private List<Integer> studentIds;    // List of StudentIDs assigned to this room

    // Constructor: initializes room with its number, type, and calculates rent/capacity
    public Room(int roomNumber, String roomType) {
        this.roomNumber = roomNumber;
        this.roomType   = roomType;
        this.occupancy  = 0;                     // Fresh room starts empty
        this.studentIds = new ArrayList<>();     // Empty student list at start

        // Set capacity and monthly rent based on room type (business logic)
        switch (roomType) {
            case "Single": this.capacity = 1; this.monthlyRent = 6000; break;
            case "Double": this.capacity = 2; this.monthlyRent = 4500; break;
            case "Triple": this.capacity = 3; this.monthlyRent = 3000; break;
            default:       this.capacity = 2; this.monthlyRent = 4000;
        }
    }

    // ── Getters ────────────────────────────────────────────────────────────────
    public int    getRoomNumber()  { return roomNumber; }
    public String getRoomType()    { return roomType; }
    public int    getCapacity()    { return capacity; }
    public int    getOccupancy()   { return occupancy; }
    public double getMonthlyRent() { return monthlyRent; }
    public double getAnnualFee()   { return monthlyRent * 12; } // 12 months = annual fee

    // isAvailable(): returns true if room has free slots
    public boolean isAvailable() { return occupancy < capacity; }

    // allocate(): assigns a student to this room; returns false if room full
    public boolean allocate(int studentId) {
        if (!isAvailable()) return false;   // Room is already full
        studentIds.add(studentId);          // Add student ID to room's list
        occupancy++;                        // Increment occupancy count
        return true;                        // Allocation successful
    }

    // deallocate(): removes a student from this room; returns false if not found
    public boolean deallocate(int studentId) {
        if (studentIds.remove(Integer.valueOf(studentId))) {  // Remove by value
            occupancy--;    // Decrement occupancy count
            return true;    // Removal successful
        }
        return false;       // Student was not in this room
    }

    // displayStatus(): prints room details in a formatted row
    public void displayStatus() {
        System.out.printf("  Room %3d | %-6s | Cap: %d | Occupied: %d | Free: %d | Rent: Rs.%,6.0f/month%n",
                roomNumber, roomType, capacity, occupancy,
                (capacity - occupancy), monthlyRent);
    }
}

// ============================================================
//  CLASS 3: Hostel — Core business logic of the system
// ============================================================
class Hostel {
    private String              hostelName;  // Name of the hostel
    private List<Room>          rooms;       // List of all Room objects
    private Map<Integer,Student>students;    // Map: studentId -> Student object
    private int                 nextStudentId; // Auto-increment ID counter

    // Constructor: sets up the hostel with 20 pre-defined rooms
    public Hostel(String hostelName) {
        this.hostelName    = hostelName;
        this.rooms         = new ArrayList<>();
        this.students      = new HashMap<>();
        this.nextStudentId = 1001;   // IDs start from 1001

        // Initialize 20 rooms: 5 Single (101-105), 10 Double (106-115), 5 Triple (116-120)
        for (int i = 101; i <= 105; i++) rooms.add(new Room(i, "Single")); // 5 single rooms
        for (int i = 106; i <= 115; i++) rooms.add(new Room(i, "Double")); // 10 double rooms
        for (int i = 116; i <= 120; i++) rooms.add(new Room(i, "Triple")); // 5 triple rooms

        System.out.println("  [SYSTEM] " + hostelName + " initialized with " + rooms.size() + " rooms.");
    }

    // ── METHOD 1: addStudent() — Register a new student in the system ──────────
    public int addStudent(String name, String course, int year,
                          String contact, String guardian) {
        // Create a new Student object with auto-incremented ID
        Student s = new Student(nextStudentId, name, course, year, contact, guardian);
        students.put(nextStudentId, s);    // Store in HashMap for O(1) lookup
        System.out.println("  [SUCCESS] Student registered! ID: " + nextStudentId);
        return nextStudentId++;            // Return assigned ID, then increment counter
    }

    // ── METHOD 2: allocateRoom() — Assign a room to a registered student ───────
    public boolean allocateRoom(int studentId, String preferredType) {
        Student s = students.get(studentId);     // Fetch student from HashMap
        if (s == null) {                         // Check if student exists
            System.out.println("  [ERROR] Student ID " + studentId + " not found.");
            return false;
        }
        if (s.getRoomNumber() != -1) {           // Already has a room? Skip
            System.out.println("  [ERROR] Student already allocated Room " + s.getRoomNumber());
            return false;
        }
        // Search for an available room of the preferred type
        for (Room r : rooms) {
            if (r.getRoomType().equalsIgnoreCase(preferredType) && r.isAvailable()) {
                r.allocate(studentId);                      // Allocate student to room
                s.setRoomNumber(r.getRoomNumber());         // Update student's room number
                s.setTotalFee(r.getAnnualFee());            // Set annual fee for student
                System.out.println("  [SUCCESS] Room " + r.getRoomNumber() +
                        " (" + r.getRoomType() + ") allocated to " + s.getName());
                System.out.printf ("  [INFO]    Annual Fee set to Rs. %,.2f%n", r.getAnnualFee());
                return true;
            }
        }
        // No room of preferred type available — try any available room
        System.out.println("  [WARN] No " + preferredType + " room available. Searching alternatives...");
        for (Room r : rooms) {
            if (r.isAvailable()) {
                r.allocate(studentId);
                s.setRoomNumber(r.getRoomNumber());
                s.setTotalFee(r.getAnnualFee());
                System.out.println("  [SUCCESS] Alternate Room " + r.getRoomNumber() +
                        " (" + r.getRoomType() + ") allocated to " + s.getName());
                return true;
            }
        }
        System.out.println("  [ERROR] Hostel is FULL. No rooms available.");
        return false;    // All rooms are completely occupied
    }

    // ── METHOD 3: viewAllStudents() — Print formatted table of all students ────
    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("  [INFO] No students registered yet."); return;
        }
        System.out.println("\n  +" + "=".repeat(90) + "+");
        System.out.printf ("  | %-88s |%n", " REGISTERED STUDENTS LIST — " + hostelName);
        System.out.println("  +" + "=".repeat(90) + "+");
        System.out.printf ("  | %-6s | %-20s | %-10s | %-4s | %-8s | %-14s | %-12s |%n",
                           "ID","Name","Course","Year","Room","Paid","Balance");
        System.out.println("  |" + "-".repeat(90) + "|");
        // Sort students by ID before displaying
        students.values().stream()
                .sorted(Comparator.comparingInt(Student::getStudentId))
                .forEach(st -> System.out.println("  | " + st + " |"));
        System.out.println("  +" + "=".repeat(90) + "+");
        System.out.println("  Total Students Registered: " + students.size());
    }

    // ── METHOD 4: searchStudent() — Find and display a student's full profile ──
    public void searchStudent(int studentId) {
        Student s = students.get(studentId);   // O(1) HashMap lookup
        if (s == null) {
            System.out.println("  [ERROR] Student ID " + studentId + " NOT FOUND in the system.");
            return;
        }
        System.out.println("\n  [FOUND] Student Profile:");
        s.displayInfo();                       // Call Student's displayInfo() method
    }

    // ── METHOD 5: checkRoomAvailability() — Show current status of all rooms ───
    public void checkRoomAvailability() {
        System.out.println("\n  +" + "=".repeat(62) + "+");
        System.out.printf ("  | %-60s |%n", " ROOM AVAILABILITY STATUS — " + hostelName);
        System.out.println("  +" + "=".repeat(62) + "+");
        String currentType = "";
        for (Room r : rooms) {
            // Print a section header when room type changes (Single/Double/Triple)
            if (!r.getRoomType().equals(currentType)) {
                currentType = r.getRoomType();
                System.out.println("  >> " + currentType + " Rooms:");
            }
            r.displayStatus();    // Print each room's status line
        }
        // Summary counts
        long totalAvailable = rooms.stream().filter(Room::isAvailable).count();
        System.out.println("  +" + "=".repeat(62) + "+");
        System.out.println("  Total Available : " + totalAvailable + " rooms");
        System.out.println("  Total Occupied  : " + (rooms.size() - totalAvailable) + " rooms");
    }

    // ── METHOD 6: payFee() — Process a fee payment for a student ───────────────
    public void payFee(int studentId, double amount) {
        Student s = students.get(studentId);
        if (s == null) {
            System.out.println("  [ERROR] Student ID " + studentId + " not found."); return;
        }
        if (s.getRoomNumber() == -1) {
            System.out.println("  [ERROR] Cannot pay fee before room is allocated."); return;
        }
        String result = s.payFee(amount);        // Delegate to Student's payFee method
        System.out.println("  " + result);       // Print success or error message
    }

    // ── METHOD 7: viewFeeReport() — Show full fee report for all students ──────
    public void viewFeeReport() {
        System.out.println("\n  +" + "=".repeat(72) + "+");
        System.out.printf ("  | %-70s |%n", " FEE COLLECTION REPORT — " + hostelName);
        System.out.println("  +" + "=".repeat(72) + "+");
        System.out.printf ("  | %-6s | %-18s | %-12s | %-12s | %-10s |%n",
                "ID","Name","Total Fee","Paid","Balance");
        System.out.println("  |" + "-".repeat(72) + "|");
        double grandTotal = 0, grandPaid = 0;
        for (Student s : students.values()) {
            if (s.getRoomNumber() == -1) continue;   // Skip unallocated students
            double bal = s.getTotalFee() - s.getFeePaid();
            System.out.printf("  | %-6d | %-18s | Rs.%-9.0f | Rs.%-9.0f | Rs.%-6.0f |%n",
                    s.getStudentId(), s.getName(),
                    s.getTotalFee(), s.getFeePaid(), bal);
            grandTotal += s.getTotalFee();
            grandPaid  += s.getFeePaid();
        }
        System.out.println("  |" + "-".repeat(72) + "|");
        System.out.printf ("  | %-6s | %-18s | Rs.%-9.0f | Rs.%-9.0f | Rs.%-6.0f |%n",
                "TOTAL","",grandTotal,grandPaid,(grandTotal-grandPaid));
        System.out.println("  +" + "=".repeat(72) + "+");
    }

    // ── METHOD 8: removeStudent() — Remove a student and free their room ───────
    public boolean removeStudent(int studentId) {
        Student s = students.get(studentId);
        if (s == null) {
            System.out.println("  [ERROR] Student ID " + studentId + " not found."); return false;
        }
        // Deallocate the room before removing the student
        if (s.getRoomNumber() != -1) {
            for (Room r : rooms) {
                if (r.getRoomNumber() == s.getRoomNumber()) {
                    r.deallocate(studentId);   // Free the room slot
                    System.out.println("  [INFO] Room " + r.getRoomNumber() + " deallocated.");
                    break;
                }
            }
        }
        students.remove(studentId);            // Remove from HashMap
        System.out.println("  [SUCCESS] Student " + s.getName() + " (ID: " + studentId + ") removed.");
        return true;
    }

    // ── METHOD 9: hostelSummary() — Display overall hostel statistics ──────────
    public void hostelSummary() {
        long totalRooms     = rooms.size();
        long available      = rooms.stream().filter(Room::isAvailable).count();
        long occupied       = totalRooms - available;
        long allocated      = students.values().stream()
                                      .filter(s -> s.getRoomNumber() != -1).count();
        double totalFeeExp  = students.values().stream()
                                      .mapToDouble(Student::getTotalFee).sum();
        double totalFeeColl = students.values().stream()
                                      .mapToDouble(Student::getFeePaid).sum();

        System.out.println("\n  +" + "=".repeat(50) + "+");
        System.out.printf ("  | %-48s |%n", " HOSTEL SUMMARY — " + hostelName);
        System.out.println("  +" + "=".repeat(50) + "+");
        System.out.printf ("  | %-28s : %-16d |%n", "Total Rooms",     totalRooms);
        System.out.printf ("  | %-28s : %-16d |%n", "Occupied Rooms",  occupied);
        System.out.printf ("  | %-28s : %-16d |%n", "Available Rooms", available);
        System.out.printf ("  | %-28s : %-16d |%n", "Total Students",  students.size());
        System.out.printf ("  | %-28s : %-16d |%n", "Allocated Students", allocated);
        System.out.printf ("  | %-28s : Rs. %-12.0f |%n", "Expected Fee Revenue", totalFeeExp);
        System.out.printf ("  | %-28s : Rs. %-12.0f |%n", "Fee Collected",        totalFeeColl);
        System.out.printf ("  | %-28s : Rs. %-12.0f |%n", "Outstanding Balance",  (totalFeeExp-totalFeeColl));
        System.out.printf ("  | %-28s : %-15.1f%% |%n",  "Occupancy Rate (%)",
                           totalRooms > 0 ? (occupied * 100.0 / totalRooms) : 0);
        System.out.println("  +" + "=".repeat(50) + "+");
    }

    // Getter for hostelName
    public String getHostelName() { return hostelName; }
}

// ============================================================
//  CLASS 4: HostelManagementSystem — Main driver class
// ============================================================
public class HostelManagementSystem {

    // displayMenu(): prints the main menu options on the terminal
    static void displayMenu(String hostelName) {
        System.out.println("\n  ╔══════════════════════════════════════════════╗");
        System.out.println("  ║     HOSTEL MANAGEMENT SYSTEM                 ║");
        System.out.println("  ║     " + String.format("%-40s", hostelName) + "║");
        System.out.println("  ╠══════════════════════════════════════════════╣");
        System.out.println("  ║  1.  Register New Student                    ║");
        System.out.println("  ║  2.  Allocate Room to Student                ║");
        System.out.println("  ║  3.  View All Students                       ║");
        System.out.println("  ║  4.  Search Student by ID                    ║");
        System.out.println("  ║  5.  Check Room Availability                 ║");
        System.out.println("  ║  6.  Process Fee Payment                     ║");
        System.out.println("  ║  7.  View Fee Report                         ║");
        System.out.println("  ║  8.  Remove Student from Hostel              ║");
        System.out.println("  ║  9.  Hostel Summary / Statistics             ║");
        System.out.println("  ║  0.  Exit System                             ║");
        System.out.println("  ╚══════════════════════════════════════════════╝");
        System.out.print  ("  Enter your choice: ");
    }

    // main(): entry point — initializes hostel and runs the interactive menu loop
    public static void main(String[] args) {
        Scanner sc     = new Scanner(System.in);   // Scanner reads user keyboard input
        Hostel  hostel = new Hostel("Centurion University Boys Hostel - Block A");

        System.out.println("\n  ================================================");
        System.out.println("  Welcome to the Hostel Management System v1.0");
        System.out.println("  Institution: Centurion University of Technology");
        System.out.println("  Developed by: AMAN KUMAR (B.Tech CSE)");
        System.out.println("  ================================================");

        int choice = -1;    // Stores user's menu selection
        // do-while loop: keeps showing menu until user enters 0 (Exit)
        do {
            displayMenu(hostel.getHostelName());  // Print menu every iteration
            try {
                choice = Integer.parseInt(sc.nextLine().trim()); // Parse integer input
            } catch (NumberFormatException e) {
                System.out.println("  [ERROR] Invalid input. Please enter a number (0-9)."); continue;
            }

            switch (choice) {
                case 1:   // Register New Student
                    System.out.print("  Enter Student Name       : "); String name = sc.nextLine();
                    System.out.print("  Enter Course             : "); String course = sc.nextLine();
                    System.out.print("  Enter Year (1-4)         : "); int year = Integer.parseInt(sc.nextLine());
                    System.out.print("  Enter Contact Number     : "); String contact = sc.nextLine();
                    System.out.print("  Enter Guardian Name      : "); String guardian = sc.nextLine();
                    hostel.addStudent(name, course, year, contact, guardian);
                    break;

                case 2:   // Allocate Room
                    System.out.print("  Enter Student ID         : "); int sid = Integer.parseInt(sc.nextLine());
                    System.out.print("  Room Type (Single/Double/Triple): "); String type = sc.nextLine();
                    hostel.allocateRoom(sid, type);
                    break;

                case 3: hostel.viewAllStudents();       break;  // View All Students
                case 4:   // Search Student
                    System.out.print("  Enter Student ID to search: "); int searchId = Integer.parseInt(sc.nextLine());
                    hostel.searchStudent(searchId);
                    break;
                case 5: hostel.checkRoomAvailability(); break;  // Check Room Availability

                case 6:   // Process Fee Payment
                    System.out.print("  Enter Student ID         : "); int feeId = Integer.parseInt(sc.nextLine());
                    System.out.print("  Enter Payment Amount (Rs): "); double amt = Double.parseDouble(sc.nextLine());
                    hostel.payFee(feeId, amt);
                    break;

                case 7: hostel.viewFeeReport();   break;  // View Fee Report
                case 8:   // Remove Student
                    System.out.print("  Enter Student ID to remove: "); int remId = Integer.parseInt(sc.nextLine());
                    hostel.removeStudent(remId);
                    break;
                case 9: hostel.hostelSummary();   break;  // Hostel Summary
                case 0: System.out.println("\n  [EXIT] Thank you for using Hostel Management System. Goodbye!"); break;
                default: System.out.println("  [ERROR] Invalid choice. Enter a number between 0 and 9.");
            }
        } while (choice != 0);    // Loop exits when user selects 0

        sc.close();   // Close Scanner to release system resources
    }
}
