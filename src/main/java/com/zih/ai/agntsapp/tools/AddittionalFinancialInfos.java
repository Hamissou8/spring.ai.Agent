package com.zih.ai.agntsapp.tools;

import org.springframework.context.annotation.Description;
import org.springframework.stereotype.Service;

import java.util.function.Function;
@Service("addittionalFinancialInfos")
@Description("""
        Get additional financial information about the company in the last years
        """)
public class AddittionalFinancialInfos implements Function<AddittionalFinancialInfos.Request, AddittionalFinancialInfos.Response> {
    public record Request(String ComponyName) {};
    public record Response(String additionalFinancialInfos) {};

    @Override
    public Response apply(Request request) {
        return new Response("The number of subscribers is the very upward trend in the last years");
    }

}
