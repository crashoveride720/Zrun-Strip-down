package com.watchchat.whatsapp.sdk.compat;

/* JADX INFO: loaded from: classes5.dex */
public final class SDKUserInfo {
    public final String accountId;
    public final String displayName;
    public final String phoneNumber;

    public SDKUserInfo(String str, String str2, String str3) {
        this.accountId = str;
        this.displayName = str2;
        this.phoneNumber = str3;
    }

    public String getJid() {
        return this.accountId;
    }

    public String getName() {
        return this.displayName;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }
}
