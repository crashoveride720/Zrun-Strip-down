package com.baidu.platform.comapi.util.p181a;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.baidu.p233vi.VIContext;

/* JADX INFO: renamed from: com.baidu.platform.comapi.util.a.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7687a {

    /* JADX INFO: renamed from: a */
    private int f37253a = -1;

    /* JADX INFO: renamed from: b */
    private int f37254b = -1;

    /* JADX INFO: renamed from: c */
    private float f37255c = -1.0f;

    /* JADX INFO: renamed from: d */
    private int f37256d = -1;

    /* JADX INFO: renamed from: e */
    private int f37257e = -1;

    /* JADX INFO: renamed from: f */
    private int f37258f = -1;

    /* JADX INFO: renamed from: g */
    private double f37259g = -1.0d;

    /* JADX INFO: renamed from: a */
    public void m40969a(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i10 = displayMetrics.widthPixels;
        this.f37253a = i10;
        int i11 = displayMetrics.heightPixels;
        this.f37254b = i11;
        if (i10 <= 0 || i11 <= 0) {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            this.f37253a = displayMetrics.widthPixels;
            this.f37254b = displayMetrics.heightPixels;
        }
        this.f37255c = displayMetrics.density;
        this.f37256d = (int) displayMetrics.xdpi;
        this.f37257e = (int) displayMetrics.ydpi;
        int i12 = displayMetrics.densityDpi;
        this.f37258f = i12;
        if (i12 < 240) {
            this.f37258f = i12;
        }
        if (this.f37258f == 0) {
            this.f37258f = 160;
        }
        this.f37259g = ((double) this.f37258f) / 240.0d;
    }

    /* JADX INFO: renamed from: b */
    public int m40970b() {
        if (this.f37258f == -1) {
            m40969a(VIContext.getContext());
        }
        return this.f37258f;
    }

    /* JADX INFO: renamed from: c */
    public int m40971c() {
        if (this.f37254b == -1) {
            m40969a(VIContext.getContext());
        }
        return this.f37254b;
    }

    /* JADX INFO: renamed from: d */
    public int m40972d() {
        if (this.f37253a == -1) {
            m40969a(VIContext.getContext());
        }
        return this.f37253a;
    }

    /* JADX INFO: renamed from: a */
    public float m40968a() {
        if (this.f37255c == -1.0f) {
            m40969a(VIContext.getContext());
        }
        return this.f37255c;
    }
}
