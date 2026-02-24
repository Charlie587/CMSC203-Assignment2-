
/*
 * Class: CMSC203 CRN：30295
 * Instructor: Grigoriy Grinberg
 * Description: Patient App
 * Due: 02/23/2026
 * Platform/compiler:
 * I pledge that I have completed the programming assignment 
  independently. I have not copied the code from a student or   * any source. I have not given my code to any student.
 * Print your Name here: HUA　CHUN CHENG
*/
import java.util.Scanner;

public class PatientDriverApp {
	
	public static void main(String[] args) {
		//////////////////////////////////////////////////////////////
	    //(1)Patient information  
		Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter first name: ");
        String firstName = keyboard.nextLine();

        System.out.print("Enter middle name: ");
        String middleName = keyboard.nextLine();

        System.out.print("Enter last name: ");
        String lastName = keyboard.nextLine();

        System.out.print("Enter street address: ");
        String address =keyboard.nextLine();

        System.out.print("Enter city: ");
        String city = keyboard.nextLine();

        System.out.print("Enter state: ");
        String state =keyboard.nextLine();

        System.out.print("Enter zip code: ");
        String zip = keyboard.nextLine();

        System.out.print("Enter phone number: ");
        String phone =keyboard.nextLine();

        System.out.print("Enter emergency contact name: ");
        String eName = keyboard.nextLine();

        System.out.print("Enter emergency contact phone: ");
        String ePhone =keyboard.nextLine();
        
        
        //Create a Patient object
        Patient patient1 = new Patient(firstName, middleName, lastName);
  
        // give data to Setter 
        patient1.setStreetAddress(address);
        patient1.setCity(city);
        patient1.setState(state);
        patient1.setZipCode(zip);
        patient1.setPhoneNumber(phone);
        patient1.setEmergencyContactName(eName);
        patient1.setEmergencyContactPhone(ePhone);
        
      
        
        
        //////////////////////////////////////////////////////////////
        // (2) Procedure1 : I used no-arg type
        System.out.println();
        System.out.print("Enter Procedure 1 Name:");
        String Proc1Name= keyboard.nextLine();

        System.out.print("Enter Procedure 1 Date:");
        String Proc1Date = keyboard.nextLine();

        System.out.print("Enter Practitioner name:");
        String Proc1Prac = keyboard.nextLine();

        System.out.print("Enter procedure 1 charge:");
        double Proc1Charge = keyboard.nextDouble();
        keyboard.nextLine(); // just formating
        
        
        Procedure proc1 = new Procedure();
        proc1.setProcedureName(Proc1Name);
        proc1.setProcedureDate(Proc1Date);
        proc1.setPractitionerName(Proc1Prac);
        proc1.setCharge(Proc1Charge);
        
        
        
        
     
        //////////////////////////////////////////////////////////////
        // (3) Procedure2 : using partial constructor
        System.out.println();
        System.out.print("Enter Procedure 2 Name:");
        String Proc2Name= keyboard.nextLine();
        
        System.out.print("Enter Procedure 2 Date:");
        String Proc2Date= keyboard.nextLine();

        System.out.print("Enter Practitioner name:");
        String Proc2Prac  = keyboard.nextLine();
        
        System.out.print("Enter procedure 2 charge:");
        double Proc2Charge = keyboard.nextDouble();
        keyboard.nextLine();
     

        Procedure proc2 = new Procedure(Proc2Name, Proc2Date); // Create object 
        proc2.setPractitionerName(Proc2Prac);
        proc2.setCharge(Proc2Charge);
        
        
     
        //////////////////////////////////////////////////////////////
        // (4) Procedure3 :  using full constructor
        System.out.println();
        System.out.print("Enter Procedure 3 Name:");
        String Proc3Name= keyboard.nextLine();
        
        System.out.print("Enter Procedure 3 Date:");
        String Proc3Date= keyboard.nextLine();

        System.out.print("Enter Practitioner name:");
        String Proc3Prac  = keyboard.nextLine();
        
        System.out.print("Enter procedure 3 charge:");
        double Proc3Charge = keyboard.nextDouble();
        keyboard.nextLine();
     
        
        Procedure proc3 = new Procedure(Proc3Name, Proc3Date, Proc3Prac,Proc3Charge);
        
        
       
        /////////////////////////////////////////////////
        /// (5) Print Information 
        /// 

        //Print the information that I collected from the user
        System.out.println();
        System.out.println("Patient Information:");
        displayPatient(patient1);
        System.out.println();
        
        System.out.println("Procedure 1:");
        displayProcedure(proc1);
        System.out.println();
        
        System.out.println("Procedure 2:");
        displayProcedure(proc2);
        System.out.println();
        
        System.out.println("Procedure 3:");
        displayProcedure(proc3);
        System.out.println();
        
        
        // Count the total money from the procedures
        double totalCahrge = calculateTotalCharges(proc1,proc2,proc3);
        
        System.out.printf("Total Charges: $%,.2f\n", totalCahrge);
	}
	
	// THe method displays patient information
	public static void displayPatient(Patient DPatient) {
	    System.out.println(DPatient);
	    
	}
	
	// THe method displays Procedure information
	public static void displayProcedure(Procedure DProcedure) {
	    System.out.println(DProcedure);
	}
	
	// THe method calculates the total information
	public static double calculateTotalCharges(Procedure p1,Procedure p2, Procedure p3) {
		return p1.getCharge() +  p2.getCharge()+ p3.getCharge();
		
		
	}
	
	
	
}
