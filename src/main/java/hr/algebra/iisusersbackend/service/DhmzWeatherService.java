package hr.algebra.iisusersbackend.service;

import hr.algebra.iisusersbackend.dto.DhmzWeatherItem;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class DhmzWeatherService {

    private static final String DHMZ_URL = "https://vrijeme.hr/hrvatska_n.xml";

    public List<DhmzWeatherItem> findTemperatures(String cityTerm) {
        List<DhmzWeatherItem> results = new ArrayList<>();

        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(URI.create(DHMZ_URL).toURL().openStream());

            NodeList cityNodes = document.getElementsByTagName("Grad");
            String term = cityTerm.toLowerCase(Locale.ROOT);

            for (int i = 0; i < cityNodes.getLength(); i++) {
                Element cityElement = (Element) cityNodes.item(i);
                String cityName = getText(cityElement, "GradIme");
                String temperature = getText(cityElement, "Temp");

                if (cityName.toLowerCase(Locale.ROOT).contains(term)) {
                    results.add(new DhmzWeatherItem(cityName, temperature));
                }
            }
        } catch (Exception ex) {
            throw new RuntimeException("Could not read DHMZ XML data");
        }

        return results;
    }

    private String getText(Element element, String tagName) {
        NodeList nodes = element.getElementsByTagName(tagName);

        if (nodes.getLength() == 0) {
            return "";
        }

        return nodes.item(0).getTextContent().trim();
    }
}