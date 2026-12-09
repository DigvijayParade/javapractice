package functionalInterfacess;

import java.util.Objects;

public class Employee {
	
	private int id ;
	private String name ;
	private String department ;
	private double slary ;
	public Employee() {}
	public Employee(int id, String name, String department, double slary) {
		
		this.id = id;
		this.name = name;
		this.department = department;
		
		this.slary = slary;
	}
	@Override
	public int hashCode() {
		return Objects.hash(department, id, name, slary);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return Objects.equals(department, other.department) && id == other.id && Objects.equals(name, other.name)
				&& Double.doubleToLongBits(slary) == Double.doubleToLongBits(other.slary);
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", department=" + department + ", slary=" + slary + "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public double getSlary() {
		return slary;
	}
	public void setSlary(double slary) {
		this.slary = slary;
	}
	
}
