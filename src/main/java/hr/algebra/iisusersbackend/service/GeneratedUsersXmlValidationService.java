package hr.algebra.iisusersbackend.service;

import hr.algebra.iisusersbackend.dto.XmlValidationResult;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service
public class GeneratedUsersXmlValidationService {

    private final UserXmlSearchService userXmlSearchService;

    public GeneratedUsersXmlValidationService(UserXmlSearchService userXmlSearchService) {
        this.userXmlSearchService = userXmlSearchService;
    }

    public XmlValidationResult validateGeneratedUsersXml() {
        String filePath = userXmlSearchService.generateUsersXmlFile();
        List<String> messages = new ArrayList<>();

        try {
            File xmlFile = new File(filePath);

            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = factory.newSchema(new StreamSource(new ClassPathResource("schemas/users-generated.xsd").getInputStream()));

            Validator validator = schema.newValidator();
            validator.validate(new StreamSource(xmlFile));

            messages.add("XML file is valid");

            return new XmlValidationResult(true, filePath, messages);
        } catch (SAXException ex) {
            messages.add("XML validation error: " + ex.getMessage());
            return new XmlValidationResult(false, filePath, messages);
        } catch (Exception ex) {
            messages.add("XML processing error: " + ex.getMessage());
            return new XmlValidationResult(false, filePath, messages);
        }
    }
}