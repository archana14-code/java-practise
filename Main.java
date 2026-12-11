import java.util.*;
class Employee{
    String name;
    int id;
    String dept;
    public String getName(){
        return name;
    }
    public int getId(){
        return id;
    }
    public String getDept(){
        return dept;
    }
    public void setNAme(String name){
        this.name=name;
    }
    public void setId(int id){
        this.id=id;
    }
    public void setDept(String dept){
        this.dept=dept;
    }
    public void displayEmployeeInfo(){
        System.out.println("Employee Details: ");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Department: " + dept);

    }
}
class Doctor extends Employee{
    String specialization;
    int experience;
    public String getSpecialization(){
        return specialization;
    }
    public int getExperience(){
        return experience;
    }
    public void setSpecialization(String specialization){
        this.specialization=specialization;
    }
    public void setExperience(int experience){
        this.experience=experience;
    }
    public void displayDoctorInfo(){
        System.out.println("Doctor Details: ");
        System.out.println("Specialization: " + specialization);
        System.out.println("Experience: " + experience + " years");
    }
}
class Surgeon extends Doctor{
    int surgeriesPerformed;
    String operationType;
    public int getSurgeriesPerformed(){
        return surgeriesPerformed;
    }
    public String getOperationType(){
        return operationType;
    }
    public void setSurgeriesPerformed(int surgeriesPerformed){
        this.surgeriesPerformed=surgeriesPerformed;
    }
    public void setOperationType(String operationType){
        this.operationType=operationType;
    }
    public void displaySurgeonInfo(){
        System.out.println("Surgeon Details: ");
        System.out.println("Surgeries Performed: " + surgeriesPerformed);
        System.out.println("Operation Type: " + operationType);
    }
}
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Surgeon s = new Surgeon();
        System.out.println("Enter the Doctor's name: ");
        String name = sc.nextLine();
        s.setNAme(name);
        System.out.println("Enter the Doctor's ID: ");
        int id = sc.nextInt();
        s.setId(id);
        sc.nextLine();
        System.out.println("Enter the Doctor's Department: ");
        String dept = sc.nextLine();
        s.setDept(dept);
        System.out.println("Enter the Doctor's Specialization: ");
        String specialization = sc.nextLine();
        s.setSpecialization(specialization);
        System.out.println("Enter the Doctor's Experience (in years): ");
        int experience = sc.nextInt();
        s.setExperience(experience);
        sc.nextLine();
        System.out.println("Enter the number of Surgeries Performed: ");
        int surgeriesPerformed = sc.nextInt();
        s.setSurgeriesPerformed(surgeriesPerformed);
        sc.nextLine();
        System.out.println("Enter the Operation Type: ");
        String operationType = sc.nextLine();
        s.setOperationType(operationType);

        s.displayEmployeeInfo();
        s.displayDoctorInfo();
        s.displaySurgeonInfo();
    }
    
}
