
// Architecture Name: Modular Architecture

import java.util.Scanner;

class Loginservices{
    boolean login() {
             return true;
                   }}

class Patientservices {
                   void showpatient() {
                    Scanner s=new Scanner(System.in);
                    System.out.print("Enter name:");
                    String a=s.next();
             System.out.println("Patient "+a+" details are showed");
    }
}

   class Appointmentservices   {
         void books() {
                      Scanner s=new Scanner(System.in);
                 System.out.print("Enter docter name: ");
                    String a=s.next();
        System.out.println("Dr "+a+" Appointment is booked");
           }
    }


   class Medicalrecordservices{
          void view() {
            Scanner s=new Scanner(System.in);
           System.out.print("Enter patient name: ");
                    String a=s.next();
             System.out.println(a+" Medical records are displayed");  }
}

class BillingModule {
    void generateBill() {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter bill amount: ");
        int amount = s.nextInt();
        System.out.println("Bill generated for amount: ₹" + amount);
    }
}
  class Notificationservices{
          void send() 
          {
             Scanner s=new Scanner(System.in);
           System.out.print("Enter name of patient :");
           String a=s.next();
           System.out.println("Notification is sented to "+a);
       }}

public class backend {
 public static void main(String[] args) {

     Loginservices login = new Loginservices();

if (login.login()) {
   new Patientservices().showpatient();
    new Appointmentservices().books();
         new Medicalrecordservices().view();
          new BillingModule().generateBill();
     new Notificationservices().send();
        }
    }
    
}
