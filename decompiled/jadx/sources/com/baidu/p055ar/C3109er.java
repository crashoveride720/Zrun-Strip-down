package com.baidu.p055ar;

import java.net.URL;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.ar.er */
/* JADX INFO: loaded from: classes.dex */
class C3109er {
    public String method;

    /* JADX INFO: renamed from: rS */
    public Charset f14823rS;

    /* JADX INFO: renamed from: rT */
    public C3110es f14824rT;

    /* JADX INFO: renamed from: rU */
    public Map<String, String> f14825rU;

    /* JADX INFO: renamed from: rV */
    public InterfaceC3113ev f14826rV;

    /* JADX INFO: renamed from: rW */
    private StringBuilder f14827rW = new StringBuilder();
    public URL url;

    /* JADX INFO: renamed from: aB */
    public void m13677aB(String str) {
        this.f14827rW.append(str + "\r\n");
    }

    /* JADX INFO: renamed from: dN */
    public String m13678dN() {
        return this.f14827rW.toString();
    }

    public boolean hasError() {
        return this.f14827rW.length() > 0;
    }
}
