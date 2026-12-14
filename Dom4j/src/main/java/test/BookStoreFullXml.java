package test;

import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;
import th.ac.ku.eng.kps.cpe.lab1.model.BookStore;

public class BookStoreFullXml {

	public static void main(String[] args) throws Exception {
		List<BookStore> bookList = new ArrayList<>();

		// เล่มที่ 1
		BookStore b1 = new BookStore();
		b1.setIsbn("0123456001");
		b1.setTitle("Java For Dummies");
		b1.setAuthor("Tan Ah Teck");
		b1.setCatagory("Programming");
		b1.setYear(2009);
		b1.setEdition((byte) 7);
		b1.setPrice(19.99);
		bookList.add(b1);

		// เล่มที่ 2 (ไม่มี edition)
		BookStore b2 = new BookStore();
		b2.setIsbn("0123456002");
		b2.setTitle("More Java For Dummies");
		b2.setAuthor("Tan Ah Teck");
		b2.setCatagory("Programming");
		b2.setYear(2008);
		b2.setPrice(25.99);
		bookList.add(b2);

		// เล่มที่ 3 (มี author 3 คน, category 2 หมวด, และมี language)
		BookStore b3 = new BookStore();
		b3.setIsbn("0123456010");
		b3.setTitle("The Complete Guide to Fishing");
		b3.setAuthor("Bill Jones");
		b3.setAuthor("James Cook");
		b3.setAuthor("Mary Turing");
		b3.setCatagory("Fishing");
		b3.setCatagory("Leisure");
		b3.setLanguage("French");
		b3.setYear(2000);
		b3.setEdition((byte) 2);
		b3.setPrice(49.99);
		bookList.add(b3);

		// สร้างเอกสาร XML
		Document doc = DocumentFactory.getInstance().createDocument();
		doc.addComment(" bookstore.xml ");
		Element root = doc.addElement("bookstore");

		for (BookStore b : bookList) {
			Element book = root.addElement("book");
			book.addAttribute("ISBN", b.getIsbn());

			book.addElement("title").addText(b.getTitle());

			for (String author : b.getAuthors()) {
				book.addElement("author").addText(author);
			}

			for (String cat : b.getCategories()) {
				book.addElement("category").addText(cat);
			}

			if (b.getLanguage() != null) {
				book.addElement("language").addText(b.getLanguage());
			}

			if (b.getYear() != null) {
				book.addElement("year").addText(String.valueOf(b.getYear()));
			}

			if (b.getEdition() != null) {
				book.addElement("edition").addText(String.valueOf(b.getEdition()));
			}

			if (b.getPrice() != null) {
				book.addElement("price").addText(String.valueOf(b.getPrice()));
			}
		}

		// บันทึกลงไฟล์ bookstore.xml
		FileOutputStream fos = new FileOutputStream("bookstore.xml");
		OutputFormat format = OutputFormat.createPrettyPrint();
		XMLWriter writer = new XMLWriter(fos, format);
		writer.write(doc);
		writer.flush();
		writer.close();
		fos.close();

		System.out.println("สร้างไฟล์ bookstore.xml ครบทั้ง 3 เล่มสำเร็จ!");
	}
}