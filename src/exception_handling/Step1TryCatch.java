package exception_handling;

public class Step1TryCatch {

	public static void main(String[] args) {
		
		int[] numbers = {10, 20, 30};
        int divisor = 0;
        
        try {
        	
        	System.out.println(numbers[5]);
        	System.out.println(100/divisor);
        }
        catch(ArrayIndexOutOfBoundsException e) {
        	
        	System.out.println(e.getMessage());
        }
        catch(ArithmeticException e) {
        	
        	System.out.println(e.getMessage());
        }
        finally {
			
        	System.out.println("\"Cleanup complete: finally block ran!\"");
		}
	}
}
