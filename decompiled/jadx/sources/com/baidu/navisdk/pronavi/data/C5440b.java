package com.baidu.navisdk.pronavi.data;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5440b {

    /* JADX INFO: renamed from: a */
    private String f26503a = "";

    /* JADX INFO: renamed from: b */
    private String f26504b = "";

    /* JADX INFO: renamed from: c */
    private String f26505c = "";

    /* JADX INFO: renamed from: d */
    private int f26506d;

    /* JADX INFO: renamed from: a */
    public final void m26240a(String str) {
        str.getClass();
        this.f26505c = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m26242b(String str) {
        str.getClass();
        this.f26503a = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m26244c(String str) {
        str.getClass();
        this.f26504b = str;
    }

    /* JADX INFO: renamed from: d */
    public final int m26245d() {
        return this.f26506d;
    }

    /* JADX INFO: renamed from: e */
    public final void m26246e() {
        this.f26503a = "";
        this.f26504b = "";
        this.f26505c = "";
        this.f26506d = 0;
    }

    public String toString() {
        return "DestinationShowModel{remainDistS='" + this.f26503a + "', remainTimeS='" + this.f26504b + "', arriveTimeS='" + this.f26505c + "', trafficLight=" + this.f26506d + '}';
    }

    /* JADX INFO: renamed from: a */
    public final String m26238a() {
        return this.f26505c;
    }

    /* JADX INFO: renamed from: b */
    public final String m26241b() {
        return this.f26503a;
    }

    /* JADX INFO: renamed from: c */
    public final String m26243c() {
        return this.f26504b;
    }

    /* JADX INFO: renamed from: a */
    public final void m26239a(int i10) {
        this.f26506d = i10;
    }
}
