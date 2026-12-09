package functionalInterfacess;

public class Main {

	Testing test = (a , b) ->  System.out.println(a + b) ;
	
	public static void main(String[] args) {
		
		Main m = new Main();
		
		m.test.meth(10, 20);
	}
}
