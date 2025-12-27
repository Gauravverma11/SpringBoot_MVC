package com.company.library.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class book {
	
	@Id
	private int bookId;
	private String bookName;
	private String author;
	private String price;
	
	
	public int getBookid() {
		return bookId;
	}
	public void setBookid(int bookId) {
		this.bookId = bookId;
	}
	public String getBookname() {
		return bookName;
	}
	public void setBookname(String bookName) {
		this.bookName = bookName;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public String getPrice() {
		return price;
	}
	public void setPrice(String price) {
		this.price = price;
	}
	
	
}
