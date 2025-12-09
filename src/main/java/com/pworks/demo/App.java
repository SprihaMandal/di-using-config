package com.pworks.demo;

import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) throws Exception {

		try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("config.xml")) {
			Coffee order1 = context.getBean("order1", Coffee.class);
//		Coffee order2 = context.getBean("order2", Coffee.class);

			order1.prepare();
//		order2.prepare();
			order1.getDiscount();
			order1.getBooks();
			order1.getCompany();
			System.out.println(order1.getFoundedOn());
		}
	}
}
