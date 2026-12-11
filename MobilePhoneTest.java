import java.util.*;
import java.io.*;
class MobilePhone{
    private String brand;
    private double price;
    MobilePhone(){
        brand="Unknown";
        price=0.0;
    }
    public String getBrand(){
        return brand;
    }
    public double getPrice(){
        return price;
    }
    public void setBrand(String brand){
        this.brand = brand;
    } 
    public void setPrice(double price){
        this.price = price;
    }
    public void displayDetails(){
        System.out.println("Mobile Details");
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
    }
}
public class MobilePhoneTest{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        MobilePhone m = new MobilePhone();
        m.displayDetails();
        System.out.println("Enter the brand");
        String brand = sc.nextLine();
        m.setBrand(brand);
        System.out.println("Enter the price:");
        double price = sc.nextDouble();
        m.setPrice(price);
        m.displayDetails();
    }
}