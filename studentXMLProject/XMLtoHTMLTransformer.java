import javax.xml.transform.*;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import java.io.File;

public class XMLtoHTMLTransformer {
    public static void main(String[] args) {
        try {
            // Load the XML and XSL files
            File xmlFile = new File("students.xml");
            File xslFile = new File("students.xsl");

            // Create Transformer
            TransformerFactory factory = TransformerFactory.newInstance();
            Source xslt = new StreamSource(xslFile);
            Transformer transformer = factory.newTransformer(xslt);

            // Input XML
            Source xml = new StreamSource(xmlFile);

            // Output HTML file
            StreamResult output = new StreamResult(new File("students.html"));

            // Perform Transformation
            transformer.transform(xml, output);

            System.out.println("students.html generated successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
