package com.google.android.gms.internal.ads;

import ae.C0186f;
import ae.C0195o;
import android.net.Uri;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11869f;
import java.io.IOException;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.C21183m1;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class gu0 extends xt0 implements yr0 {

    /* JADX INFO: renamed from: d */
    public zr0 f48617d;

    /* JADX INFO: renamed from: e */
    public String f48618e;

    /* JADX INFO: renamed from: f */
    public boolean f48619f;

    /* JADX INFO: renamed from: g */
    public boolean f48620g;

    /* JADX INFO: renamed from: h */
    public ot0 f48621h;

    /* JADX INFO: renamed from: i */
    public long f48622i;

    /* JADX INFO: renamed from: j */
    public long f48623j;

    public gu0(is0 is0Var, hs0 hs0Var) {
        super(is0Var);
        av0 av0Var = new av0(is0Var.getContext(), hs0Var, (is0) this.f59881c.get(), null);
        int i10 = C21183m1.f102850b;
        C0195o.m906e("ExoPlayerAdapter initialized.");
        this.f48617d = av0Var;
        av0Var.mo46601O(this);
    }

    /* JADX INFO: renamed from: B */
    public static String m50033B(String str, Exception exc) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        int length = String.valueOf(canonicalName).length();
        StringBuilder sb2 = new StringBuilder(str.length() + 1 + length + 1 + String.valueOf(message).length());
        sb2.append(str);
        sb2.append(WatchConstant.FAT_FS_ROOT);
        sb2.append(canonicalName);
        sb2.append(SystemInfoUtil.COLON);
        sb2.append(message);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: z */
    public static final String m50034z(String str) {
        return "cache:".concat(String.valueOf(C0186f.m861r(str)));
    }

    /* JADX INFO: renamed from: A */
    public final void m50035A(long j10) {
        C21148d2.f102776l.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.eu0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f47131a.m50043w();
            }
        }, j10);
    }

    @Override // com.google.android.gms.internal.ads.yr0
    /* JADX INFO: renamed from: M */
    public final void mo47291M(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.yr0
    /* JADX INFO: renamed from: a */
    public final void mo47305a(String str, Exception exc) {
        int i10 = C21183m1.f102850b;
        C0195o.m908g("Precache exception", exc);
        C19070s.m92446l().m57512m(exc, "VideoStreamExoPlayerCache.onException");
    }

    @Override // com.google.android.gms.internal.ads.yr0
    /* JADX INFO: renamed from: b */
    public final void mo47307b(String str, Exception exc) {
        int i10 = C21183m1.f102850b;
        C0195o.m908g("Precache error", exc);
        C19070s.m92446l().m57512m(exc, "VideoStreamExoPlayerCache.onError");
    }

    @Override // com.google.android.gms.internal.ads.yr0
    /* JADX INFO: renamed from: c */
    public final void mo47309c(final boolean z10, final long j10) {
        final is0 is0Var = (is0) this.f59881c.get();
        if (is0Var != null) {
            kq0.f51522f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.fu0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    is0Var.mo50847E0(z10, j10);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.xt0
    /* JADX INFO: renamed from: d */
    public final boolean mo46577d(String str) {
        return mo50036e(str, new String[]{str});
    }

    @Override // com.google.android.gms.internal.ads.xt0
    /* JADX INFO: renamed from: e */
    public final boolean mo50036e(String str, String[] strArr) {
        long j10;
        long j11;
        long j12;
        long j13;
        this.f48618e = str;
        String strM50034z = m50034z(str);
        String str2 = " ms";
        String str3 = "Timeout reached. Limit: ";
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i10 = 0; i10 < strArr.length; i10++) {
                uriArr[i10] = Uri.parse(strArr[i10]);
            }
            this.f48617d.mo46599M(uriArr, this.f59880b);
            is0 is0Var = (is0) this.f59881c.get();
            if (is0Var != null) {
                is0Var.mo50859d0(strM50034z, this);
            }
            InterfaceC18466e interfaceC18466eM92449o = C19070s.m92449o();
            long jMo89628b = interfaceC18466eM92449o.mo89628b();
            long jLongValue = ((Long) C19327a0.m93451c().m58502d(b40.f44116s0)).longValue();
            long jLongValue2 = ((Long) C19327a0.m93451c().m58502d(b40.f44098r0)).longValue() * 1000;
            long jIntValue = ((Integer) C19327a0.m93451c().m58502d(b40.f43348A)).intValue();
            boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43506J2)).booleanValue();
            long j14 = -1;
            while (true) {
                synchronized (this) {
                    if (interfaceC18466eM92449o.mo89628b() - jMo89628b > jLongValue2) {
                        long j15 = jLongValue2;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(j15).length() + 27);
                        sb2.append(str3);
                        sb2.append(j15);
                        sb2.append(str2);
                        throw new IOException(sb2.toString());
                    }
                    if (this.f48619f) {
                        throw new IOException("Abort requested before buffering finished. ");
                    }
                    if (!this.f48620g) {
                        if (!this.f48617d.mo46630s()) {
                            throw new IOException("ExoPlayer was released during preloading.");
                        }
                        long jMo46636y = this.f48617d.mo46636y();
                        if (jMo46636y > 0) {
                            long jMo46595E = this.f48617d.mo46595E();
                            if (jMo46595E != j14) {
                                long j16 = jLongValue;
                                j12 = jMo46636y;
                                j11 = j16;
                                j13 = jMo46595E;
                                m57967n(str, strM50034z, j13, j12, jMo46595E > 0, zBooleanValue ? this.f48617d.mo46637z() : -1L, zBooleanValue ? this.f48617d.mo46591A() : -1L, zBooleanValue ? this.f48617d.mo46592B() : -1L, zr0.m58781G(), zr0.m58782H());
                                j14 = j13;
                            } else {
                                j11 = jLongValue;
                                j12 = jMo46636y;
                                j13 = jMo46595E;
                            }
                            if (j13 >= j12) {
                                m57970s(str, strM50034z, j12);
                            } else if (this.f48617d.mo46596F() < jIntValue || j13 <= 0) {
                                j10 = j11;
                            }
                        } else {
                            str2 = str2;
                            str3 = str3;
                            jLongValue2 = jLongValue2;
                            jIntValue = jIntValue;
                            j10 = jLongValue;
                        }
                        try {
                            wait(j10);
                        } catch (InterruptedException unused) {
                            throw new IOException("Wait interrupted.");
                        }
                    }
                    return true;
                }
                return true;
                jLongValue = j10;
                str2 = str2;
                jLongValue2 = jLongValue2;
                jIntValue = jIntValue;
                str3 = str3;
                interfaceC18466eM92449o = interfaceC18466eM92449o;
            }
        } catch (Exception e10) {
            String message = e10.getMessage();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(message).length());
            sb3.append("Failed to preload url ");
            sb3.append(str);
            sb3.append(" Exception: ");
            sb3.append(message);
            String string = sb3.toString();
            int i11 = C21183m1.f102850b;
            C0195o.m907f(string);
            C19070s.m92446l().m57512m(e10, "VideoStreamExoPlayerCache.preload");
            release();
            m57971t(str, strM50034z, C11869f.f67394U, m50033B(C11869f.f67394U, e10));
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.xt0
    /* JADX INFO: renamed from: f */
    public final boolean mo50037f(String str, String[] strArr, ot0 ot0Var) {
        this.f48618e = str;
        this.f48621h = ot0Var;
        String strM50034z = m50034z(str);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i10 = 0; i10 < strArr.length; i10++) {
                uriArr[i10] = Uri.parse(strArr[i10]);
            }
            this.f48617d.mo46599M(uriArr, this.f59880b);
            is0 is0Var = (is0) this.f59881c.get();
            if (is0Var != null) {
                is0Var.mo50859d0(strM50034z, this);
            }
            this.f48622i = C19070s.m92449o().mo89628b();
            this.f48623j = -1L;
            m50035A(0L);
            return true;
        } catch (Exception e10) {
            String message = e10.getMessage();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(message).length());
            sb2.append("Failed to preload url ");
            sb2.append(str);
            sb2.append(" Exception: ");
            sb2.append(message);
            String string = sb2.toString();
            int i11 = C21183m1.f102850b;
            C0195o.m907f(string);
            C19070s.m92446l().m57512m(e10, "VideoStreamExoPlayerCache.preload");
            release();
            m57971t(str, strM50034z, C11869f.f67394U, m50033B(C11869f.f67394U, e10));
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.xt0
    /* JADX INFO: renamed from: g */
    public final void mo50038g(int i10) {
        this.f48617d.mo46635x(i10);
    }

    @Override // com.google.android.gms.internal.ads.xt0
    /* JADX INFO: renamed from: i */
    public final void mo50039i(int i10) {
        this.f48617d.mo46634w(i10);
    }

    @Override // com.google.android.gms.internal.ads.xt0
    /* JADX INFO: renamed from: j */
    public final void mo50040j(int i10) {
        this.f48617d.mo46607U(i10);
    }

    @Override // com.google.android.gms.internal.ads.xt0
    /* JADX INFO: renamed from: k */
    public final void mo50041k(int i10) {
        this.f48617d.mo46608V(i10);
    }

    @Override // com.google.android.gms.internal.ads.xt0
    /* JADX INFO: renamed from: l */
    public final void mo46578l() {
        synchronized (this) {
            this.f48619f = true;
            notify();
            release();
        }
        String str = this.f48618e;
        if (str != null) {
            m57971t(this.f48618e, m50034z(str), "externalAbort", "Programmatic precache abort.");
        }
    }

    @Override // com.google.android.gms.internal.ads.xt0, com.google.android.gms.common.api.InterfaceC8630h
    public final void release() {
        zr0 zr0Var = this.f48617d;
        if (zr0Var != null) {
            zr0Var.mo46601O(null);
            this.f48617d.mo46602P();
        }
    }

    /* JADX INFO: renamed from: v */
    public final zr0 m50042v() {
        synchronized (this) {
            this.f48620g = true;
            notify();
        }
        this.f48617d.mo46601O(null);
        zr0 zr0Var = this.f48617d;
        this.f48617d = null;
        return zr0Var;
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ void m50043w() {
        long j10;
        long j11;
        long j12;
        String strM50034z = m50034z(this.f48618e);
        try {
            long jLongValue = ((Long) C19327a0.m93451c().m58502d(b40.f44098r0)).longValue() * 1000;
            long jIntValue = ((Integer) C19327a0.m93451c().m58502d(b40.f43348A)).intValue();
            boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43506J2)).booleanValue();
            synchronized (this) {
                if (C19070s.m92449o().mo89628b() - this.f48622i > jLongValue) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(jLongValue).length() + 27);
                    sb2.append("Timeout reached. Limit: ");
                    sb2.append(jLongValue);
                    sb2.append(" ms");
                    throw new IOException(sb2.toString());
                }
                if (this.f48619f) {
                    throw new IOException("Abort requested before buffering finished. ");
                }
                if (!this.f48620g) {
                    if (!this.f48617d.mo46630s()) {
                        throw new IOException("ExoPlayer was released during preloading.");
                    }
                    long jMo46636y = this.f48617d.mo46636y();
                    if (jMo46636y > 0) {
                        long jMo46595E = this.f48617d.mo46595E();
                        if (jMo46595E != this.f48623j) {
                            boolean z10 = jMo46595E > 0;
                            j11 = jMo46636y;
                            j12 = jMo46595E;
                            j10 = jIntValue;
                            m57967n(this.f48618e, strM50034z, j12, j11, z10, zBooleanValue ? this.f48617d.mo46637z() : -1L, zBooleanValue ? this.f48617d.mo46591A() : -1L, zBooleanValue ? this.f48617d.mo46592B() : -1L, zr0.m58781G(), zr0.m58782H());
                            this.f48623j = j12;
                        } else {
                            j10 = jIntValue;
                            j11 = jMo46636y;
                            j12 = jMo46595E;
                        }
                        if (j12 >= j11) {
                            m57970s(this.f48618e, strM50034z, j11);
                        } else if (this.f48617d.mo46596F() >= j10 && j12 > 0) {
                        }
                    }
                    m50035A(((Long) C19327a0.m93451c().m58502d(b40.f44116s0)).longValue());
                    return;
                }
                C19070s.m92436b().m54382i(this.f48621h);
            }
        } catch (Exception e10) {
            String str = this.f48618e;
            String message = e10.getMessage();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(message).length());
            sb3.append("Failed to preload url ");
            sb3.append(str);
            sb3.append(" Exception: ");
            sb3.append(message);
            String string = sb3.toString();
            int i10 = C21183m1.f102850b;
            C0195o.m907f(string);
            C19070s.m92446l().m57512m(e10, "VideoStreamExoPlayerCache.preload");
            release();
            m57971t(this.f48618e, strM50034z, C11869f.f67394U, m50033B(C11869f.f67394U, e10));
        }
    }

    @Override // com.google.android.gms.internal.ads.yr0
    /* JADX INFO: renamed from: x */
    public final void mo47331x() {
        int i10 = C21183m1.f102850b;
        C0195o.m907f("Precache onRenderedFirstFrame");
    }

    @Override // com.google.android.gms.internal.ads.yr0
    /* JADX INFO: renamed from: y */
    public final void mo47332y(int i10, int i11) {
    }
}
