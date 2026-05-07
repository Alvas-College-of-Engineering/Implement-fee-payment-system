import java.util.Scanner;

class StudentFee {
    int studentId;
    String studentName;
    double totalFees;
    double paidAmount;
    double balance;

    // Constructor
    StudentFee(int id, String name, double fees) {
        studentId = id;
        studentName = name;
        totalFees = fees;
        paidAmount = 0;
        balance = fees;
    }

    // Method to record payment
    void makePayment(double amount) {
        if (amount > 0 && amount <= balance) {
            paidAmount = paidAmount + amount;
            balance = totalFees - paidAmount;
            System.out.println("Payment Successful!");
        } else {
            System.out.println("Invalid Payment Amount!");
        }
    }

    // Method to display fee details
    void displayDetails() {
        System.out.println("\n----- Student Fee Details -----");
        System.out.println("Student ID      : " + studentId);
        System.out.println("Student Name    : " + studentName);
        System.out.println("Total Fees      : " + totalFees);
        System.out.println("Paid Amount     : " + paidAmount);
        System.out.println("Remaining Balance : " + balance);

        if (balance == 0) {
            System.out.println("Payment Status  : Fees Fully Paid");
        } else {
            System.out.println("Payment Status  : Pending");
        }
    }
}

public class FeePaymentSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input student details
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Total Fees: ");
        double fees = sc.nextDouble();

        // Create object
        StudentFee student = new StudentFee(id, name, fees);

        // Payment process
        System.out.print("Enter Payment Amount: ");
        double payment = sc.nextDouble();

        student.makePayment(payment);

        // Display details
        student.displayDetails();

        sc.close();
    }
}
