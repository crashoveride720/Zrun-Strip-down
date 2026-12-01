package com.baidu.platform.comapi.wnplatform.p223p.p225q.p226c;

import android.content.Context;
import android.util.DisplayMetrics;
import com.baidu.platform.comapi.wnplatform.p223p.p225q.C7866a;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.q.c.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7868a {

    /* JADX INFO: renamed from: a */
    private int f38307a = -1;

    /* JADX INFO: renamed from: b */
    private int f38308b = -1;

    /* JADX INFO: renamed from: c */
    private float f38309c = -1.0f;

    /* JADX INFO: renamed from: d */
    private int f38310d = -1;

    /* JADX INFO: renamed from: e */
    private int f38311e = -1;

    /* JADX INFO: renamed from: f */
    private int f38312f = -1;

    /* JADX INFO: renamed from: g */
    private double f38313g = -1.0d;

    /* JADX INFO: renamed from: a */
    public void m42399a(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i10 = displayMetrics.widthPixels;
        this.f38307a = i10;
        int i11 = displayMetrics.heightPixels;
        this.f38308b = i11;
        this.f38309c = displayMetrics.density;
        this.f38310d = (int) displayMetrics.xdpi;
        this.f38311e = (int) displayMetrics.ydpi;
        double dSqrt = Math.sqrt((i11 * i11) + (i10 * i10));
        double d10 = displayMetrics.widthPixels / displayMetrics.xdpi;
        double d11 = displayMetrics.heightPixels / displayMetrics.ydpi;
        int iCeil = (int) Math.ceil(dSqrt / Math.sqrt((d10 * d10) + (d11 * d11)));
        this.f38312f = iCeil;
        if (iCeil < 240) {
            this.f38312f = displayMetrics.densityDpi;
        }
        if (this.f38312f == 0) {
            this.f38312f = 160;
        }
        this.f38313g = ((double) this.f38312f) / 240.0d;
    }

    /* JADX INFO: renamed from: b */
    public int m42400b() {
        if (this.f38308b == -1) {
            m42399a(C7866a.m42391a());
        }
        return this.f38308b;
    }

    /* JADX INFO: renamed from: c */
    public int m42401c() {
        if (this.f38307a == -1) {
            m42399a(C7866a.m42391a());
        }
        return this.f38307a;
    }

    /* JADX INFO: renamed from: a */
    public float m42398a() {
        if (this.f38309c == -1.0f) {
            m42399a(C7866a.m42391a());
        }
        return this.f38309c;
    }
}
