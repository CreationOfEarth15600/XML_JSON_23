import org.w3c.dom.*;
import javax.xml.parsers.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            File xmlFile = new File("sonnet.xml");
            if (!xmlFile.exists()) {
                createXmlFile();
            }

            Document document = builder.parse(xmlFile);
            document.getDocumentElement().normalize();

            String firstName = getSafeTagValue(document, "firstName");
            String lastName = getSafeTagValue(document, "lastName");
            String title = getSafeTagValue(document, "title");

            if (firstName.isEmpty() || lastName.isEmpty() || title.isEmpty()) {
                System.err.println("Error: Could not find all required tags in XML");
                return;
            }

            String fileName = createValidFileName(firstName, lastName, title);

            writeLinesToFile(document, fileName);

            System.out.println("File created successfully: " + fileName);

        } catch (Exception e) {
            System.err.println("Error processing XML: " + e.getMessage());
        }
    }

    private static String getSafeTagValue(Document doc, String tagName) {
        try {
            NodeList nodeList = doc.getElementsByTagName(tagName);
            if (nodeList != null && nodeList.getLength() > 0) {
                Node node = nodeList.item(0);
                if (node != null) {
                    return node.getTextContent().trim();
                }
            }
            return "";
        } catch (Exception e) {
            return "";
        }
    }

    private static String createValidFileName(String firstName, String lastName, String title) {
        String safeFirstName = firstName.replaceAll("[^a-zA-Z0-9.-]", "_");
        String safeLastName = lastName.replaceAll("[^a-zA-Z0-9.-]", "_");
        String safeTitle = title.replaceAll("[^a-zA-Z0-9.-]", "_");

        return safeFirstName + "_" + safeLastName + "_" + safeTitle + ".txt";
    }

    private static void writeLinesToFile(Document doc, String fileName) {
        try (FileWriter writer = new FileWriter(fileName)) {
            NodeList lines = doc.getElementsByTagName("line");

            if (lines == null || lines.getLength() == 0) {
                return;
            }

            for (int i = 0; i < lines.getLength(); i++) {
                Node lineNode = lines.item(i);
                if (lineNode != null) {
                    String line = lineNode.getTextContent();
                    writer.write(line + "\n");
                }
            }

        } catch (IOException ignored) {

        }
    }

    private static void createXmlFile() {
        try (FileWriter writer = new FileWriter("sonnet.xml")) {
            String xmlContent = "<?xml version=\"1.0\"?>\n" +
                    "<sonnet type=\"Shakespearean\">\n" +
                    "<author>\n" +
                    "<lastName>Shakespeare</lastName>\n" +
                    "<firstName>William</firstName>\n" +
                    "<nationality>British</nationality>\n" +
                    "<yearOfBirth>1564</yearOfBirth>\n" +
                    "<yearOfDeath>1616</yearOfDeath>\n" +
                    "</author>\n" +
                    "<title>Sonnet_130</title>\n" +
                    "<lines>\n" +
                    "<line>My mistress' eyes are nothing like the sun,</line>\n" +
                    "<line>Coral is far more red than her lips red.</line>\n" +
                    "<line>If snow be white, why then her breasts are dun,</line>\n" +
                    "<line>If hairs be wires, black wires grow on her head.</line>\n" +
                    "<line>I have seen roses damasked, red and white,</line>\n" +
                    "<line>But no such roses see I in her cheeks.</line>\n" +
                    "<line>And in some perfumes is there more delight</line>\n" +
                    "<line>Than in the breath that from my mistress reeks.</line>\n" +
                    "<line>I love to hear her speak, yet well I know</line>\n" +
                    "<line>That music hath a far more pleasing sound.</line>\n" +
                    "<line>I grant I never saw a goddess go,</line>\n" +
                    "<line>My mistress when she walks, treads on the ground.</line>\n" +
                    "<line>And yet, by Heaven, I think my love as rare</line>\n" +
                    "<line>As any she belied with false compare.</line>\n" +
                    "</lines>\n" +
                    "</sonnet>";

            writer.write(xmlContent);

        } catch (IOException ignored) {
        }
    }
}