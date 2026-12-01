package com.baidu.p055ar;

import android.text.TextUtils;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: com.baidu.ar.ez */
/* JADX INFO: loaded from: classes.dex */
class C3117ez {

    /* JADX INFO: renamed from: rA */
    private Charset f14842rA = StandardCharsets.UTF_8;

    /* JADX INFO: renamed from: sf */
    private String f14843sf;

    /* JADX INFO: renamed from: sg */
    private StringBuilder f14844sg;

    /* JADX INFO: renamed from: a */
    public void m13688a(Charset charset) {
        this.f14842rA = charset;
    }

    /* JADX INFO: renamed from: aG */
    public void m13689aG(String str) {
        this.f14843sf = str;
    }

    /* JADX INFO: renamed from: dO */
    public URL m13690dO() {
        String str = this.f14843sf;
        if (str == null) {
            str = "";
        }
        StringBuilder sb2 = this.f14844sg;
        if (sb2 != null && sb2.length() > 0) {
            str = str + (str.contains("?") ? "&" : "?") + this.f14844sg.toString();
        }
        return new URL(str);
    }

    /* JADX INFO: renamed from: m */
    public void m13691m(String str, String str2) {
        if (str2 == null || TextUtils.isEmpty(str)) {
            return;
        }
        StringBuilder sb2 = this.f14844sg;
        if (sb2 == null) {
            this.f14844sg = new StringBuilder();
        } else if (sb2.length() > 0) {
            this.f14844sg.append("&");
        }
        this.f14844sg.append(C3112eu.m13679a(str, this.f14842rA));
        this.f14844sg.append("=");
        this.f14844sg.append(C3112eu.m13679a(str2, this.f14842rA));
    }
}
