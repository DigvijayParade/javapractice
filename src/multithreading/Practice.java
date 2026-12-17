package multithreading;

public class Practice extends Thread{

	public static void main(String[] args) {
		
		Practice p = new Practice();
		Practice p1 = new Practice();
		Practice p2= new Practice();
		Practice p3= new Practice();
		
		p.start();
		p1.start();
		p2.start();
		p3.start();
		
	}
	
	@Override
	public void run() {
		
		for(int i = 0 ; i <= 100 ; i++) {
			
			System.out.println("Timer : "+i);
		}
	}
}
