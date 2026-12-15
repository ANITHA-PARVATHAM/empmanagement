package git.gitdemo;

public class Employee {

	private int EmpId;
	private String EmpName;
	private double EmpSalary;
	public Employee(int empId,String empName,double empSalary) {
		super();
		EmpId=empId;
		this.EmpName=empName;
		EmpSalary=empSalary;
		
	}
	public int getEmpId() {
		return EmpId;
	}
	public void setEmpId(int empId) {
		EmpId = empId;
	}
	public String getEmpName() {
		return EmpName;
	}
	public void setEmpName(String empName) {
		EmpName = empName;
	}
	public double getEmpSalary() {
		return EmpSalary;
	}
	public void setEmpSalary(double empSalary) {
		EmpSalary = empSalary;
	}
	@Override
	public String toString() {
		return "Employee [EmpId=" + EmpId + ", EmpName=" + EmpName + ", EmpSalary=" + EmpSalary + "]";
	}
	
}
