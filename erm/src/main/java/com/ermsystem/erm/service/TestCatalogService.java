package com.ermsystem.erm.service;

import com.ermsystem.erm.enums.TestCategory;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class TestCatalogService {
    public List<String> getTestsForCategory(TestCategory category) {
        // In production, pull from DB. Example static mapping (extend as needed).
        return switch (category) {
            case FBC -> List.of("FBC - Full Blood Count");
            case KIDNEY_FUNCTION -> List.of("Urea & Creatinine", "Electrolytes");
            case MALARIA_ADULT -> List.of("Malaria RDT", "Malaria Microscopy");
            case ANC_PACKAGE -> List.of("ANC Package - Basic");
            default -> List.of("Generic Lab Test");
        };
    }

    public List<TestCategory> listCategories() {
        return Arrays.stream(TestCategory.values()).collect(Collectors.toList());
    }
}
