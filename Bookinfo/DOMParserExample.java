import org.w3c.dom.*;
import javax.xml.parsers.*;
import java.io.*;

public class DOMParserExample {
    public static void main(String[] args) {
        try {
            File file = new File("books.xml");
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(file);
            doc.getDocumentElement().normalize();

            NodeList nList = doc.getElementsByTagName("book");

            for (int i = 0; i < nList.getLength(); i++) {
                Node nNode = nList.item(i);
                if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;
                    System.out.println("Title: " + eElement.getElementsByTagName("title").item(0).getTextContent());
                    System.out.println("Author: " + eElement.getElementsByTagName("author").item(0).getTextContent());
                    System.out.println("ISBN: " + eElement.getElementsByTagName("isbn").item(0).getTextContent());
                    System.out.println("Publisher: " + eElement.getElementsByTagName("publisher").item(0).getTextContent());
                    System.out.println("Edition: " + eElement.getElementsByTagName("edition").item(0).getTextContent());
                    System.out.println("Price: " + eElement.getElementsByTagName("price").item(0).getTextContent());
                    System.out.println();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
