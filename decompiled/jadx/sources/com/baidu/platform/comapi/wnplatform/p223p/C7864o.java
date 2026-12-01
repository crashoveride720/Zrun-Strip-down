package com.baidu.platform.comapi.wnplatform.p223p;

import com.baidu.mapapi.map.MapLanguage;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.o */
/* JADX INFO: loaded from: classes3.dex */
public class C7864o {

    /* JADX INFO: renamed from: a */
    private static C7864o f38284a;

    /* JADX INFO: renamed from: b */
    private int f38285b;

    /* JADX INFO: renamed from: c */
    private int f38286c;

    /* JADX INFO: renamed from: d */
    private String f38287d;

    /* JADX INFO: renamed from: e */
    private String f38288e;

    private C7864o() {
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C7864o m42364b() {
        try {
            if (f38284a == null) {
                f38284a = new C7864o();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f38284a;
    }

    /* JADX INFO: renamed from: a */
    public void m42366a(int i10, int i11, MapLanguage mapLanguage) {
        if (i10 == 0 && i11 == 0) {
            return;
        }
        if (mapLanguage == null) {
            mapLanguage = MapLanguage.CHINESE;
        }
        this.f38285b = i10;
        this.f38286c = i11;
        StringBuffer stringBuffer = new StringBuffer();
        C7856g.m42322a(i11, mapLanguage, stringBuffer);
        this.f38288e = stringBuffer.toString();
        this.f38287d = C7856g.m42320a(i10, mapLanguage);
    }

    /* JADX INFO: renamed from: c */
    public String m42367c() {
        return this.f38288e;
    }

    /* JADX INFO: renamed from: d */
    public String m42368d() {
        return this.f38287d;
    }

    /* JADX INFO: renamed from: a */
    public void m42365a() {
        this.f38288e = "";
        this.f38287d = "";
    }
}
