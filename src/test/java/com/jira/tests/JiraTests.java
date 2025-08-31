package com.jira.tests;

import com.jira.api.BaseTest;
import com.jira.api.Issue;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class JiraTests extends BaseTest {

    @Test
    public void testCreateIssue() {
        Issue issue = new Issue("Bug in Login", "Login button not working", "Bug");

        String body = "{\n" +
                "  \"fields\": {\n" +
                "    \"project\": { \"key\": \"" + properties.getProperty("projectKey") + "\" },\n" +
                "    \"summary\": \"" + issue.getSummary() + "\",\n" +
                "    \"description\": \"" + issue.getDescription() + "\",\n" +
                "    \"issuetype\": { \"name\": \"" + issue.getIssueType() + "\" }\n" +
                "  }\n" +
                "}";

        Response response = given()
                .spec(requestSpec)
                .body(body)
                .when()
                .post("/rest/api/3/issue");

        Assert.assertEquals(response.getStatusCode(), 201);
        String issueKey = response.jsonPath().getString("key");
        System.out.println("Created Issue Key: " + issueKey);
    }
}
