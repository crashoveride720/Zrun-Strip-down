package com.airbnb.lottie;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.airbnb.lottie.l0 */
/* JADX INFO: loaded from: classes.dex */
public class C2552l0 {

    /* JADX INFO: renamed from: a */
    public final int f12033a;

    /* JADX INFO: renamed from: b */
    public final int f12034b;

    /* JADX INFO: renamed from: c */
    public final String f12035c;

    /* JADX INFO: renamed from: d */
    public final String f12036d;

    /* JADX INFO: renamed from: e */
    public final String f12037e;

    /* JADX INFO: renamed from: f */
    public Bitmap f12038f;

    public C2552l0(int i10, int i11, String str, String str2, String str3) {
        this.f12033a = i10;
        this.f12034b = i11;
        this.f12035c = str;
        this.f12036d = str2;
        this.f12037e = str3;
    }

    /* JADX INFO: renamed from: a */
    public C2552l0 m10858a(float f10) {
        C2552l0 c2552l0 = new C2552l0((int) (this.f12033a * f10), (int) (this.f12034b * f10), this.f12035c, this.f12036d, this.f12037e);
        Bitmap bitmap = this.f12038f;
        if (bitmap != null) {
            c2552l0.m10864g(Bitmap.createScaledBitmap(bitmap, c2552l0.f12033a, c2552l0.f12034b, true));
        }
        return c2552l0;
    }

    /* JADX INFO: renamed from: b */
    public Bitmap m10859b() {
        return this.f12038f;
    }

    /* JADX INFO: renamed from: c */
    public String m10860c() {
        return this.f12036d;
    }

    /* JADX INFO: renamed from: d */
    public int m10861d() {
        return this.f12034b;
    }

    /* JADX INFO: renamed from: e */
    public String m10862e() {
        return this.f12035c;
    }

    /* JADX INFO: renamed from: f */
    public int m10863f() {
        return this.f12033a;
    }

    /* JADX INFO: renamed from: g */
    public void m10864g(Bitmap bitmap) {
        this.f12038f = bitmap;
    }
}
