package Armstrong_Number;

class Student {
    private String name;
    private double marks;

    // Getter and Setter for Name
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for Marks with Validation
    public double getMarks() {
        return marks;
    }
    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Error: Marks must be strictly between 0 and 100!");
        }
    }
}

public class MainStudent {
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("Rahul");
        
        // Attempting to set valid marks
        s.setMarks(85.5);
        System.out.println(s.getName() + " scored: " + s.getMarks());

        // Attempting to set invalid marks
        s.setMarks(120); 
    }
}
