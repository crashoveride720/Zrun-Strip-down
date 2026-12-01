package com.google.android.gms.internal.ads;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class as3 implements vr3, qr3, gs3 {

    /* JADX INFO: renamed from: u */
    public static final C9020gv f42974u;

    /* JADX INFO: renamed from: a */
    public final Context f42975a;

    /* JADX INFO: renamed from: b */
    public final yq3 f42976b;

    /* JADX INFO: renamed from: c */
    public final ExecutorService f42977c;

    /* JADX INFO: renamed from: d */
    public final qq3 f42978d;

    /* JADX INFO: renamed from: e */
    public final boolean f42979e;

    /* JADX INFO: renamed from: f */
    public final String f42980f;

    /* JADX INFO: renamed from: g */
    public final long f42981g;

    /* JADX INFO: renamed from: h */
    public final long f42982h;

    /* JADX INFO: renamed from: i */
    public final double f42983i;

    /* JADX INFO: renamed from: j */
    public final String f42984j;

    /* JADX INFO: renamed from: k */
    public final long f42985k;

    /* JADX INFO: renamed from: l */
    public final AtomicBoolean f42986l = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m */
    public final Object f42987m = new Object();

    /* JADX INFO: renamed from: n */
    public final Object f42988n = new Object();

    /* JADX INFO: renamed from: o */
    public final Object f42989o = new Object();

    /* JADX INFO: renamed from: p */
    public final C9533un f42990p = C9570vn.m57025f0();

    /* JADX INFO: renamed from: q */
    public final List f42991q = new ArrayList();

    /* JADX INFO: renamed from: r */
    public boolean f42992r = false;

    /* JADX INFO: renamed from: s */
    public final HashMap f42993s = new HashMap();

    /* JADX INFO: renamed from: t */
    public final int f42994t;

    static {
        C8982fv c8982fvM50046f0 = C9020gv.m50046f0();
        c8982fvM50046f0.m49450A(17);
        f42974u = (C9020gv) c8982fvM50046f0.m48133v();
    }

    public as3(Context context, yq3 yq3Var, ExecutorService executorService, qq3 qq3Var, Random random, String str, long j10, long j11, double d10, String str2, int i10, long j12) {
        this.f42975a = context;
        this.f42976b = yq3Var;
        this.f42977c = executorService;
        this.f42978d = qq3Var;
        this.f42980f = str;
        this.f42981g = j10;
        this.f42982h = j11;
        this.f42983i = d10;
        this.f42984j = str2;
        this.f42994t = i10;
        this.f42985k = j12;
        this.f42979e = random.nextDouble() < d10;
    }

    @Override // com.google.android.gms.internal.ads.gs3
    /* JADX INFO: renamed from: a */
    public final void mo46558a(fs3 fs3Var) {
        synchronized (this.f42987m) {
            this.f42990p.m56645J(fs3Var.mo46678k());
        }
    }

    @Override // com.google.android.gms.internal.ads.gs3
    /* JADX INFO: renamed from: b */
    public final void mo46559b(List list) {
        synchronized (this.f42987m) {
            this.f42990p.m56648M(list);
        }
    }

    @Override // com.google.android.gms.internal.ads.vr3
    /* JADX INFO: renamed from: c */
    public final void mo46560c(int i10, long j10, Throwable th2, String str) {
        long jLongValue;
        if (this.f42979e) {
            synchronized (this.f42988n) {
                try {
                    List list = this.f42991q;
                    synchronized (this.f42989o) {
                        try {
                            HashMap map = this.f42993s;
                            Integer numValueOf = Integer.valueOf(i10);
                            Long l10 = (Long) map.get(numValueOf);
                            if (l10 == null) {
                                l10 = 0L;
                            }
                            jLongValue = 1 + l10.longValue();
                            map.put(numValueOf, Long.valueOf(jLongValue));
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    list.add(new xr3(i10, j10, th2, str, jLongValue));
                    if (!this.f42992r) {
                        this.f42992r = true;
                        this.f42976b.mo46496a(new Runnable() { // from class: com.google.android.gms.internal.ads.zr3
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.f61246a.m46561d();
                            }
                        }, this.f42982h);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m46561d() {
        C9533un c9533un;
        m94 m94VarM52742y;
        String string;
        synchronized (this.f42987m) {
            c9533un = (C9533un) this.f42990p.clone();
        }
        synchronized (this.f42988n) {
            List list = this.f42991q;
            m94VarM52742y = m94.m52742y(list);
            list.clear();
            this.f42992r = false;
        }
        int size = m94VarM52742y.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            xr3 xr3Var = (xr3) m94VarM52742y.get(i10);
            if (i11 >= this.f42981g) {
                m46562e((C9570vn) c9533un.m48133v());
                c9533un.m56637B();
                i11 = 0;
            }
            C9310oo c9310ooM54332f0 = C9348po.m54332f0();
            c9310ooM54332f0.m53951A(xr3Var.f59863a);
            c9310ooM54332f0.m53952B(xr3Var.f59864b);
            c9310ooM54332f0.m53955E(xr3Var.f59867e);
            String str = xr3Var.f59866d;
            if (str != null) {
                c9310ooM54332f0.m53956F(str);
            }
            Throwable th2 = xr3Var.f59865c;
            c9310ooM54332f0.m53957G(th2 == null ? 2 : 3);
            if (th2 != null) {
                c9310ooM54332f0.m53953C(th2.getClass().getName());
                try {
                    StringWriter stringWriter = new StringWriter();
                    try {
                        PrintWriter printWriter = new PrintWriter(stringWriter);
                        try {
                            th2.printStackTrace(printWriter);
                            string = stringWriter.toString();
                            printWriter.close();
                            stringWriter.close();
                        } catch (Throwable th3) {
                            try {
                                printWriter.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        try {
                            stringWriter.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                } catch (IOException unused) {
                    string = "";
                }
                c9310ooM54332f0.m53954D(string);
            }
            c9533un.m56636A((C9348po) c9310ooM54332f0.m48133v());
            i10++;
            i11++;
        }
        if (i11 > 0) {
            m46562e((C9570vn) c9533un.m48133v());
            c9533un.m56637B();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m46562e(C9570vn c9570vn) {
        try {
            C9280nv c9280nvM54021f0 = C9317ov.m54021f0();
            c9280nvM54021f0.m53625B(f42974u);
            C9205lv c9205lvM53151f0 = C9242mv.m53151f0();
            c9205lvM53151f0.m52473A(c9570vn);
            c9280nvM54021f0.m53624A((C9242mv) c9205lvM53151f0.m48133v());
            this.f42978d.mo54795a(this.f42980f, ((C9317ov) c9280nvM54021f0.m48133v()).m51687e(), "application/x-protobuf");
        } catch (RuntimeException unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m46563f() {
        int i10;
        if (!this.f42979e || this.f42986l.getAndSet(true)) {
            return;
        }
        Context context = this.f42975a;
        String str = this.f42984j;
        int i11 = this.f42994t;
        double d10 = this.f42983i;
        long j10 = this.f42985k;
        Locale locale = Locale.getDefault();
        int iM56340b = C9504tv.m56340b(mp3.m53060a(i11));
        C9533un c9533unM57025f0 = C9570vn.m57025f0();
        c9533unM57025f0.m56638C(Build.VERSION.SDK_INT);
        c9533unM57025f0.m56639D(Build.MODEL);
        c9533unM57025f0.m56640E(locale.getLanguage());
        c9533unM57025f0.m56641F(locale.getCountry());
        c9533unM57025f0.m56644I(str);
        c9533unM57025f0.m56650O(iM56340b);
        c9533unM57025f0.m56651P(3);
        c9533unM57025f0.m56642G(context.getPackageName());
        c9533unM57025f0.m56647L(j10);
        if (d10 > 0.0d) {
            c9533unM57025f0.m56646K(Math.round(1.0d / d10));
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            c9533unM57025f0.m56643H(packageManager.getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (Exception unused) {
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                i10 = 5;
            } else if (packageManager.hasSystemFeature("android.hardware.type.watch")) {
                i10 = 4;
            } else if (packageManager.hasSystemFeature("android.hardware.type.pc")) {
                i10 = 7;
            } else {
                UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
                i10 = (uiModeManager == null || uiModeManager.getCurrentModeType() != 4) ? 2 : 6;
            }
            c9533unM57025f0.m56649N(i10);
        } catch (RuntimeException unused2) {
        }
        C9570vn c9570vn = (C9570vn) c9533unM57025f0.m48133v();
        synchronized (this.f42987m) {
            this.f42990p.m48134w(c9570vn);
        }
    }

    @Override // com.google.android.gms.internal.ads.qr3
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46564k() {
        return jf4.m51322e(new Runnable() { // from class: com.google.android.gms.internal.ads.yr3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f60486a.m46563f();
            }
        }, this.f42977c);
    }
}
