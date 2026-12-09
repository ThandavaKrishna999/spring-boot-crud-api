package com.example.employeemanagement.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
@ConfigurationProperties(prefix = "app")
public class AppProperties {
    private String companyName;
    private String version;
    private  String supportEmail;
    public AppProperties() {
    }
    public String getCompanyName(){
        return companyName;
    }
    public String getVersion(){
        return version;
    }
    public String getSupportEmail(){
        return supportEmail;
    }
    public void setCompanyName(String companyName){
        this.companyName=companyName;

    }
    public void setVersion(String version){
        this.version=version;
    }
    public void setSupportEmail(String supportEmail){ this.supportEmail=supportEmail;}
}
