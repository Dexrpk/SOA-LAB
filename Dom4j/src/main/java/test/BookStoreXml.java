package test;

import java.io.FileOutputStream;
import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;
import th.ac.ku.eng.kps.cpe.lab1.model.BookStore;

public class BookStoreXml {

	public static void main(String[] args) throws Exception {
		// 6.2 สร้าง object ของคลาส BookStore
		BookStore b = new BookStore();
		b.setIsbn("0123456001");
		b.setTitle("Java For Dummies");
		b.setAuthor("Tan Ah Teck");
		b.setCatagory("Programming");
		b.setYear(2009);
		b.setEdition((byte) 7);
		b.setPrice(19.99);

		// 6.3 แปลงข้อมูลจาก object เป็นเอกสาร XML
		Document doc = DocumentFactory.getInstance().createDocument();
		doc.addComment(" bookstore.xml ");
		
		Element root = doc.addElement("bookstore");
		Element book = root.addElement("book");
		book.addAttribute("ISBN", b.getIsbn());

		book.addElement("title").addText(b.getTitle());
		book.addElement("author").addText(b.getAuthors().get(0));
		book.addElement("category").addText(b.getCategories().get(0));
		book.addElement("year").addText(String.valueOf(b.getYear()));
		book.addElement("edition").addText(String.valueOf(b.getEdition()));
		book.addElement("price").addText(String.valueOf(b.getPrice()));

		// บันทึกลงไฟล์ bookstore.xml
		FileOutputStream fos = new FileOutputStream("bookstore.xml");
		OutputFormat format = OutputFormat.createPrettyPrint();
		XMLWriter writer = new XMLWriter(fos, format);
		writer.write(doc);
		writer.flush();
		writer.close();
		fos.close();

		System.out.println("สร้างไฟล์ bookstore.xml สำเร็จ!");
	}
}