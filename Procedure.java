
public class Procedure {
	
	private String procedureN;
	private String procedureD;
	private String practitionerN;
	private double ChargeNum;
	
	
    /////////////////////////////////////////////////////////
    //(1) THree constructor
	// No Argument 
	public Procedure() {
		

	}
	
	// Partial Constructor 
	// This constructor is used when I already have Name &　Date
	public Procedure(String procedureName, String procedureDate) {
	    procedureN = procedureName;
	    procedureD = procedureDate;
	}
	
	// Full things
	// This constructor is used when I already have all the information
	public Procedure(String ProcedureName ,String ProcedureDate,String PractitionerName, double ChargeNumber) {
		procedureN = ProcedureName;
		procedureD=ProcedureDate;
		practitionerN = PractitionerName;	
		ChargeNum = ChargeNumber;
		
		
	}
	
	
    /////////////////////////////////////////////////////////
    // (2) Setter method
	public void setProcedureName(String ProcedureName) {
	    procedureN = ProcedureName;
	}
	public void setProcedureDate(String ProcedureDate) {
		procedureD = ProcedureDate;

    }
	
	
	public void setPractitionerName(String PractitionerName) {
		practitionerN =	PractitionerName;

	}
	
	public void setCharge(double ChargeNumber) {

		ChargeNum = ChargeNumber;	
	}
	
	/////////////////////////////////////////////////////////
	// (3) Getter method
	public String getProcedureName() {
	return procedureN;
	}

	public String getProcedureDate() {
	return procedureD;
	}

	public String getPractitionerName() {
	return practitionerN;
	}
	public double getCharge() {
	return ChargeNum;
	}


	/////////////////////////////////////////////////////////
	// (4) toStirng
	public String toString() {
	return "Procedure: " + procedureN + "\nDate:" + procedureD +"\nPractitioner:"+practitionerN+ "\nCharge:"+ChargeNum;

	}
	
	
	
	
	
  

 
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
