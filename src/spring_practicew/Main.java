package spring_practicew ;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;


public class Main{
	
	public static void main(String[] args) {
		
		ApplicationContext container = new FileSystemXmlApplicationContext("D:\\practice java\\spring.xml");
		
		Address ad = container.getBean("homeAddress",Address.class);
		Address ad1 = container.getBean("officeAdress",Address.class);
		
		System.out.println(ad);
		System.out.println(ad1);
		
		
		
		
		
		System.out.println(ad == ad1);
		
		Customer cuck = container.getBean("customer",Customer.class);
		
		System.out.println(cuck);
		
		Order o = container.getBean("order",Order.class);
		
		System.out.println(o);
	}
	
}