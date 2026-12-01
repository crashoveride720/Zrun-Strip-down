package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class p24 implements t14 {

    /* JADX INFO: renamed from: a */
    public long f54181a = -1;

    /* JADX INFO: renamed from: b */
    public long f54182b = -1;

    /* JADX INFO: renamed from: c */
    public long f54183c = -1;

    /* JADX INFO: renamed from: d */
    public long f54184d = -1;

    /* JADX INFO: renamed from: e */
    public long f54185e = -1;

    /* JADX INFO: renamed from: f */
    public long f54186f = -1;

    /* JADX INFO: renamed from: g */
    public long f54187g = -1;

    /* JADX INFO: renamed from: h */
    public long f54188h = -1;

    /* JADX INFO: renamed from: i */
    public final long f54189i = SystemClock.uptimeMillis();

    public p24(vo3 vo3Var) {
    }

    /* JADX INFO: renamed from: d */
    public static boolean m54081d(View view) {
        try {
            if (view.getClass().getName().contains("DebugGestureViewWrapper")) {
                view = ((ViewGroup) view).getChildAt(0);
            }
            Object objInvoke = view.getClass().getMethod("getAdConfiguration", null).invoke(view, null);
            Integer num = (Integer) objInvoke.getClass().getField("adType").get(objInvoke);
            num.intValue();
            String str = (String) objInvoke.getClass().getMethod("adTypeToString", Integer.TYPE).invoke(null, num);
            return str.contains("INTERSTITIAL") || str.contains("APP_OPEN") || str.contains("REWARDED");
        } catch (NullPointerException | ReflectiveOperationException | SecurityException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static DisplayMetrics m54082e(Context context) {
        WindowManager windowManager;
        if ((Build.VERSION.SDK_INT >= 33 && !context.isUiContext()) || (windowManager = (WindowManager) context.getSystemService("window")) == null) {
            return null;
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            defaultDisplay.getRealMetrics(displayMetrics);
            return displayMetrics;
        } catch (NoSuchMethodError unused) {
            defaultDisplay.getMetrics(displayMetrics);
            return displayMetrics;
        }
    }

    @Override // com.google.android.gms.internal.ads.t14
    /* JADX INFO: renamed from: a */
    public final synchronized void mo49039a(Map map) {
        this.f54188h = this.f54187g;
        this.f54187g = SystemClock.uptimeMillis();
        m54083f(map);
    }

    @Override // com.google.android.gms.internal.ads.t14
    /* JADX INFO: renamed from: b */
    public final synchronized void mo49040b(Map map) {
        this.f54182b = this.f54181a;
        this.f54181a = SystemClock.uptimeMillis();
        m54083f(map);
    }

    @Override // com.google.android.gms.internal.ads.t14
    /* JADX INFO: renamed from: c */
    public final synchronized void mo49041c(Map map, Context context, View view) {
        try {
            this.f54184d = this.f54183c;
            this.f54183c = SystemClock.uptimeMillis();
            long j10 = this.f54185e;
            if (j10 != -1) {
                this.f54186f = j10;
            }
            DisplayMetrics displayMetricsM54082e = m54082e(context);
            if (displayMetricsM54082e != null) {
                int i10 = displayMetricsM54082e.widthPixels * displayMetricsM54082e.heightPixels;
                if (view != null && view.getVisibility() == 0 && view.getAlpha() > LlmConfig.TEMPERATURE_MIN && (!view.isShown() || view.getGlobalVisibleRect(new Rect()))) {
                    int iMin = Math.min(view.getWidth(), displayMetricsM54082e.widthPixels) * Math.min(view.getHeight(), displayMetricsM54082e.heightPixels);
                    if (iMin + iMin >= i10 || (iMin == 0 && m54081d(view))) {
                        this.f54185e = this.f54183c;
                    }
                }
                m54083f(map);
            }
            this.f54185e = -1L;
            m54083f(map);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m54083f(Map map) {
        map.put("tcq", Long.valueOf(this.f54181a));
        map.put("tpq", Long.valueOf(this.f54182b));
        map.put("tcc", Long.valueOf(this.f54187g));
        map.put("tpc", Long.valueOf(this.f54188h));
        map.put("tpv", Long.valueOf(this.f54184d));
        map.put("tcv", Long.valueOf(this.f54183c));
        map.put("tchv", Long.valueOf(this.f54185e));
        map.put("tphv", Long.valueOf(this.f54186f));
        map.put("tst", Long.valueOf(this.f54189i));
    }
}
