package hr.algebra.iisusersbackend.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
public class UserImportValidationService {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public List<String> validateJson(String json) {
        List<String> errors = new ArrayList<>();

        try {
            JsonNode jsonNode = objectMapper.readTree(json);

            JsonSchemaFactory factory = JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V7);
            JsonSchema schema = factory.getSchema(new ClassPathResource("schemas/user-schema.json").getInputStream());

            Set<ValidationMessage> validationMessages = schema.validate(jsonNode);

            validationMessages.forEach(message -> errors.add(message.getMessage()));
        } catch (Exception ex) {
            errors.add("JSON validation error: " + ex.getMessage());
        }

        return errors;
    }

    public List<String> validateXml(String xml) {
        List<String> errors = new ArrayList<>();

        try {
            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = factory.newSchema(new StreamSource(new ClassPathResource("schemas/user.xsd").getInputStream()));

            Validator validator = schema.newValidator();
            validator.validate(new StreamSource(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8))));
        } catch (SAXException ex) {
            errors.add("XML validation error: " + ex.getMessage());
        } catch (Exception ex) {
            errors.add("XML processing error: " + ex.getMessage());
        }

        return errors;
    }
}