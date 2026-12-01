package com.baidu.p055ar;

import android.text.TextUtils;
import com.baidu.mapapi.http.HttpClient;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.ar.ex */
/* JADX INFO: loaded from: classes.dex */
class C3115ex implements InterfaceC3113ev {

    /* JADX INFO: renamed from: rA */
    private Charset f14836rA;

    /* JADX INFO: renamed from: se */
    private int f14841se = 0;

    /* JADX INFO: renamed from: sb */
    private String f14838sb = C3106eo.MULTIPART_BOUNDARY;

    /* JADX INFO: renamed from: rB */
    private StringBuilder f14837rB = new StringBuilder();

    /* JADX INFO: renamed from: sd */
    private Map<String, byte[]> f14840sd = new HashMap();

    /* JADX INFO: renamed from: sc */
    private Map<String, String> f14839sc = new HashMap();

    /* JADX INFO: renamed from: a */
    private InputStream m13683a(String str, String str2, String str3, String str4, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        String str5 = String.format(HttpClient.FILE_TEMPLATE, C3112eu.m13679a(str2, this.f14836rA), C3112eu.m13679a(str3, this.f14836rA));
        sb2.append(str);
        sb2.append(HttpClient.ENDFLAG);
        sb2.append(this.f14838sb);
        sb2.append("\r\n");
        sb2.append(str5);
        sb2.append("\r\nContent-Type:");
        sb2.append(str4);
        sb2.append(";");
        if (z10) {
            sb2.append("charset=");
            sb2.append(this.f14836rA.name());
        }
        sb2.append("\r\n\r\n");
        return new ByteArrayInputStream(sb2.toString().getBytes(this.f14836rA));
    }

    /* JADX INFO: renamed from: aF */
    public void m13685aF(String str) {
        this.f14838sb = str;
    }

    @Override // com.baidu.p055ar.InterfaceC3113ev
    /* JADX INFO: renamed from: dI */
    public InputStream[] mo13664dI() {
        ArrayList arrayList = new ArrayList();
        if (this.f14837rB.length() > 0) {
            arrayList.add(new ByteArrayInputStream(this.f14837rB.toString().getBytes(this.f14836rA)));
        }
        String str = "";
        if (!this.f14839sc.isEmpty()) {
            String str2 = "";
            for (Map.Entry<String, String> entry : this.f14839sc.entrySet()) {
                arrayList.add(m13683a(str2, entry.getKey(), new File(entry.getValue()).getName(), C3112eu.m13681aD(entry.getValue()), false));
                arrayList.add(new FileInputStream(entry.getValue()));
                str2 = "\r\n";
            }
            str = str2;
        }
        C3115ex c3115ex = this;
        if (!c3115ex.f14840sd.isEmpty()) {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            int i10 = 1;
            String str3 = str;
            for (Map.Entry<String, byte[]> entry2 : c3115ex.f14840sd.entrySet()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strValueOf);
                int i11 = i10 + 1;
                sb2.append(i10);
                sb2.append(".jpg");
                C3115ex c3115ex2 = c3115ex;
                arrayList.add(c3115ex2.m13683a(str3, entry2.getKey(), sb2.toString(), "application/octet-stream", true));
                arrayList.add(new ByteArrayInputStream(entry2.getValue()));
                str3 = "\r\n";
                c3115ex = c3115ex2;
                i10 = i11;
            }
            str = str3;
        }
        C3115ex c3115ex3 = c3115ex;
        if (!c3115ex3.f14839sc.isEmpty() || !c3115ex3.f14840sd.isEmpty()) {
            arrayList.add(new ByteArrayInputStream((str + HttpClient.ENDFLAG + c3115ex3.f14838sb + "--\r\n").getBytes(c3115ex3.f14836rA)));
        }
        return (InputStream[]) arrayList.toArray(new InputStream[arrayList.size()]);
    }

    public String getBoundary() {
        return this.f14838sb;
    }

    @Override // com.baidu.p055ar.InterfaceC3113ev
    public String getContentType() {
        return "multipart/form-data;boundary=" + getBoundary();
    }

    @Override // com.baidu.p055ar.InterfaceC3113ev
    public int getSize() {
        return this.f14841se;
    }

    public boolean isEmpty() {
        return this.f14837rB.length() == 0 && this.f14840sd.isEmpty() && this.f14839sc.isEmpty();
    }

    /* JADX INFO: renamed from: k */
    public void m13686k(String str, String str2) {
        if (TextUtils.isEmpty(str) || str2 == null) {
            return;
        }
        StringBuilder sb2 = this.f14837rB;
        sb2.append(HttpClient.ENDFLAG);
        sb2.append(this.f14838sb);
        sb2.append("\r\n");
        StringBuilder sb3 = this.f14837rB;
        sb3.append("Content-Disposition: form-data; name=\"");
        sb3.append(C3112eu.m13679a(str, this.f14836rA));
        sb3.append("\"\r\n");
        this.f14837rB.append("\r\n");
        this.f14837rB.append(C3112eu.m13679a(str2, this.f14836rA));
        this.f14837rB.append("\r\n");
    }

    /* JADX INFO: renamed from: l */
    public void m13687l(String str, String str2) {
        File file = new File(str2);
        if (file.exists()) {
            this.f14841se = (int) (((long) this.f14841se) + file.length());
        }
        this.f14839sc.put(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m13684a(String str, byte[] bArr) {
        if (bArr != null) {
            this.f14841se += bArr.length;
        }
        this.f14840sd.put(str, bArr);
    }

    @Override // com.baidu.p055ar.InterfaceC3113ev
    /* JADX INFO: renamed from: a */
    public void mo13663a(Charset charset) {
        this.f14836rA = charset;
    }
}
