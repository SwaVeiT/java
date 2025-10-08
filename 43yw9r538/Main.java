import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        // Step 1: Create a list of students
        List<Student> students = Arrays.asList(
            new Student("Aditi", 92),
            new Student("Rahul", 65),
            new Student("Sneha", 88),
            new Student("Karan", 74),
            new Student("Meena", 79)
            );
            
            System.out.println("Students scoring above 75%, sorted by marks:");
            
            
            students.stream()
            
            .filter(s -> s.getMarks() > 75)
            
            .sorted(Comparator.comparingDouble(Student::getMarks))
            
            .map(Student::getName)
            
            .forEach(System.out::println);
        }
    }
    
    class Student {
        private String name;
        private double marks;
    
      
        public Student(String name, double marks) {
            this.name = name;
            this.marks = marks;
        }
    
        public String getName() {
            return name;
        }
    
        public double getMarks() {
            return marks;
        }
    }
