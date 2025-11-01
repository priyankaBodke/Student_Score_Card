package ReportCard;

public class Student {
    private String name;
    private int rollNo;
    private double[] marks;
    private double total;
    private double percentage;
    private char grade;

    public Student(String name, int rollNo, double[] marks) throws InvalidMarksException {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
        validateMarks();
        calculateResults();
    }

    private void validateMarks() throws InvalidMarksException {
        for (double m : marks) {
            if (m < 0 || m > 100) {
                throw new InvalidMarksException("Marks must be between 0 and 100.");
            }
        }
    }

    private void calculateResults() {
        total = 0;
        for (double m : marks) {
            total += m;
        }
        percentage = total / marks.length;

        if (percentage >= 90) grade = 'A';
        else if (percentage >= 75) grade = 'B';
        else if (percentage >= 60) grade = 'C';
        else if (percentage >= 40) grade = 'D';
        else grade = 'F';
    }

    public String getName() { return name; }
    public int getRollNo() { return rollNo; }
    public double getTotal() { return total; }
    public double getPercentage() { return percentage; }
    public char getGrade() { return grade; }

    public void displayReport() {
        System.out.println("\n--- Student Report Card ---");
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        for (int i = 0; i < marks.length; i++) {
            System.out.println(" Subject " + (i + 1) + ": " + marks[i]);
        }
        System.out.println("Total: " + total);
        System.out.println("Percentage: " + String.format("%.2f", percentage) + "%");
        System.out.println("Grade: " + grade);
        System.out.println("---------------------------");
    }
}

