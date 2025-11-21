package StudentReportCard;

import java.util.*;

class Student {
    // ANSI color codes for terminal styling
    public static final String RESET = "\u001B[0m";
    public static final String GREEN = "\u001B[32m";
    public static final String RED = "\u001B[31m";
    public static final String CYAN = "\u001B[36m";
    public static final String YELLOW = "\u001B[33m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String PURPLE = "\u001B[35m";
    public static final String BOLD = "\u001B[1m";

    private int rollNo;
    private String name;
    private Map<String, Integer> marks = new LinkedHashMap<>();

    public Student(int rollNo, String name, int hindi, int english, int maths, int science, int socialScience) {
        this.rollNo = rollNo;
        this.name = name;
        marks.put("Hindi", hindi);
        marks.put("English", english);
        marks.put("Maths", maths);
        marks.put("Science", science);
        marks.put("Social Science", socialScience);
    }

    public int getRollNo() { return rollNo; }
    public String getName() { return name; }
    public int getMark(String subject) { return marks.get(subject); }
    public int totalMarks() { return marks.values().stream().mapToInt(Integer::intValue).sum(); }
    public double percentage() { return totalMarks() / 5.0; }
    public String grade() {
        double avg = percentage();
        if (avg >= 90) return "A+";
        else if (avg >= 80) return "A";
        else if (avg >= 60) return "B";
        else if (avg >= 50) return "C";
        else if (avg >= 40) return "D";
        else if (avg <= 33) return "F";
        else return "F";
    }
    public boolean isPass() { return marks.values().stream().allMatch(m -> m >= 33); }

    public void displayReport() {
        String border = PURPLE + "╔" + "═".repeat(50) + "╗" + RESET;
        String sectionBorder = PURPLE + "╠" + "═".repeat(50) + "╣" + RESET;
        String bottom = PURPLE + "╚" + "═".repeat(50) + "╝" + RESET;
        String pad = PURPLE + "║" + RESET;
        String emptyLine = pad + " ".repeat(50) + pad;

        System.out.println(border);
        System.out.printf("%s%s%-50s%s\n", pad, CYAN, "         Student Report Card", pad);
        System.out.println(sectionBorder);
        System.out.printf("%s%s%-50s%s\n", pad, YELLOW, "Student Name : " + BOLD + name + RESET + YELLOW, pad);
        System.out.printf("%s%s%-50s%s\n", pad, YELLOW, "Roll No.     : " + rollNo, pad);
        System.out.println(sectionBorder);
        System.out.printf("%s%s%-50s%s\n", pad, CYAN, "Marks Obtained in Subjects", pad);
        for (Map.Entry<String, Integer> entry : marks.entrySet()) {
            String color = entry.getValue() < 33 ? RED : GREEN;
            System.out.printf("%s%s%-25s: %-21d%s\n", pad, color, entry.getKey(), entry.getValue(), pad);
        }
        System.out.println(sectionBorder);
        System.out.printf("%s%-50s%s\n", pad, "Total Marks      : 500", pad);
        System.out.printf("%s%-50s%s\n", pad, "Marks Obtained   : " + totalMarks(), pad);
        System.out.printf("%s%-50s%s\n", pad, String.format("Percentage       : %.2f%%", percentage()), pad);
        System.out.printf("%s%-50s%s\n", pad, "Grade            : " + grade(), pad);
        System.out.println(sectionBorder);

        String resultText = isPass() 
            ? (GREEN + "Congratulations! You are PASS" + RESET) 
            : (RED + "Sorry, You are FAIL" + RESET);
        System.out.printf("%s%-50s%s\n", pad, resultText, pad);
        System.out.println(bottom);
    }
}

public class StudentReportCardApp {
    private static Scanner sc = new Scanner(System.in);
    private static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        printBanner();
        while (true) {
            System.out.println("\n" + Student.CYAN + "Enter 'hello' to continue:" + Student.RESET);
            String a = sc.nextLine().trim().toLowerCase();
            if (a.equals("hello")) break;
            else System.out.println(Student.RED + "Invalid input. Try again." + Student.RESET);
        }
        mainMenu();
    }

