public class GradingSystem {
    
    // Calculate grade from marks (0-100)
    public String getGrade(int marks) {
        if (marks >= 90) return "A";
        if (marks >= 80) return "B";
        if (marks >= 70) return "C";
        if (marks >= 60) return "D";
        return "F";
    }
    
    // Calculate GPA from marks
    public double calculateGPA(int marks) {
        return (marks / 25.0);
    }
    
    // Check if student passed (marks >= 40)
    public boolean isPassed(int marks) {
        return marks >= 40;
    }
    
    // Check if student is eligible for scholarship (marks >= 85)
    public boolean isScholarshipEligible(int marks) {
        return marks >= 85;
    }
    
    // Calculate average of multiple marks - throws exception if null
    public double calculateAverage(int[] marks) throws NullPointerException {
        if (marks == null) {
            throw new NullPointerException("Marks array cannot be null");
        }
        if (marks.length == 0) {
            return 0;
        }
        
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return sum / (double) marks.length;
    }
    
    // Get grade description - throws exception if null
    public String getGradeDescription(String grade) throws NullPointerException {
        if (grade == null) {
            throw new NullPointerException("Grade cannot be null");
        }
        
        switch (grade) {
            case "A": return "Excellent";
            case "B": return "Good";
            case "C": return "Average";
            case "D": return "Below Average";
            case "F": return "Fail";
            default: return "Invalid Grade";
        }
    }
}

class Student {
    private String name;
    private int marks;
    
    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
    
    public String getName() {
        return name;
    }
    
    public int getMarks() {
        return marks;
    }
}
