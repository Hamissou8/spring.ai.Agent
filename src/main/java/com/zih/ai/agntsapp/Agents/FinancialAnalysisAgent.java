package com.zih.ai.agntsapp.Agents;

import com.zih.ai.agntsapp.annotation.AiAgent;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@AiAgent
public class FinancialAnalysisAgent {
    private ChatClient chatClient;
    String systemPrompt = """
            you will be asked to generate financial report about a given company using actual financial data
            your report should include information about the company (name, country, domain, founded year)
            your report  should include a concise conclusion about the financial analysis
      """;

    String [] tools = new String[] {"countryIdentityInfo", "financialDataTool", "addittionalFinancialInfos"};

    public FinancialAnalysisAgent(ChatClient.Builder chatClient) {
        this.chatClient = chatClient
                .defaultSystem(systemPrompt)
                .defaultToolNames(tools)
                .build();
    }

    public String finacialAnalysisReport(String companyName) {
        return chatClient.prompt()
                .user("Compony Name: "+companyName)
                .call().content();
    }


}
