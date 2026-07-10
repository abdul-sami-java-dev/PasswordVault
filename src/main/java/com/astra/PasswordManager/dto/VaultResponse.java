package com.astra.PasswordManager.dto;

public class VaultResponse {

    private String siteName;
    private String siteUrl;
    private String sitePassword;

    public VaultResponse(String siteName, String siteUrl, String sitePassword) {
        this.siteName = siteName;
        this.siteUrl = siteUrl;
        this.sitePassword = sitePassword;
    }

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public String getSiteUrl() {
        return siteUrl;
    }

    public void setSiteUrl(String siteUrl) {
        this.siteUrl = siteUrl;
    }

    public String getSitePassword() {
        return sitePassword;
    }

    public void setSitePassword(String sitePassword) {
        this.sitePassword = sitePassword;
    }
}
