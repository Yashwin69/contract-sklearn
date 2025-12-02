package com.example.contractweb;

import com.example.contractweb.ml.MLClient;
import com.example.contractweb.model.Report;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class WebController {

    @Autowired
    private MLClient mlClient;

    private final ObjectMapper mapper = new ObjectMapper();

    @PostMapping("/analyze")
    public String analyze(@RequestBody String text) throws Exception {
        String json = mlClient.send(text);
        Report report = mapper.readValue(json, Report.class);
        return report.getFormattedReport();
    }
}
