package com.jira.api;

public class Issue {
    private String key;
    private String summary;
    private String description;
    private String issueType;

    public Issue() {}

    public Issue(String summary, String description, String issueType) {
        this.summary = summary;
        this.description = description;
        this.issueType = issueType;
    }

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getIssueType() { return issueType; }
    public void setIssueType(String issueType) { this.issueType = issueType; }
}
