package studentApp;

public class StudentDriver {
    public static void main(String[] args) {
        Student myStudent = new Student();
        
        myStudent.fName = "Lisa";
        myStudent.lName = "Palombo";
        myStudent.stuId = 123456789;
        myStudent.stuStatus = "Active";
        
        System.out.println("Student Name: " + myStudent.fName + " " + myStudent.lName);
        System.out.println("Student ID: " + myStudent.stuId);
        System.out.println("Student Status: " + myStudent.stuStatus);
    }
}