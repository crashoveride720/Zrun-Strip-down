package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import p680vd.C19327a0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.yr */
/* JADX INFO: loaded from: classes4.dex */
public final class C9686yr implements InterfaceC8831bs {

    /* JADX INFO: renamed from: r */
    public static C9686yr f60465r;

    /* JADX INFO: renamed from: a */
    public final Context f60466a;

    /* JADX INFO: renamed from: b */
    public final el3 f60467b;

    /* JADX INFO: renamed from: c */
    public final jl3 f60468c;

    /* JADX INFO: renamed from: d */
    public final ll3 f60469d;

    /* JADX INFO: renamed from: e */
    public final C8942et f60470e;

    /* JADX INFO: renamed from: f */
    public final tj3 f60471f;

    /* JADX INFO: renamed from: g */
    public final Executor f60472g;

    /* JADX INFO: renamed from: h */
    public final EnumC9392qv f60473h;

    /* JADX INFO: renamed from: i */
    public final il3 f60474i;

    /* JADX INFO: renamed from: k */
    public final C9614wt f60476k;

    /* JADX INFO: renamed from: l */
    public final C9240mt f60477l;

    /* JADX INFO: renamed from: m */
    public final C8868ct f60478m;

    /* JADX INFO: renamed from: p */
    public volatile boolean f60481p;

    /* JADX INFO: renamed from: q */
    public volatile boolean f60482q;

    /* JADX INFO: renamed from: n */
    public volatile long f60479n = 0;

    /* JADX INFO: renamed from: o */
    public final Object f60480o = new Object();

    /* JADX INFO: renamed from: j */
    public final CountDownLatch f60475j = new CountDownLatch(1);

    public C9686yr(Context context, tj3 tj3Var, el3 el3Var, jl3 jl3Var, ll3 ll3Var, C8942et c8942et, Executor executor, oj3 oj3Var, EnumC9392qv enumC9392qv, C9614wt c9614wt, C9240mt c9240mt, C8868ct c8868ct) {
        this.f60482q = false;
        this.f60466a = context;
        this.f60471f = tj3Var;
        this.f60467b = el3Var;
        this.f60468c = jl3Var;
        this.f60469d = ll3Var;
        this.f60470e = c8942et;
        this.f60472g = executor;
        this.f60473h = enumC9392qv;
        this.f60476k = c9614wt;
        this.f60477l = c9240mt;
        this.f60478m = c8868ct;
        this.f60482q = false;
        this.f60474i = new C9612wr(this, oj3Var);
    }

    /* JADX INFO: renamed from: j */
    public static synchronized C9686yr m58347j(Context context, C9496tn c9496tn, boolean z10) {
        uj3 uj3VarM56992h;
        uj3VarM56992h = vj3.m56992h();
        uj3VarM56992h.mo56605a(c9496tn.m56195f0());
        uj3VarM56992h.mo56606b(c9496tn.m56196g0());
        return m58348s(context, Executors.newCachedThreadPool(), uj3VarM56992h.mo56612h(), z10);
    }

