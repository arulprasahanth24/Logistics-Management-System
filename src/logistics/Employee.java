package logistics;

public class Employee {
	
	private int employeeID;
	private String employeeName;
	private String email;
	private String phone;
	private String role;
	private double salary;
	
	public Employee(int employeeID, String employeeName,String email,String phone,String role,double salary) {
		
		this.employeeID = employeeID;
		this.employeeName = employeeName;
		this.email = email;
		this.phone = phone ;
		this.role = role;
		this.salary=salary;
		
		
	}

	public int getEmployeeID() {
		return employeeID;
	}

	public void setEmployeeID(int employeeID) {
		this.employeeID = employeeID;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
