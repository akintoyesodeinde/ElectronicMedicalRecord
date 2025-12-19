package com.ermsystem.erm.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class SoapTemplateService {

    public Map<String,String> getTemplates() {
        Map<String,String> t = new HashMap<>();
        t.put("admission",
                "{ \"S\": \"Subjective (presenting complaint)\", \"O\": \"Objective (vitals/observations)\", \"A\": \"Assessment (diagnosis)\", \"P\": \"Plan (investigations/treatment)\" }");
        t.put("progress",
                "{ \"S\": \"Current status and problems\", \"O\": \"Current vitals/exam\", \"A\": \"Response to treatment\", \"P\": \"Next steps\" }");
        t.put("discharge",
                "{ \"HOSPITAL_SUMMARY\": \"Final diagnoses, hospital course, procedures\", \"MEDS_ON_DISCHARGE\": \"Medication list at discharge\", \"FOLLOWUP\": \"Follow up instructions\" }");
        t.put("visit",
                "{ \"S\": \"Subjective (presenting complaint)\", \"O\": \"Objective (vitals/observations)\", \"A\": \"Assessment (diagnosis)\", \"P\": \"Plan (investigations/treatment)\" }");
        return t;
    }
}
