import org.xml.sax.*;
import org.xml.sax.helpers.*;

import javax.xml.parsers.*;
import java.io.*;

public class SAXParserExample extends DefaultHandler {

    // Variable to store the current element being processed
    private String currentElement = "";

    public static void main(String[] args) {
        try {
            // Create SAXParserFactory and SAXParser
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser saxParser = factory.newSAXParser();

            // Create an instance of this handler
            SAXParserExample handler = new SAXParserExample();

            // Parse the XML file with the handler
            saxParser.parse("books.xml", handler);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Method to handle the start of elements
    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        currentElement = qName;  // Set current element to be processed

        if (qName.equalsIgnoreCase("book")) {
            System.out.println("Book Details:");
        }
    }

    // Method to handle character data inside elements
    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        String value = new String(ch, start, length).trim();  // Extract text from element

        if (!value.isEmpty()) {
            // Print the text content of the element depending on the current element
            if (currentElement.equalsIgnoreCase("title")) {
                System.out.println("Title: " + value);
            } else if (currentElement.equalsIgnoreCase("author")) {
                System.out.println("Author: " + value);
            } else if (currentElement.equalsIgnoreCase("isbn")) {
                System.out.println("ISBN: " + value);
            } else if (currentElement.equalsIgnoreCase("publisher")) {
                System.out.println("Publisher: " + value);
            } else if (currentElement.equalsIgnoreCase("edition")) {
                System.out.println("Edition: " + value);
            } else if (currentElement.equalsIgnoreCase("price")) {
                System.out.println("Price: " + value);
            }
        }
    }

    // Method to handle the end of elements
    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {
        if (qName.equalsIgnoreCase("book")) {
            System.out.println();  // Print a newline after each book entry
        }
    }
}
