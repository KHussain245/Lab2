package labprograms2_3;


import java.util.Scanner;



public class EmployeeInsurance {
    static class Employee {
        int id;
        String name;
        double salary;
        String designation;
        String insuranceScheme;
    }

    static void assignScheme(Employee e) {
        if (e.salary > 50000 && e.designation.equalsIgnoreCase("Manager")) {
            e.insuranceScheme = "Platinum";
        } else if (e.salary > 30000) {
            e.insuranceScheme = "Gold";
        } else {
            e.insuranceScheme = "Silver";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee e = new Employee();

        System.out.print("Enter ID: ");
        e.id = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Enter Name: ");
        e.name = sc.nextLine();

        System.out.print("Enter Salary: ");
        e.salary = sc.nextDouble();
        sc.nextLine(); // consume newline after double

        System.out.print("Enter Designation: ");
        e.designation = sc.nextLine();

        assignScheme(e);

        System.out.println("Insurance Scheme: " + e.insuranceScheme);
        System.out.println("Employee Details: " + e.id + " " + e.name + " " + e.salary + " " + e.designation);
        
        
        sc.close();
    }
}
