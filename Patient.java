
public class Patient {
	private String firstName;
    private String middleName;
    private String lastName;

    private String streetAddress;
    private String city;
    private String state;
    private String zipCode;

    private String phoneNumber;
    private String emergencyContactName;
    private String emergencyContactPhone;
    
    
	//////////////////////////////////////////////////////////////
    //(1) Three Constructor  
    // No argument so default value 
    public Patient() {	
    	
    }
    
    // Partial Date received 
    public Patient(String Fname, String Mname, String Lname) {
    	
    	firstName = Fname;
    	middleName= Mname;
    	lastName = Lname;
    }
    
    //got Full attributes of the patient
    public Patient(String Fname, String Mname ,String Lname, String AddressN, String CityN,String StateN,String ZipcodeN,String Phonenumber,String EmergContactN,String EmergContactP ) {
    	
    	firstName = Fname;
    	middleName= Mname;
    	lastName = Lname;
    	streetAddress = AddressN;
    	city = CityN;
    	state = StateN;
    	zipCode = ZipcodeN;
    	phoneNumber= Phonenumber ;
    	emergencyContactName = EmergContactN;
    	emergencyContactPhone = EmergContactP;
    	
    }
    
    //////////////////////////////////////////////////////////////
    //(2) Setter Methods   
    
    // Not really needed if constructor is used,
    public void setFirstName(String Fname) {
   	 firstName = Fname;
   	 
    }
    
    public void setMiddleName(String Mname) {
   	    middleName = Mname;
    }

    
    public void setLastName(String Lname) {
   	    lastName = Lname;
    }
    // Not really needed if constructor is used   
    
    
    public void setStreetAddress(String AddressN) {
   	    streetAddress = AddressN;
    }

    public void setCity(String CityN) {
   	    city = CityN;
    }

    public void setState(String StateN) {
          state = StateN;
    }

    public void setZipCode(String ZipcodeN) {
        zipCode = ZipcodeN;
    }

    public void setPhoneNumber(String Phonenumber) {
   	 phoneNumber = Phonenumber;
    }

    public void setEmergencyContactName(String EmergContactN) {
       emergencyContactName = EmergContactN;
    }

    public void setEmergencyContactPhone(String EmergContactP) {
   	   emergencyContactPhone = EmergContactP;
    }
    
    //////////////////////////////////////////////////////////////
    //(3) Getter
    public String getFirstName() {
   	    return firstName;
    }
    
    public String getMiddleName() {
   	    return middleName;
    }
    
    public String getLastName() {
   	 return lastName;
    }
    
    public String getStreetAddress() {
   	    return streetAddress;
    }
    
    
    public String getCity() {
   	    return city;
    }
    
    public String getState() {
   	    return state;
    }
    
    public String getZipCode() {
   	    return zipCode;
    }
    
    public String getPhoneNumber() {
   	    return phoneNumber;
    }

    public String getEmergencyContactName() {
   	    return emergencyContactName;
    }

    public String getEmergencyContactPhone() {
   	    return emergencyContactPhone;
    }
    
    public String buildFullName() {
   	    return firstName + " " + middleName + " " + lastName;
   	}
    
    public String buildAddress() {
   	 
   	return streetAddress+" "+city +" "+state+" "+ zipCode;
   	 
    }
    public String buildEmergencyContact () {
    	
   	return emergencyContactName + " "+	emergencyContactPhone;
   		 
    }
    
    //////////////////////////////////////////////////////////////
    //(4) To String
    
    public String toString() {
        return "Name: " + buildFullName() + "\nAddress: " + buildAddress() +  "\nEmergency Contact: " + buildEmergencyContact();
    }
    
	
	
	
	
	
	
	

}
