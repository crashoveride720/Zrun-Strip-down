package com.baidu.navisdk.pronavi.data;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C5456l {

    /* JADX INFO: renamed from: c */
    private int f26593c;

    /* JADX INFO: renamed from: a */
    private String f26591a = "";

    /* JADX INFO: renamed from: b */
    private String f26592b = "";

    /* JADX INFO: renamed from: d */
    private String f26594d = "";

    /* JADX INFO: renamed from: a */
    public final void m26380a(String str) {
        str.getClass();
        this.f26591a = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m26382b(String str) {
        str.getClass();
        this.f26592b = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m26384c(String str) {
        str.getClass();
        this.f26594d = str;
    }

    /* JADX INFO: renamed from: d */
    public final int m26385d() {
        return this.f26593c;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m26386e() {
        return (TextUtils.isEmpty(this.f26592b) || TextUtils.isEmpty(this.f26591a)) ? false : true;
    }

    public String toString() {
        return "ViaPointShowMode{remainDistS='" + this.f26591a + "', remainTimeS='" + this.f26592b + "', trafficLight=" + this.f26593c + ", title='" + this.f26594d + "'}";
    }

    /* JADX INFO: renamed from: a */
    public final String m26378a() {
        return this.f26591a;
    }

    /* JADX INFO: renamed from: b */
    public final String m26381b() {
        return this.f26592b;
    }

    /* JADX INFO: renamed from: c */
    public final String m26383c() {
        return this.f26594d;
    }

    /* JADX INFO: renamed from: a */
    public final void m26379a(int i10) {
        this.f26593c = i10;
    }
}
