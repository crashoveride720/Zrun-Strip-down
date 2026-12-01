package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.C21183m1;
import p781zd.C21213w0;
import p781zd.InterfaceC21146d0;

/* JADX INFO: loaded from: classes4.dex */
public final class bf0 {

    /* JADX INFO: renamed from: b */
    public final Context f44428b;

    /* JADX INFO: renamed from: c */
    public final String f44429c;

    /* JADX INFO: renamed from: d */
    public final VersionInfoParcel f44430d;

    /* JADX INFO: renamed from: e */
    public final kb3 f44431e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC21146d0 f44432f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC21146d0 f44433g;

    /* JADX INFO: renamed from: h */
    public af0 f44434h;

    /* JADX INFO: renamed from: a */
    public final Object f44427a = new Object();

    /* JADX INFO: renamed from: i */
    public int f44435i = 1;

    public bf0(Context context, VersionInfoParcel versionInfoParcel, String str, InterfaceC21146d0 interfaceC21146d0, InterfaceC21146d0 interfaceC21146d1, kb3 kb3Var) {
        this.f44429c = str;
        this.f44428b = context.getApplicationContext();
        this.f44430d = versionInfoParcel;
        this.f44431e = kb3Var;
        this.f44432f = interfaceC21146d0;
        this.f44433g = interfaceC21146d1;
    }

    /* JADX INFO: renamed from: a */
    public final af0 m46940a(C9017gs c9017gs) {
        xa3 xa3VarM57782f = xa3.m57782f(this.f44428b, 6);
        xa3VarM57782f.mo48174k();
        final af0 af0Var = new af0(this.f44433g);
        C21183m1.m98902k("loadJavascriptEngine > Before UI_THREAD_EXECUTOR");
        final C9017gs c9017gs2 = null;
        kq0.f51522f.execute(new Runnable(c9017gs2, af0Var) { // from class: com.google.android.gms.internal.ads.re0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ af0 f55575b;

            {
                this.f55575b = af0Var;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f55574a.m46943d(null, this.f55575b);
            }
        });
        C21183m1.m98902k("loadNewJavascriptEngine: Promise created");
        af0Var.m57934a(new ke0(this, af0Var, xa3VarM57782f), new le0(this, af0Var, xa3VarM57782f));
        return af0Var;
    }

