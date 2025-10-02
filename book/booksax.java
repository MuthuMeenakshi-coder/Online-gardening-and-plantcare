import org.xml.sax.*;
import org.xml.sax.helpers.*;

import java.io.*;

public class SAXParserExample extends DefaultHandler {
    private boolean isTitle = false;
    private boolean isPrice = false;
    
    public static void main(String[] args) throws Exception {
        SAXParserFactory factory = SAXParserFactory.newInstance();
        SAXParser saxParser = factory.newSAXParser();
        
        SAXParserExample handler = new SAXParserExample();
        saxParser.parse(new File("books.xml"), handler);
    }

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        if (qName.equalsIgnoreCase("title")) {
            isTitle = true;
        } else if (qName.equalsIgnoreCase("price")) {
            isPrice = true;
        }
    }

    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        String value = new String(ch, start, length).trim();
        
        if (isTitle) {
            System.out.println("Title: " + value);
            isTitle = false;
        } else if (isPrice) {
            System.out.println("Price: " + value);
            isPrice = false;
        }
    }
}
