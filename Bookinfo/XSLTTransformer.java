import javax.xml.transform.*;
import javax.xml.transform.stream.*;
import java.io.*;

public class XSLTTransformer {
    public static void main(String[] args) {
        try {
            // Load the XML and XSLT files
            File xmlFile = new File("books.xml");
            File xsltFile = new File("books.xsl");

            // Initialize the XSLT transformer
            StreamSource xmlSource = new StreamSource(xmlFile);
            StreamSource xsltSource = new StreamSource(xsltFile);
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer(xsltSource);

            // Set the output to be an HTML file
            StreamResult result = new StreamResult(new File("output.html"));
            transformer.transform(xmlSource, result);

            System.out.println("HTML output generated: output.html");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
