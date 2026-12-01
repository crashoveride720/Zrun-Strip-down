package com.baidu.p055ar;

import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.baidu.ar.em */
/* JADX INFO: loaded from: classes.dex */
class C3104em implements InterfaceC3113ev {

    /* JADX INFO: renamed from: rA */
    private Charset f14801rA;

    /* JADX INFO: renamed from: rB */
    private StringBuilder f14802rB = new StringBuilder();

    @Override // com.baidu.p055ar.InterfaceC3113ev
    /* JADX INFO: renamed from: a */
    public void mo13663a(Charset charset) {
        this.f14801rA = charset;
    }

    @Override // com.baidu.p055ar.InterfaceC3113ev
    /* JADX INFO: renamed from: dI */
    public InputStream[] mo13664dI() {
        return this.f14802rB.length() > 0 ? new InputStream[]{new ByteArrayInputStream(this.f14802rB.toString().getBytes(this.f14801rA))} : new InputStream[0];
    }

    @Override // com.baidu.p055ar.InterfaceC3113ev
    public String getContentType() {
        return "application/x-www-form-urlencoded";
    }

    @Override // com.baidu.p055ar.InterfaceC3113ev
    public int getSize() {
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public void m13665j(String str, String str2) {
        if (TextUtils.isEmpty(str) || str2 == null) {
            return;
        }
        if (this.f14802rB.length() > 0) {
            this.f14802rB.append("&");
        }
        StringBuilder sb2 = this.f14802rB;
        sb2.append(C3112eu.m13679a(str, this.f14801rA));
        sb2.append("=");
        sb2.append(C3112eu.m13679a(str2, this.f14801rA));
    }
}
