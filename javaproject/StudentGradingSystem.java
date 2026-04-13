import java.util.Scanner;

// Step 1: Define Student class
class Student {

    // Step 2: Private fields (Encapsulation)
    private String name;
    private int[] marks;

    // Step 5: Constructor to initialize data
    public Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    // Step 3: Method to calculate average marks
    public double calculateAverage() {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (double) sum / marks.length;
    }

    // Step 4: Method to assign grade based on average
    public char assignGrade() {
        double average = calculateAverage();

        if (average >= 90)
            return 'A';
        else if (average >= 75)
            return 'B';
        else if (average >= 60)
            return 'C';
        else if (average >= 50)
            return 'D';
        else
            return 'F';
    }

    // Step 6: Method to display student details
    public void displayDetails() {
        System.out.println("\n----- Student Report -----");
        System.out.println("Student Name: " + name);

        System.out.print("Marks: ");
        for (int mark : marks) {
            System.out.print(mark + " ");
        }

        System.out.printf("\nAverage: %.2f", calculateAverage());
        System.out.println("\nGrade: " + assignGrade());
    }
}

// Step 7: Main class to test
public class StudentGradingSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        int[] marks = new int[n];

        System.out.println("Enter marks for " + n + " subjects:");
        for (int i = 0; i < n; i++) {
            marks[i] = sc.nextInt();
        }

        // Creating object of Student class
        Student student = new Student(name, marks);

        // Display result
        student.displayDetails();

        sc.close();
    }
}