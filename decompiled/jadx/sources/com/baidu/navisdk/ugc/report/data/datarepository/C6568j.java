package com.baidu.navisdk.ugc.report.data.datarepository;

import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.data.datarepository.j */
/* JADX INFO: loaded from: classes2.dex */
public class C6568j {

    /* JADX INFO: renamed from: a */
    private int f30906a;

    /* JADX INFO: renamed from: b */
    private String f30907b = null;

    /* JADX INFO: renamed from: c */
    private String[] f30908c;

    /* JADX INFO: renamed from: a */
    public String m32815a(int i10) {
        String[] strArr = this.f30908c;
        if (strArr == null || i10 < 0 || i10 >= strArr.length) {
            return null;
        }
        return strArr[i10];
    }

    /* JADX INFO: renamed from: b */
    public int m32818b() {
        return this.f30906a;
    }

    /* JADX INFO: renamed from: c */
    public int m32820c() {
        String[] strArr = this.f30908c;
        if (strArr == null) {
            return 0;
        }
        return strArr.length;
    }

    /* JADX INFO: renamed from: d */
    public boolean m32821d() {
        String[] strArr = this.f30908c;
        return strArr == null || strArr.length <= 0;
    }

    public String toString() {
        return "UgcSugResponseData{requestIndex=" + this.f30906a + ", originalWord='" + this.f30907b + "', tags=" + Arrays.toString(this.f30908c) + '}';
    }

    /* JADX INFO: renamed from: b */
    public void m32819b(int i10) {
        this.f30906a = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m32816a(String str) {
        this.f30907b = str;
    }

    /* JADX INFO: renamed from: a */
    public void m32817a(String[] strArr) {
        this.f30908c = strArr;
    }

    /* JADX INFO: renamed from: a */
    public String m32814a() {
        return this.f30907b;
    }
}