    /* JADX INFO: renamed from: s */
    public static synchronized C9686yr m58348s(Context context, Executor executor, vj3 vj3Var, boolean z10) {
        try {
            if (f60465r == null) {
                tj3 tj3VarM56153a = tj3.m56153a(context, executor, z10);
                C9239ms c9239msM53096a = C9239ms.m53096a(context);
                C9614wt c9614wtM57583a = C9614wt.m57583a(context, executor);
                C9240mt c9240mt = new C9240mt();
                C8868ct c8868ct = new C8868ct();
                lk3 lk3VarM52338a = lk3.m52338a(context, executor, tj3VarM56153a, vj3Var);
                C8905dt c8905dt = new C8905dt(context);
                C8942et c8942et = new C8942et(vj3Var, lk3VarM52338a, new ViewOnAttachStateChangeListenerC9464st(context, c8905dt), c8905dt, c9239msM53096a, c9614wtM57583a, c9240mt, c8868ct);
                EnumC9392qv enumC9392qvM56166b = tk3.m56166b(context, tj3VarM56153a);
                oj3 oj3Var = new oj3();
                C9686yr c9686yr = new C9686yr(context, tj3VarM56153a, new el3(context, enumC9392qvM56166b), new jl3(context, enumC9392qvM56166b, new C9574vr(tj3VarM56153a), ((Boolean) C19327a0.m93451c().m58502d(b40.f44137t3)).booleanValue()), new ll3(context, c8942et, tj3VarM56153a, oj3Var, false), c8942et, executor, oj3Var, enumC9392qvM56166b, c9614wtM57583a, c9240mt, c8868ct);
                f60465r = c9686yr;
                c9686yr.m58350l();
                f60465r.m58351m();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f60465r;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: a */
    public final void mo47241a(int i10, int i11, int i12) {
        DisplayMetrics displayMetrics;
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43653Rd)).booleanValue() || (displayMetrics = this.f60466a.getResources().getDisplayMetrics()) == null) {
            return;
        }
        float f10 = i10;
        float f11 = displayMetrics.density;
        float f12 = i11;
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 0, f10 * f11, f12 * f11, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0, 0);
        mo47245e(motionEventObtain);
        motionEventObtain.recycle();
        float f13 = displayMetrics.density;
        MotionEvent motionEventObtain2 = MotionEvent.obtain(0L, 0L, 2, f10 * f13, f12 * f13, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0, 0);
        mo47245e(motionEventObtain2);
        motionEventObtain2.recycle();
        float f14 = displayMetrics.density;
        MotionEvent motionEventObtain3 = MotionEvent.obtain(0L, i12, 1, f10 * f14, f12 * f14, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0, 0);
        mo47245e(motionEventObtain3);
        motionEventObtain3.recycle();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: b */
    public final String mo47242b(Context context) {
        return "19";
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: c */
    public final String mo47243c(Context context) {
        this.f60476k.m57584b();
        this.f60477l.m53120a();
        m58351m();
        yj3 yj3VarM52348b = this.f60469d.m52348b();
        if (yj3VarM52348b == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strMo47833b = yj3VarM52348b.mo47833b(context, null);
        this.f60471f.m56157d(5001, System.currentTimeMillis() - jCurrentTimeMillis, strMo47833b, null);
        return strMo47833b;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: d */
    public final String mo47244d(Context context, String str, View view) {
        return mo47246f(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: e */
    public final void mo47245e(MotionEvent motionEvent) {
        yj3 yj3VarM52348b = this.f60469d.m52348b();
        if (yj3VarM52348b != null) {
            try {
                yj3VarM52348b.mo47832a(null, motionEvent);
            } catch (kl3 e10) {
                this.f60471f.mo56156c(e10.m51861a(), -1L, e10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: f */
    public final String mo47246f(Context context, String str, View view, Activity activity) {
        this.f60476k.m57584b();
        this.f60477l.m53122c();
        m58351m();
        yj3 yj3VarM52348b = this.f60469d.m52348b();
        if (yj3VarM52348b == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strMo47835d = yj3VarM52348b.mo47835d(context, null, str, view, activity);
        this.f60471f.m56157d(5000, System.currentTimeMillis() - jCurrentTimeMillis, strMo47835d, null);
        return strMo47835d;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: g */
    public final void mo47247g(StackTraceElement[] stackTraceElementArr) {
        this.f60478m.m47927a(Arrays.asList(stackTraceElementArr));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: h */
    public final void mo47248h(View view) {
        this.f60470e.m48849a(view);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: i */
    public final String mo47249i(Context context, View view, Activity activity) {
        this.f60476k.m57584b();
        this.f60477l.m53121b(context, view);
        m58351m();
        yj3 yj3VarM52348b = this.f60469d.m52348b();
        if (yj3VarM52348b == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strMo47834c = yj3VarM52348b.mo47834c(context, null, view, activity);
        this.f60471f.m56157d(5002, System.currentTimeMillis() - jCurrentTimeMillis, strMo47834c, null);
        return strMo47834c;
    }

    /* JADX INFO: renamed from: k */
    public final synchronized boolean m58349k() {
        return this.f60482q;
    }

    /* JADX INFO: renamed from: l */
    public final synchronized void m58350l() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        dl3 dl3VarM58357t = m58357t(1);
        if (dl3VarM58357t == null) {
            this.f60471f.mo56155b(4013, System.currentTimeMillis() - jCurrentTimeMillis);
        } else if (this.f60469d.m52347a(dl3VarM58357t)) {
            this.f60482q = true;
            this.f60475j.countDown();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m58351m() {
        if (this.f60481p) {
            return;
        }
        synchronized (this.f60480o) {
            try {
                if (!this.f60481p) {
                    if ((System.currentTimeMillis() / 1000) - this.f60479n < 3600) {
                        return;
                    }
                    dl3 dl3VarM52349c = this.f60469d.m52349c();
                    if ((dl3VarM52349c == null || dl3VarM52349c.m48273e(3600L)) && tk3.m56165a(this.f60473h)) {
                        this.f60472g.execute(new RunnableC9649xr(this));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00d7 A[Catch: all -> 0x009f, ca5 -> 0x00a2, TryCatch #1 {ca5 -> 0x00a2, blocks: (B:6:0x0021, B:8:0x0032, B:12:0x0038, B:13:0x0044, B:15:0x0052, B:17:0x0060, B:20:0x006d, B:34:0x00a5, B:38:0x00be, B:44:0x00d7, B:45:0x00e4, B:47:0x00ea, B:49:0x00f2, B:50:0x00f4, B:41:0x00c8, B:42:0x00cf, B:23:0x0074, B:25:0x007a, B:27:0x008c, B:51:0x00fe, B:52:0x010b, B:53:0x0118), top: B:62:0x0021, outer: #2 }] */
    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m58352n() {
        String str;
        String strM46647g0;
        int length;
        dl3 dl3VarM58357t;
        C8797aw c8797awM48269a;
        boolean zM48761a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        dl3 dl3VarM58357t2 = m58357t(1);
        if (dl3VarM58357t2 != null) {
            String strM46646f0 = dl3VarM58357t2.m48269a().m46646f0();
            strM46647g0 = dl3VarM58357t2.m48269a().m46647g0();
            str = strM46646f0;
        } else {
            str = null;
            strM46647g0 = null;
        }
        try {
            try {
                Context context = this.f60466a;
                EnumC9392qv enumC9392qv = this.f60473h;
                tj3 tj3Var = this.f60471f;
                zzgbm zzgbmVarM48756a = ek3.m48756a(context, 1, enumC9392qv, str, strM46647g0, "1", tj3Var);
                byte[] bArr = zzgbmVarM48756a.zzb;
                if (bArr == null || (length = bArr.length) == 0) {
                    tj3Var.mo56155b(5009, System.currentTimeMillis() - jCurrentTimeMillis);
                } else {
                    try {
                        C9466sv c9466svM55861i0 = C9466sv.m55861i0(c85.m47680F(bArr, 0, length), t85.m56047b());
                        if (c9466svM55861i0.m55864f0().m46646f0().isEmpty() || c9466svM55861i0.m55864f0().m46647g0().isEmpty() || c9466svM55861i0.m55866h0().m47695e().length == 0 || ((dl3VarM58357t = m58357t(1)) != null && (c8797awM48269a = dl3VarM58357t.m48269a()) != null && c9466svM55861i0.m55864f0().m46646f0().equals(c8797awM48269a.m46646f0()) && c9466svM55861i0.m55864f0().m46647g0().equals(c8797awM48269a.m46647g0()))) {
                            this.f60471f.mo56155b(5010, System.currentTimeMillis() - jCurrentTimeMillis);
                        } else {
                            il3 il3Var = this.f60474i;
                            int i10 = zzgbmVarM48756a.zzc;
                            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44101r3)).booleanValue()) {
                                zM48761a = this.f60467b.m48761a(c9466svM55861i0, il3Var);
                            } else if (i10 == 3) {
                                zM48761a = this.f60468c.m51394b(c9466svM55861i0);
                            } else if (i10 == 4) {
                                zM48761a = this.f60468c.m51393a(c9466svM55861i0, il3Var);
                            } else {
                                this.f60471f.mo56155b(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                            }
                            if (zM48761a) {
                                dl3 dl3VarM58357t3 = m58357t(1);
                                if (dl3VarM58357t3 != null) {
                                    if (this.f60469d.m52347a(dl3VarM58357t3)) {
                                        this.f60482q = true;
                                    }
                                    this.f60479n = System.currentTimeMillis() / 1000;
                                }
                            } else {
                                this.f60471f.mo56155b(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                            }
                        }
                    } catch (NullPointerException unused) {
                        this.f60471f.mo56155b(2030, System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                }
            } catch (ca5 e10) {
                this.f60471f.mo56156c(4002, System.currentTimeMillis() - jCurrentTimeMillis, e10);
            }
        } finally {
            this.f60475j.countDown();
        }
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ tj3 m58353o() {
        return this.f60471f;
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object m58354p() {
        return this.f60480o;
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ boolean m58355q() {
        return this.f60481p;
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ void m58356r(boolean z10) {
        this.f60481p = z10;
    }

    /* JADX INFO: renamed from: t */
    public final dl3 m58357t(int i10) {
        if (tk3.m56165a(this.f60473h)) {
            return ((Boolean) C19327a0.m93451c().m58502d(b40.f44101r3)).booleanValue() ? this.f60468c.m51395c(1) : this.f60467b.m48762b(1);
        }
        return null;
    }
}
