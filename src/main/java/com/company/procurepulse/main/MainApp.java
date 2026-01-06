package com.company.procurepulse.main;

import java.util.Scanner;
import com.company.procurepulse.service.VendorService;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        VendorService service = new VendorService();

        System.out.println("\n=== PROCUREPULSE MENU ===");
        System.out.println("1. Vendor Onboarding (UC1)");
        System.out.println("2. Vendor Update (UC2)");
        System.out.println("3. Vendor Freeze / Blacklist (UC3)");
        System.out.println("4. Create Invoice Draft (UC4)");
        System.out.println("5. Edit Invoice Draft (UC5)");
        System.out.println("6. Submit Invoice (UC6)");
        System.out.println("7. Approve / Reject Invoice (UC7)");
        System.out.println("8. Record Payment (UC8)");
        System.out.println("9. Cancel Invoice (UC9)");
        System.out.println("10. Month-End Closing Report (UC10)");
        System.out.println("0. Exit");
        System.out.print("Choose option: ");


        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter Vendor Code: ");
            String code = sc.next();

            System.out.print("Enter Vendor Name: ");
            String name = sc.next();

            service.createVendor(code, name, "ADMIN");
        }

        else if (choice == 2) {
            System.out.print("Enter Vendor Code to Update: ");
            String code = sc.next();

            System.out.print("New Email (or - to skip): ");
            String email = sc.next();
            if (email.equals("-")) email = null;

            System.out.print("New Phone (or - to skip): ");
            String phone = sc.next();
            if (phone.equals("-")) phone = null;

            System.out.print("New GSTIN (or - to skip): ");
            String gstin = sc.next();
            if (gstin.equals("-")) gstin = null;

            service.updateVendor(code, email, phone, gstin, "ADMIN");
        }

        else {
            System.out.println("Exiting...");
        }

        sc.close();
    }
}
