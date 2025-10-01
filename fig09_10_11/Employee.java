public class Employee {
	private String firstName;                        
	private String lastName;                         
	private String socialSecurityNumber;             
	
	
	public Employee(String firstName, String lastName, String socialSecurityNumber) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.socialSecurityNumber = socialSecurityNumber;
	}

	//getters
	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getSocialSecurityNumber() {
		return socialSecurityNumber;
	}

	
	//setters
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public void setSocialSecurityNumber(String socialSecurityNumber) {
		this.socialSecurityNumber = socialSecurityNumber;
	}

	//toString
	@Override
	public String toString() {
		return String.format("First Name: %s\n Last Name: %s\n SSN: %s\n", 
				getFirstName(), getLastName(), getSocialSecurityNumber());
	}

	
	
	
	
}