    /* JADX INFO: renamed from: b */
    public final ve0 m46941b(C9017gs c9017gs) {
        C21183m1.m98902k("getEngine: Trying to acquire lock");
        Object obj = this.f44427a;
        synchronized (obj) {
            try {
                C21183m1.m98902k("getEngine: Lock acquired");
                C21183m1.m98902k("refreshIfDestroyed: Trying to acquire lock");
                synchronized (obj) {
                    try {
                        C21183m1.m98902k("refreshIfDestroyed: Lock acquired");
                        af0 af0Var = this.f44434h;
                        if (af0Var != null && this.f44435i == 0) {
                            af0Var.m57934a(new uq0() { // from class: com.google.android.gms.internal.ads.ne0
                                @Override // com.google.android.gms.internal.ads.uq0
                                /* JADX INFO: renamed from: a */
                                public final /* synthetic */ void mo51783a(Object obj2) {
                                    this.f53284a.m46944e((vd0) obj2);
                                }
                            }, new sq0() { // from class: com.google.android.gms.internal.ads.oe0
                                @Override // com.google.android.gms.internal.ads.sq0
                                /* JADX INFO: renamed from: k */
                                public final /* synthetic */ void mo52275k() {
                                }
                            });
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        C21183m1.m98902k("refreshIfDestroyed: Lock released");
        af0 af0Var2 = this.f44434h;
        if (af0Var2 != null && af0Var2.m57938e() != -1) {
            int i10 = this.f44435i;
            if (i10 == 0) {
                C21183m1.m98902k("getEngine (NO_UPDATE): Lock released");
                return this.f44434h.m46212g();
            }
            if (i10 != 1) {
                C21183m1.m98902k("getEngine (UPDATING): Lock released");
                return this.f44434h.m46212g();
            }
            this.f44435i = 2;
            m46940a(null);
            C21183m1.m98902k("getEngine (PENDING_UPDATE): Lock released");
            return this.f44434h.m46212g();
        }
        this.f44435i = 2;
        this.f44434h = m46940a(null);
        C21183m1.m98902k("getEngine (NULL or REJECTED): Lock released");
        return this.f44434h.m46212g();
    }

    /* JADX INFO: renamed from: c */
    public final void m46942c() {
        af0 af0Var = this.f44434h;
        if (af0Var != null) {
            af0Var.m46214i();
            this.f44434h = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m46943d(C9017gs c9017gs, final af0 af0Var) {
        final long jMo89628b = C19070s.m92449o().mo89628b();
        final ArrayList arrayList = new ArrayList();
        try {
            C21183m1.m98902k("loadJavascriptEngine > Before createJavascriptEngine");
            final ee0 ee0Var = new ee0(this.f44428b, this.f44430d, null, null);
            C21183m1.m98902k("loadJavascriptEngine > After createJavascriptEngine");
            C21183m1.m98902k("loadJavascriptEngine > Before setting new engine loaded listener");
            ee0Var.mo48686K(new ud0() { // from class: com.google.android.gms.internal.ads.pe0
                @Override // com.google.android.gms.internal.ads.ud0
                /* JADX INFO: renamed from: k */
                public final /* synthetic */ void mo54224k() {
                    long jMo89628b2 = C19070s.m92449o().mo89628b();
                    final long j10 = jMo89628b;
                    final ArrayList arrayList2 = arrayList;
                    arrayList2.add(Long.valueOf(jMo89628b2 - j10));
                    String strValueOf = String.valueOf(arrayList2.get(0));
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 52);
                    sb2.append("LoadNewJavascriptEngine(onEngLoaded) latency is ");
                    sb2.append(strValueOf);
                    sb2.append(" ms.");
                    C21183m1.m98902k(sb2.toString());
                    tm3 tm3Var = C21148d2.f102776l;
                    final bf0 bf0Var = this.f54434a;
                    final af0 af0Var2 = af0Var;
                    final vd0 vd0Var = ee0Var;
                    tm3Var.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.qe0
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            bf0Var.m46945f(af0Var2, vd0Var, arrayList2, j10);
                        }
                    }, ((Integer) C19327a0.m93451c().m58502d(b40.f43846d)).intValue());
                }
            });
            C21183m1.m98902k("loadJavascriptEngine > Before registering GmsgHandler for /jsLoaded");
            ee0Var.mo47772o("/jsLoaded", new ge0(this, jMo89628b, af0Var, ee0Var));
            C21213w0 c21213w0 = new C21213w0();
            he0 he0Var = new he0(this, null, ee0Var, c21213w0);
            c21213w0.m99010b(he0Var);
            C21183m1.m98902k("loadJavascriptEngine > Before registering GmsgHandler for /requestReload");
            if (!((Boolean) e60.f46776d.m53280e()).booleanValue() || TextUtils.equals(this.f44428b.getPackageName(), "com.google.android.gms")) {
                ee0Var.mo47772o("/requestReload", he0Var);
            }
            String str = this.f44429c;
            C21183m1.m98902k("loadJavascriptEngine > javascriptPath: ".concat(String.valueOf(str)));
            if (str.endsWith(".js")) {
                C21183m1.m98902k("loadJavascriptEngine > Before newEngine.loadJavascript");
                ee0Var.mo48691n(str);
                C21183m1.m98902k("loadJavascriptEngine > After newEngine.loadJavascript");
            } else if (str.startsWith("<html>")) {
                C21183m1.m98902k("loadJavascriptEngine > Before newEngine.loadHtml");
                ee0Var.mo48682H(str);
                C21183m1.m98902k("loadJavascriptEngine > After newEngine.loadHtml");
            } else {
                C21183m1.m98902k("loadJavascriptEngine > Before newEngine.loadHtmlWrapper");
                ee0Var.mo48684J(str);
                C21183m1.m98902k("loadJavascriptEngine > After newEngine.loadHtmlWrapper");
            }
            C21183m1.m98902k("loadJavascriptEngine > Before calling ADMOB_UI_HANDLER.postDelayed");
            C21148d2.f102776l.postDelayed(new je0(this, af0Var, ee0Var, arrayList, jMo89628b), ((Integer) C19327a0.m93451c().m58502d(b40.f43864e)).intValue());
        } catch (Throwable th2) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Error creating webview.", th2);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43665S8)).booleanValue()) {
                af0Var.m57937d(th2, "SdkJavascriptFactory.loadJavascriptEngine.createJavascriptEngine");
                return;
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43699U8)).booleanValue()) {
                C19070s.m92446l().m57512m(th2, "SdkJavascriptFactory.loadJavascriptEngine");
                af0Var.m57936c();
            } else {
                C19070s.m92446l().m57511l(th2, "SdkJavascriptFactory.loadJavascriptEngine");
                af0Var.m57936c();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m46944e(vd0 vd0Var) {
        if (vd0Var.mo48685J0()) {
            this.f44435i = 1;
        }
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m46945f(af0 af0Var, final vd0 vd0Var, ArrayList arrayList, long j10) {
        C21183m1.m98902k("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Trying to acquire lock");
        synchronized (this.f44427a) {
            try {
                C21183m1.m98902k("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock acquired");
                if (af0Var.m57938e() != -1 && af0Var.m57938e() != 1) {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43665S8)).booleanValue()) {
                        af0Var.m57937d(new TimeoutException("Unable to receive /jsLoaded GMSG."), "SdkJavascriptFactory.loadJavascriptEngine.setLoadedListener");
                    } else {
                        af0Var.m57936c();
                    }
                    tf4 tf4Var = kq0.f51522f;
                    Objects.requireNonNull(vd0Var);
                    tf4Var.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.me0
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            vd0Var.mo48683I0();
                        }
                    });
                    String strValueOf = String.valueOf(C19327a0.m93451c().m58502d(b40.f43846d));
                    int iM57938e = af0Var.m57938e();
                    int i10 = this.f44435i;
                    String strValueOf2 = String.valueOf(arrayList.get(0));
                    long jMo89628b = C19070s.m92449o().mo89628b() - j10;
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 94 + String.valueOf(iM57938e).length() + 39 + String.valueOf(i10).length() + 57 + strValueOf2.length() + 42 + String.valueOf(jMo89628b).length() + 15);
                    sb2.append("Could not receive /jsLoaded in ");
                    sb2.append(strValueOf);
                    sb2.append(" ms. JS engine session reference status(onEngLoadedTimeout) is ");
                    sb2.append(iM57938e);
                    sb2.append(". Update status(onEngLoadedTimeout) is ");
                    sb2.append(i10);
                    sb2.append(". LoadNewJavascriptEngine(onEngLoadedTimeout) latency is ");
                    sb2.append(strValueOf2);
                    sb2.append(" ms. Total latency(onEngLoadedTimeout) is ");
                    sb2.append(jMo89628b);
                    sb2.append(" ms. Rejecting.");
                    C21183m1.m98902k(sb2.toString());
                    C21183m1.m98902k("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock released");
                    return;
                }
                C21183m1.m98902k("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock released, the promise is already settled");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object m46946g() {
        return this.f44427a;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ kb3 m46947h() {
        return this.f44431e;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ af0 m46948i() {
        return this.f44434h;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ void m46949j(af0 af0Var) {
        this.f44434h = af0Var;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int m46950k() {
        return this.f44435i;
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m46951l(int i10) {
        this.f44435i = i10;
    }
}
