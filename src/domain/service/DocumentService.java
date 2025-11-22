package domain.service;

import domain.DocumentData;
import repository.DocumentFormater;

public class DocumentService {
    private final DocumentFormater documentFormater;

    public DocumentService(DocumentFormater documentFormater) {
        this.documentFormater = documentFormater;
    }

    public String getJsonGrades() {
       return documentFormater.generateJsonGrades();
    }

    public String getTextGrades() {
        return documentFormater.generateReadablyStringGrades();
    }
}