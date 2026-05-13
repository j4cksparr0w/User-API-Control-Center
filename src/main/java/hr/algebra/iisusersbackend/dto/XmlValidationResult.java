package hr.algebra.iisusersbackend.dto;

import java.util.List;

public class XmlValidationResult {

    private boolean valid;
    private String filePath;
    private List<String> messages;

    public XmlValidationResult() {
    }

    public XmlValidationResult(boolean valid, String filePath, List<String> messages) {
        this.valid = valid;
        this.filePath = filePath;
        this.messages = messages;
    }

    public boolean isValid() {
        return valid;
    }

    public String getFilePath() {
        return filePath;
    }

    public List<String> getMessages() {
        return messages;
    }
}