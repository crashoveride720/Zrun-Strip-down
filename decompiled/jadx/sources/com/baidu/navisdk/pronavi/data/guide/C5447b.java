package com.baidu.navisdk.pronavi.data.guide;

import com.baidu.navisdk.embed.C4662R;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.guide.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5447b {

    /* JADX INFO: renamed from: a */
    private String f26544a = "";

    /* JADX INFO: renamed from: b */
    private String f26545b = "";

    /* JADX INFO: renamed from: c */
    private int f26546c = C4662R.drawable.bnav_drawable_set_off;

    /* JADX INFO: renamed from: a */
    public final void m26295a() {
        this.f26544a = "";
        this.f26545b = "";
    }

    /* JADX INFO: renamed from: b */
    public final void m26298b(String str) {
        str.getClass();
        this.f26544a = str;
    }

    /* JADX INFO: renamed from: c */
    public final int m26299c() {
        return this.f26546c;
    }

    /* JADX INFO: renamed from: d */
    public final String m26300d() {
        return this.f26544a;
    }

    public String toString() {
        return "RGFuzzyData(vdrFuzzyNextRoadName='" + this.f26544a + "', fuzzyNextRoadName='" + this.f26545b + "', turnIconId=" + this.f26546c + ')';
    }

    /* JADX INFO: renamed from: b */
    public final String m26297b() {
        return this.f26545b;
    }

    /* JADX INFO: renamed from: a */
    public final void m26296a(String str) {
        str.getClass();
        this.f26545b = str;
    }
}
