package functionalInterfacess;

public class EmpOperations {

	public static void main(String[] args) {
		
		EmpOp e1 = (Employee emp) -> {
			
			System.out.println(emp.getName());
			System.out.println(emp.getId());
			
			return "Employee Details Added ...";
		};
		
		EmpOp delete = (Employee emp) -> {
			
			emp.setName(null);
			emp.setId(0);
			
			return "Deleted Employee Data ........";
		};

		Employee obj = new Employee(0, "Sonu",null, 78);
		System.out.println(e1.apply(obj));
		System.out.println(delete.apply(obj));
	}
	
}