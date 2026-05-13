package hr.algebra.iisusersbackend.service;

import hr.algebra.iisusersbackend.dto.UserSearchResult;
import hr.algebra.iisusersbackend.model.AppUser;
import hr.algebra.iisusersbackend.repository.AppUserRepository;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserXmlSearchService {

    private final AppUserRepository repository;

    public UserXmlSearchService(AppUserRepository repository) {
        this.repository = repository;
    }

    public String generateUsersXmlFile() {
        try {
            List<AppUser> users = repository.findAll();

            File directory = new File("data");
            if (!directory.exists()) {
                directory.mkdirs();
            }

            File file = new File("data/users.xml");

            DocumentBuilderFactory documentFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = documentFactory.newDocumentBuilder();
            Document document = documentBuilder.newDocument();

            Node root = document.createElement("users");
            document.appendChild(root);

            for (AppUser user : users) {
                Node userNode = document.createElement("user");
                root.appendChild(userNode);

                appendElement(document, userNode, "id", String.valueOf(user.getId()));
                appendElement(document, userNode, "firstName", user.getFirstName());
                appendElement(document, userNode, "lastName", user.getLastName());
                appendElement(document, userNode, "email", user.getEmail());
                appendElement(document, userNode, "username", user.getUsername());
                appendElement(document, userNode, "role", user.getRole());
            }

            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");

            DOMSource source = new DOMSource(document);
            StreamResult result = new StreamResult(file);

            transformer.transform(source, result);

            return file.getAbsolutePath();
        } catch (Exception ex) {
            throw new RuntimeException("Could not generate users XML file");
        }
    }

    public List<UserSearchResult> searchUsersByTerm(String term) {
        generateUsersXmlFile();

        List<UserSearchResult> results = new ArrayList<>();

        try {
            File file = new File("data/users.xml");

            DocumentBuilderFactory documentFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = documentFactory.newDocumentBuilder();
            Document document = documentBuilder.parse(file);

            XPath xpath = XPathFactory.newInstance().newXPath();

            String expression = String.format(
                    "//user[contains(translate(firstName, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '%s') " +
                            "or contains(translate(lastName, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '%s') " +
                            "or contains(translate(email, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '%s') " +
                            "or contains(translate(username, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '%s') " +
                            "or contains(translate(role, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '%s')]",
                    term.toLowerCase(),
                    term.toLowerCase(),
                    term.toLowerCase(),
                    term.toLowerCase(),
                    term.toLowerCase()
            );

            NodeList nodes = (NodeList) xpath.evaluate(expression, document, XPathConstants.NODESET);

            for (int i = 0; i < nodes.getLength(); i++) {
                Node userNode = nodes.item(i);

                results.add(new UserSearchResult(
                        Long.parseLong(getText(userNode, "id")),
                        getText(userNode, "firstName"),
                        getText(userNode, "lastName"),
                        getText(userNode, "email"),
                        getText(userNode, "username"),
                        getText(userNode, "role")
                ));
            }
        } catch (Exception ex) {
            throw new RuntimeException("Could not search users XML file");
        }

        return results;
    }

    private void appendElement(Document document, Node parent, String name, String value) {
        Node node = document.createElement(name);
        node.setTextContent(value);
        parent.appendChild(node);
    }

    private String getText(Node node, String elementName) {
        return ((org.w3c.dom.Element) node).getElementsByTagName(elementName).item(0).getTextContent();
    }
}