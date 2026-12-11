import java.io.*;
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
    public void setName(String name){
        this.name = name;
    }
    public void setId(int id){
        this.id = id;
    }
    public void setDept(String dept){
        this.dept=dept;
    }
    public void displayEmployeeInfo(){
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Dept: " +dept);
    }
}
class Manager extends Employee{
    String teamsize;
    double bonus;
    public String getTeamsize(){
        return teamsize;
    }
    public double getBonus(){
        return bonus;
    }
    public void setTeamsize(String teamsize){
        this.teamsize=teamsize;
    }
    public void setBonus(double bonus){
        this.bonus=bonus;
    }
    public void displayManagerInfo(){
        System.out.println("Teamsize: " + teamsize);
        System.out.println("Bonus: "  + bonus);
    }
}
public class Solution{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Manager m = new Manager();
        System.out.println("Enter the Employee's name: ");
        String name = sc.nextLine();
        m.setName(name);
        System.out.println("Enter the Employee's ID: ");
        int id = sc.nextInt();
        m.setId(id);
        sc.nextLine();
        System.out.println("Enter the Employee's Department: ");
        String dept = sc.nextLine();
        m.setDept(dept);
        System.out.println("Enter the Team Size: ");
        String teamsize=sc.nextLine();
        m.setTeamsize(teamsize);
        System.out.println("Enter the Bonus: ");
        double bonus = sc.nextDouble();
        m.setBonus(bonus);
        m.displayEmployeeInfo();
        m.displayManagerInfo();

    }
}
