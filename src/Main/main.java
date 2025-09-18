package Main;

import Config.config;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        config conf = new config();
        
        System.out.println("WELCOME TO THE CAR RENTAL SYSTEM!");
        System.out.println("1. Users");
        System.out.println("2. Cars");
        System.out.println("3. Records");
        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();
        
        switch(choice){
            case 1: 
                System.out.println("1. Add User");
                System.out.println("2. View Users");
                System.out.println("3. Update User");
                System.out.println("4. Delete User");
                System.out.println("5. Back");
                System.out.print("Enter Action: ");
                int userAction = sc.nextInt();
                switch(userAction){
                    case 1: 
                        System.out.println("Enter user name: ");
                        String userName = sc.next();
                        System.out.println("Enter user contact: ");
                        String userContact = sc.next();
                        System.out.println("Enter user email: ");
                        String userEmail = sc.next();
                        System.out.println("Enter user type (Owner, Customer): ");
                        String userType = sc.next();
                        
                        String userSql = "INSERT INTO tbl_users (u_name, u_contact, u_email, u_type) VALUES (?, ?, ?, ?)";
                        conf.addRecord(userSql, userName, userContact, userEmail, userType);
                        break;
                    case 2:
                         System.out.println("Viewing Users...");
                         
                         break;
                }
                break;
            case 2: 
                 System.out.println("1. Add Car");
                System.out.println("2. View Cars");
                System.out.println("3. Update Car");
                System.out.println("4. Delete Car");
                System.out.println("5. Back");
                System.out.print("Enter Action: ");
                int carAction = sc.nextInt();
                switch(carAction){
                    case 1:
                        System.out.println("Enter brand: ");
                        String brand = sc.next();
                        System.out.println("Enter type: ");
                        String carType = sc.next();
                        System.out.println("Enter capacity: ");
                        String capacity = sc.next();
                        System.out.println("Enter plate number: ");
                        String plate = sc.next();
                        System.out.println("Enter rental price: ");
                        double price = sc.nextDouble();
                        
                        String carSql = "INSERT INTO tbl_car (brand, type, capacity, plate, price) VALUES (?, ?, ?, ?, ?)";
                        conf.addRecord(carSql, brand, carType, capacity, plate, price);
                        break;
                }
                break;
            case 3: 
                System.out.println("1. Add Record");
                System.out.println("2. View Records");
                System.out.println("3. Update Record");
                System.out.println("4. Delete Record");
                System.out.println("5. Back");
                System.out.print("Enter Action: ");
                int recordAction = sc.nextInt();
                switch(recordAction){
                    case 1:
                        System.out.println("Enter user ID: ");
                        int userId = sc.nextInt();
                        System.out.println("Enter car ID: ");
                        int carId = sc.nextInt();
                        System.out.println("Enter date (YYYY-MM-DD): ");
                        String date = sc.next();
                        System.out.println("Enter number of days: ");
                        int days = sc.nextInt();
                        System.out.println("Enter status: ");
                        String status = sc.next();
                        
                        String recordSql = "INSERT INTO tbl_records (u_id, c_id, date, days, status) VALUES (?, ?, ?, ?, ?)";
                        conf.addRecord(recordSql, userId, carId, date, days, status);
                        break;
                }
                break;
                
        }
    }
}