package th.ac.ku.eng.kps.cpe.lab1.model;

import java.util.ArrayList;
import java.util.List;

public class BookStore {
	private String isbn;
	private String title;
	private List<String> authors = new ArrayList<>();
	private List<String> categories = new ArrayList<>();
	private String language;
	private Integer year;
	private Byte edition;
	private Double price;

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public List<String> getAuthors() {
		return authors;
	}

	public void setAuthor(String author) {
		this.authors.add(author);
	}

	public List<String> getCategories() {
		return categories;
	}

	public void setCatagory(String catagory) {
		this.categories.add(catagory);
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public Integer getYear() {
		return year;
	}

	public void setYear(Integer year) {
		this.year = year;
	}

	public Byte getEdition() {
		return edition;
	}

	public void setEdition(Byte edition) {
		this.edition = edition;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}
}