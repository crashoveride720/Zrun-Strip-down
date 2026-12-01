package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.mt */
/* JADX INFO: loaded from: classes4.dex */
public final class C9240mt {

    /* JADX INFO: renamed from: a */
    public long f52832a = -1;

    /* JADX INFO: renamed from: b */
    public long f52833b = -1;

    /* JADX INFO: renamed from: c */
    public long f52834c = -1;

    /* JADX INFO: renamed from: d */
    public long f52835d = -1;

    /* JADX INFO: renamed from: e */
    public long f52836e = -1;

    /* JADX INFO: renamed from: f */
    public long f52837f = -1;

    /* JADX INFO: renamed from: g */
    public long f52838g = -1;

    /* JADX INFO: renamed from: h */
    public long f52839h = -1;

    /* JADX INFO: renamed from: l */
    public static boolean m53118l(View view) {
        try {
            if (view.getClass().getName().contains("DebugGestureViewWrapper")) {
                view = ((ViewGroup) view).getChildAt(0);
            }
            Object objInvoke = view.getClass().getMethod("getAdConfiguration", null).invoke(view, null);
            Integer num = (Integer) objInvoke.getClass().getField("adType").get(objInvoke);
            num.intValue();
            String str = (String) objInvoke.getClass().getMethod("adTypeToString", Integer.TYPE).invoke(null, num);
            return str.contains("INTERSTITIAL") || str.contains("APP_OPEN") || str.contains("REWARDED");
        } catch (ReflectiveOperationException | SecurityException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: m */
    public static DisplayMetrics m53119m(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            defaultDisplay.getRealMetrics(displayMetrics);
            return displayMetrics;
        } catch (NoSuchMethodError unused) {
            defaultDisplay.getMetrics(displayMetrics);
            return displayMetrics;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m53120a() {
        this.f52833b = this.f52832a;
        this.f52832a = SystemClock.uptimeMillis();
    }

    /* JADX INFO: renamed from: b */
    public final void m53121b(Context context, View view) {
        this.f52835d = this.f52834c;
        this.f52834c = SystemClock.uptimeMillis();
        long j10 = this.f52836e;
        if (j10 != -1) {
            this.f52837f = j10;
        }
        DisplayMetrics displayMetricsM53119m = m53119m(context);
        int i10 = displayMetricsM53119m.widthPixels * displayMetricsM53119m.heightPixels;
        if (view != null) {
            int iMin = Math.min(view.getWidth(), displayMetricsM53119m.widthPixels) * Math.min(view.getHeight(), displayMetricsM53119m.heightPixels);
            if (iMin + iMin >= i10 || (iMin == 0 && m53118l(view))) {
                this.f52836e = this.f52834c;
                return;
            }
        }
        this.f52836e = -1L;
    }

    /* JADX INFO: renamed from: c */
    public final void m53122c() {
        this.f52839h = this.f52838g;
        this.f52838g = SystemClock.uptimeMillis();
    }

    /* JADX INFO: renamed from: d */
    public final long m53123d() {
        return this.f52833b;
    }

    /* JADX INFO: renamed from: e */
    public final long m53124e() {
        return this.f52832a;
    }

    /* JADX INFO: renamed from: f */
    public final long m53125f() {
        return this.f52834c;
    }

    /* JADX INFO: renamed from: g */
    public final long m53126g() {
        return this.f52835d;
    }

    /* JADX INFO: renamed from: h */
    public final long m53127h() {
        return this.f52837f;
    }

    /* JADX INFO: renamed from: i */
    public final long m53128i() {
        return this.f52836e;
    }

    /* JADX INFO: renamed from: j */
    public final long m53129j() {
        return this.f52838g;
    }

    /* JADX INFO: renamed from: k */
    public final long m53130k() {
        return this.f52839h;
    }
}