    static void printBanner() {
    	String PURPLE = "\u001B[35m";
        String CYAN = "\u001B[36m";
        String RESET = "\u001B[0m";
        String BOLD = "\u001B[1m";
        
        System.out.println(PURPLE + BOLD +
        	    "██╗   ██╗ ██████╗  ██████╗██╗  ██╗██╗   ██╗    ███╗   ███╗██╗   ██╗\n" +
        	    "██║   ██║██╔═══██╗██╔════╝██║  ██║╚██╗ ██╔╝    ████╗ ████║██║   ██║\n" +
        	    "██║   ██║██║   ██║██║     ███████║ ╚████╔╝     ██╔████╔██║██║   ██║\n" +
        	    "██║   ██║██║   ██║██║     ██╔══██║  ╚██╔╝      ██║╚██╔╝██║██║   ██║\n" +
        	    "╚██████╔╝╚██████╔╝╚██████╗██║  ██║   ██║       ██║ ╚═╝ ██║╚██████╔╝\n" +
        	    " ╚═════╝  ╚═════╝  ╚═════╝╚═╝  ╚═╝   ╚═╝       ╚═╝     ╚═╝ ╚═════╝ \n" + 
        	    RESET);

        System.out.println("		           _____");
        System.out.println("		          |[_]| |");
        System.out.println("		          |+ +| |");
        System.out.println("		      ____|___|_|____");
        System.out.println("		     /**************\\");
        System.out.println("		    /  *  SCHOOL   * \\");
        System.out.println("		   /__________________\\");
        System.out.println("		   ||  []   []   [] ||");
        System.out.println("		   ||  []   []   [] ||");
        System.out.println("		   ||---------------||");
        System.out.println("		 \\=======================/");
        System.out.println();
        

        System.out.println(CYAN + BOLD +
            "       Uchh Vidyalay Madhodih, Ganeli, Tarapur\n" + RESET);
        System.out.println(CYAN +
            "  --------------------------------------------------------\n" +
            "           Excellence | Knowledge | Growth\n" +
            "  --------------------------------------------------------\n" + RESET);
    }

    static void mainMenu() {
        while (true) {
            System.out.println("\n" + Student.BOLD + Student.YELLOW + "Designation:" + Student.RESET);
            System.out.println(Student.YELLOW + "1. Teacher\n2. Student\n3. Exit" + Student.RESET);
            System.out.print(Student.CYAN + "Select your selection: " + Student.RESET);
            int select = safeIntInput();
            switch(select) {
                case 1: 
                    teacherLogin();
                    break;
                case 2: 
                    checkMarks();
                    break;
                case 3:
                    System.out.println(Student.GREEN + "Thank you for visiting." + Student.RESET);
                    return;
                default:
                    System.out.println(Student.RED + "Invalid option." + Student.RESET);
            }
        }
    }

    static void teacherLogin() {
        System.out.println("\n" + Student.BOLD + "---- TEACHER LOGIN ----" + Student.RESET);
        System.out.print("Enter Teacher's ID: ");
        String id = sc.next();
        System.out.print("Enter Password: ");
        String pass = sc.next();
        sc.nextLine(); // consume newline
        if (id.equals("Avinash") && pass.equals("Avi@123")) {
            System.out.println(Student.GREEN + "Login Successful ✅" + Student.RESET);
            enterMarks();
        } else {
            System.out.println(Student.RED + "Invalid ID or Password ❌ Retry." + Student.RESET);
            teacherLogin();
        }
    }

    static void enterMarks() {
        System.out.println(Student.BOLD + "\nEnter Student Details and Marks:" + Student.RESET);
        students.clear();
        for (int i = 1; i <= 3; i++) {
            System.out.println(Student.MAGENTA + "\nEnter Details for Student " + i + Student.RESET);
            System.out.print("Roll No: ");
            int roll = safeIntInput();
            System.out.print("Name: ");
            String name = sc.next();
            System.out.print("Hindi Marks: ");
            int h = safeIntInput();
            System.out.print("English Marks: ");
            int e = safeIntInput();
            System.out.print("Maths Marks: ");
            int m = safeIntInput();
            System.out.print("Science Marks: ");
            int s = safeIntInput();
            System.out.print("Social Science Marks: ");
            int ss = safeIntInput();
            students.add(new Student(roll, name, h, e, m, s, ss));
        }
        System.out.println(Student.GREEN + "Marks Uploaded Successfully.\n" + Student.RESET);
    }

    static void checkMarks() {
        if (students.isEmpty()) {
            System.out.println(Student.RED + "No data available. Teacher should enter marks first." + Student.RESET);
            return;
        }
        System.out.print(Student.CYAN + "Enter Student's Roll No.: " + Student.RESET);
        int roll = safeIntInput();
        Student found = null;
        for (Student s : students) {
            if (s.getRollNo() == roll) {
                found = s;
                break;
            }
        }
        if (found != null)
            found.displayReport();
        else
            System.out.println(Student.RED + "Student not found." + Student.RESET);
    }

    static int safeIntInput() {
        while (true) {
            try {
                return Integer.parseInt(sc.next().trim());
            } catch (NumberFormatException e) {
                System.out.print(Student.RED + "Invalid number. Try again: " + Student.RESET);
            }
        }
    }
}

