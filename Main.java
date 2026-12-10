import java.util.*;
class Student{
    private String name;
    private int rollNumber;
    Student(){
        name = "Not Assigned";
        rollNumber = 0;
    }
    public String getName(){
        return name;
    }
    public int getRollNumber(){
        return rollNumber;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setRollNumber(int rollNumber){
        this.rollNumber=rollNumber;
    }
    public void displayDetails(){
        System.out.println("Student Details");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
    }
}
public class Main{
    public static void main(String[] args){
        Student s = new Student();
        s.displayDetails();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name");
        String name = sc.nextLine();
        s.setName(name);
        System.out.println("Enter the RollNumber");
        int rollNumber = sc.nextInt();
        s.setRollNumber(rollNumber);
        s.displayDetails();
    }
}

