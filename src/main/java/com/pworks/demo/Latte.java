package com.pworks.demo;

public class Latte implements Coffee {

	private Discount discount;
	private BookService bookService;
	private String company;
	private int foundedOn;
	

	@Override
	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	@Override
	public int getFoundedOn() {
		return foundedOn;
	}

	public void setFoundedOn(int foundedOn) {
		this.foundedOn = foundedOn;
	}

	Latte() {

	}

//	Latte(Discount discount, BookService bookService) {
//		this.discount = discount;
//		this.bookService = bookService;
//	}

	@Override
	public void getName() {
		System.out.println("Latte");

	}

	@Override
	public void getPrice() {
		System.out.println("$3.4");

	}

	@Override
	public void prepare() {
		System.out.println(
				"Preparing Latte:\r\n" + "- Grinding beans\r\n" + "- Brewing espresso\r\n" + "- Adding steamed milk");

	}

	@Override
	public void getDiscount() {
		discount.getDiscount();
	}

	@Override
	public void getBooks() {
		if(bookService.bookAdded()) {
			System.out.println("Enjoy coffee with books!!");
		}else {
			System.out.println("Get books with coffee soon!!");
		}
		
	}
	
	public void setBookService(BookService bookService) {
		this.bookService =bookService;
	}

	public void setDiscount(Discount discount) {
		this.discount =discount;
	}
}
