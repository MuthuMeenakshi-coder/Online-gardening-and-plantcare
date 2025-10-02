import org.w3c.dom.*;
import javax.xml.parsers.*;
import java.io.*;

public class DOMParserExample {
    public static void main(String[] args) throws Exception {
        File file = new File("books.xml");
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.parse(file);
        
        NodeList bookList = document.getElementsByTagName("book");
        
        for (int i = 0; i < bookList.getLength(); i++) {
            Node bookNode = bookList.item(i);
            if (bookNode.getNodeType() == Node.ELEMENT_NODE) {
                Element bookElement = (Element) bookNode;
                String title = bookElement.getElementsByTagName("title").item(0).getTextContent();
                String price = bookElement.getElementsByTagName("price").item(0).getTextContent();
                
                System.out.println("Title: " + title + ", Price: " + price);
            }
        }
    }
}
