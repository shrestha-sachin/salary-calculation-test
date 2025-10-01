public class HourlyEmployee extends Employee{
	private double hours;
	private double wages;

	public HourlyEmployee(String firstName, String lastName, String socialSecurityNumber, double hours, double wages) {
		super(firstName, lastName, socialSecurityNumber);
		this.hours = hours;
		this.wages = wages;
		
	}

	//getters and setters
	public double getHours() {
		return hours;
	}

	public void setHours(double hours) {
		this.hours = hours;
	}

	public double getWages() {
		return wages;
	}

	public void setWages(double wages) {
		this.wages = wages;
	}
	
	public double earnings() {
	      return getHours() * getWages();
	   }

	@Override
	public String toString() {
		return String.format("%s, Hours Worked: %.2f\n Wage: %.2f\n", 
				super.toString(), getHours(), getWages());
	}
	
	
	
	
	

}
