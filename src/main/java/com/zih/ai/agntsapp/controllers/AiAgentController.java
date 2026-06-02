package com.zih.ai.agntsapp.controllers;


import com.zih.ai.agntsapp.Agents.FinancialAnalysisAgent;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
public class AiAgentController {

    private FinancialAnalysisAgent financialAnalysisAgent;

    public AiAgentController(FinancialAnalysisAgent financialAnalysisAgent) {
        this.financialAnalysisAgent = financialAnalysisAgent;
    }

    @GetMapping(value = "/financialAnalysis", produces = MediaType.TEXT_MARKDOWN_VALUE )
    public String askAgent(@RequestParam String company){
        return financialAnalysisAgent.finacialAnalysisReport(company);

    }
}
