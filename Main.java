package com.realestate;

import com.realestate.model.Property;
import com.realestate.repository.PropertyRepository;
import com.realestate.service.PropertyService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PropertyService service=new PropertyService(new PropertyRepository());
        Scanner sc=new Scanner(System.in);
        boolean running=true;
        System.out.println("=== REAL-ESTATE MANAGEMENT SYSTEM ===");
        while(running){
            System.out.println("\n1. View Properties\n2. Add Property\n3. Exit");
            System.out.print("Choose: ");
            switch(sc.nextLine()){
                case "1": service.getAllProperties().forEach(System.out::println); break;
                case "2":
                    try{
                        System.out.print("Title: "); String title=sc.nextLine();
                        System.out.print("Location: "); String location=sc.nextLine();
                        System.out.print("Price: "); double price=Double.parseDouble(sc.nextLine());
                        System.out.print("Type: "); String type=sc.nextLine();
                        int id=service.getAllProperties().size()+1;
                        service.addProperty(new Property(id,title,location,price,type));
                        System.out.println("Property added successfully.");
                    }catch(NumberFormatException e){System.out.println("Invalid price.");}
                    break;
                case "3": running=false; break;
                default: System.out.println("Invalid option.");
            }
        }
        sc.close();
        System.out.println("Application stopped.");
    }
}
