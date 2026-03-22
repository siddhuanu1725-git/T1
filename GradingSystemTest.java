import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class GradingSystemTest {
    
    private GradingSystem gradingSystem;
    
    @Before
    public void setUp() {
        gradingSystem = new GradingSystem();
    }
    
    // ============ assertEquals ============
    @Test
    public void testGetGradeAEquals() {
        String grade = gradingSystem.getGrade(95);
        assertEquals( "A", grade);
    }
    
    @Test
    public void testGetGradeBEquals() {
        String grade = gradingSystem.getGrade(85);
        assertEquals("Grade should be B for marks 85", "B", grade);
    }
    
    @Test
    public void testCalculateGPAEquals() {
        double gpa = gradingSystem.calculateGPA(100);
        assertEquals( 4.0, gpa, 0.01);
    }
    
    // ============ assertNotEquals ============
    @Test
    public void testGetGradeNotEquals() {
        String grade = gradingSystem.getGrade(50);
        assertNotEquals("Grade should not be A for marks 50", "A", grade);
    }
    
    @Test
    public void testCalculateGPANotEquals() {
        double gpa = gradingSystem.calculateGPA(50);
        assertNotEquals("GPA should not be 4.0 for marks 50", 4.0, gpa, 0.01);
    }
    
    // ============ assertTrue ============
    @Test
    public void testIsPassedTrue() {
        boolean passed = gradingSystem.isPassed(60);
        assertTrue("Student with 60 marks should pass", passed);
    }
    
    @Test
    public void testIsScholarshipEligibleTrue() {
        boolean eligible = gradingSystem.isScholarshipEligible(90);
        assertTrue("Student with 90 marks should be eligible for scholarship", eligible);
    }
    
    @Test
    public void testGradeIsNotNull() {
        String grade = gradingSystem.getGrade(75);
        assertNotNull("Grade should not be null", grade);
    }
    
    // ============ assertFalse ============
    @Test
    public void testIsPassedFalse() {
        boolean passed = gradingSystem.isPassed(30);
        assertFalse("Student with 30 marks should fail", passed);
    }
    
    @Test
    public void testIsScholarshipEligibleFalse() {
        boolean eligible = gradingSystem.isScholarshipEligible(80);
        assertFalse("Student with 80 marks should not be eligible for scholarship", eligible);
    }
    
    @Test
    public void testIsPassedExactBoundary() {
        boolean passed = gradingSystem.isPassed(40);
        assertTrue("Student with exactly 40 marks should pass", passed);
    }
    
    // ============ assertNotNull ============
    @Test
    public void testGetGradeDescriptionNotNull() {
        String description = gradingSystem.getGradeDescription("A");
        assertNotNull("Grade description should not be null", description);
    }
    
    // ============ assertArrayEquals ============
    @Test
    public void testArrayEqualsGrades() {
        String[] grades = {
            gradingSystem.getGrade(95),
            gradingSystem.getGrade(85),
            gradingSystem.getGrade(75)
        };
        String[] expectedGrades = {"A", "B", "C"};
        assertArrayEquals("Grades array should match expected grades", expectedGrades, grades);
    }
    
    @Test
    public void testArrayEqualsPassStatus() {
        boolean[] passStatus = {
            gradingSystem.isPassed(50),
            gradingSystem.isPassed(30),
            gradingSystem.isPassed(60)
        };
        boolean[] expectedPassStatus = {true, false, true};
        assertArrayEquals("Pass status array should match", expectedPassStatus, passStatus);
    }
    
    // ============ assertThrows - NullPointerException (Only for methods with exceptions) ============
    @Test
    public void testCalculateAverageThrowsExceptionNullArray() {
        assertThrows(NullPointerException.class, () -> {
            gradingSystem.calculateAverage(null);
        });
    }
    
    @Test
    public void testGetGradeDescriptionThrowsExceptionNullGrade() {
        assertThrows(NullPointerException.class, () -> {
            gradingSystem.getGradeDescription(null);
        });
    }
    
    // ============ Valid Operations Tests ============
    @Test
    public void testGetGradeValidAllGrades() {
        assertEquals("A", gradingSystem.getGrade(95));
        assertEquals("B", gradingSystem.getGrade(85));
        assertEquals("C", gradingSystem.getGrade(75));
        assertEquals("D", gradingSystem.getGrade(65));
        assertEquals("F", gradingSystem.getGrade(35));
    }
    
    @Test
    public void testGetGradeDescriptionValidAllGrades() {
        assertEquals("Excellent", gradingSystem.getGradeDescription("A"));
        assertEquals("Good", gradingSystem.getGradeDescription("B"));
        assertEquals("Average", gradingSystem.getGradeDescription("C"));
        assertEquals("Below Average", gradingSystem.getGradeDescription("D"));
        assertEquals("Fail", gradingSystem.getGradeDescription("F"));
    }
    
    @Test
    public void testCalculateAverageValidMarks() {
        double average = gradingSystem.calculateAverage(new int[]{60, 80, 70});
        assertEquals("Average should be 70", 70.0, average, 0.01);
    }
    
    @Test
    public void testCalculateAverageEmptyArray() {
        double average = gradingSystem.calculateAverage(new int[]{});
        assertEquals("Average of empty array should be 0", 0.0, average, 0.01);
    }
}
