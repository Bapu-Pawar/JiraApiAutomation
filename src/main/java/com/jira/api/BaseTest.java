package com.jira.api;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class BaseTest {
    protected static RequestSpecification requestSpec;
    protected static Properties properties = new Properties();

    static {
        try {
            FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }

        requestSpec = new RequestSpecBuilder()
                .setBaseUri(properties.getProperty("baseURI"))
                .setContentType(ContentType.JSON)
                .setAuth(io.restassured.RestAssured.preemptive()
                        .basic(properties.getProperty("username"), properties.getProperty("apiToken")))
                .log(LogDetail.ALL)
                .build();
    }
}
