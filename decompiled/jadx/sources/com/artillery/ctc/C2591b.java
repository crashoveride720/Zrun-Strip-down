package com.artillery.ctc;

import com.baidu.navisdk.p159ui.widget.BNWebViewClient;

/* JADX INFO: renamed from: com.artillery.ctc.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2591b {

    /* JADX INFO: renamed from: a */
    public static final C2591b f12163a = new C2591b();

    /* JADX INFO: renamed from: a */
    public final String m10957a(String str) {
        str.getClass();
        return BNWebViewClient.URL_HTTPS_PREFIX + str + "-resource.services.ai.azure.com/api/projects/" + str + "/threads";
    }

    /* JADX INFO: renamed from: b */
    public final String m10958b(String str, String str2) {
        str.getClass();
        str2.getClass();
        return BNWebViewClient.URL_HTTPS_PREFIX + str2 + "-resource.services.ai.azure.com/api/projects/" + str2 + "/threads/" + str + "/messages";
    }

    /* JADX INFO: renamed from: c */
    public final String m10959c(String str) {
        str.getClass();
        return "https://login.microsoftonline.com/" + str + "/oauth2/token";
    }

    /* JADX INFO: renamed from: d */
    public final String m10960d(String str, String str2) {
        str.getClass();
        str2.getClass();
        return BNWebViewClient.URL_HTTPS_PREFIX + str2 + "-resource.services.ai.azure.com/api/projects/" + str2 + "/threads/" + str + "/runs";
    }

    /* JADX INFO: renamed from: e */
    public final String m10961e(String str) {
        str.getClass();
        StringBuilder sb2 = C2708i.f12386d.m11281a().m11278h() ? new StringBuilder("https://dev-gpt-aqdue3fzdtbnh9f0.eastus-01.azurewebsites.net/") : new StringBuilder("https://text2audio.azurewebsites.net/");
        sb2.append(str);
        return sb2.toString();
    }
}
