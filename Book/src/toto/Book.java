package toto;

import java.util.Arrays;



public class Book {
	private String title;
	private Author[] authors = new Author[5];
	private int numofAuthors = 0;
	private int pages;
	private double price;
	private int qtyInStock = 0;
	public Book(String title, Author author, int pages, double price, int qtyInStock ){
		this.title = title;
		this.pages = pages;
		this.price = price;
		this.qtyInStock = qtyInStock;
	}
	public void addAuthor (Author author){
		if (numofAuthors < 5){
			authors[numofAuthors] = author;
			numofAuthors++;
		}else{
			System.out.println("not ");
		}
	}
	public void printAuthors(){
		for(int i = 0; i < numofAuthors; i++){
			System.out.println(authors[i]);
		}
	}

}
