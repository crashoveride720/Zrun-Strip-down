package com.google.android.gms.internal.ads;

import ae.C0186f;
import ae.C0195o;
import ae.C0198r;
import ae.C0199s;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p518og.InterfaceFutureC16850n;
import p641te.C18881c;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;
import p781zd.C21183m1;
import p781zd.C21199r1;
import p781zd.InterfaceC21190o1;
import se.C18476o;

/* JADX INFO: loaded from: classes4.dex */
public final class wp0 {

    /* JADX INFO: renamed from: a */
    public final Object f59209a = new Object();

    /* JADX INFO: renamed from: b */
    public final C21199r1 f59210b;

    /* JADX INFO: renamed from: c */
    public final bq0 f59211c;

    /* JADX INFO: renamed from: d */
    public boolean f59212d;

    /* JADX INFO: renamed from: e */
    public Context f59213e;

    /* JADX INFO: renamed from: f */
    public VersionInfoParcel f59214f;

    /* JADX INFO: renamed from: g */
    public String f59215g;

    /* JADX INFO: renamed from: h */
    public g40 f59216h;

    /* JADX INFO: renamed from: i */
    public j22 f59217i;

    /* JADX INFO: renamed from: j */
    public Boolean f59218j;

    /* JADX INFO: renamed from: k */
    public final AtomicInteger f59219k;

    /* JADX INFO: renamed from: l */
    public final AtomicInteger f59220l;

    /* JADX INFO: renamed from: m */
    public final vp0 f59221m;

    /* JADX INFO: renamed from: n */
    public final Object f59222n;

    /* JADX INFO: renamed from: o */
    public InterfaceFutureC16850n f59223o;

    /* JADX INFO: renamed from: p */
    public final AtomicBoolean f59224p;

    /* JADX INFO: renamed from: q */
    public final AtomicBoolean f59225q;

    public wp0() {
        C21199r1 c21199r1 = new C21199r1();
        this.f59210b = c21199r1;
        this.f59211c = new bq0(C19466x.m93627f(), c21199r1);
        this.f59212d = false;
        this.f59216h = null;
        this.f59217i = null;
        this.f59218j = null;
        this.f59219k = new AtomicInteger(0);
        this.f59220l = new AtomicInteger(0);
        this.f59221m = new vp0(null);
        this.f59222n = new Object();
        this.f59224p = new AtomicBoolean();
        this.f59225q = new AtomicBoolean(false);
    }

    /* JADX INFO: renamed from: A */
    public final j22 m57496A() {
        return this.f59217i;
    }

    /* JADX INFO: renamed from: B */
    public final ActivityManager.MemoryInfo m57497B() {
        return C0186f.m859p(this.f59213e);
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ ArrayList m57498C() {
        Context contextM51863a = km0.m51863a(this.f59213e);
        ArrayList arrayList = new ArrayList();
        try {
            PackageInfo packageInfoM91787f = C18881c.m91789a(contextM51863a).m91787f(contextM51863a.getApplicationInfo().packageName, 4096);
            if (packageInfoM91787f.requestedPermissions != null && packageInfoM91787f.requestedPermissionsFlags != null) {
                int i10 = 0;
                while (true) {
                    String[] strArr = packageInfoM91787f.requestedPermissions;
                    if (i10 >= strArr.length) {
                        break;
                    }
                    if ((packageInfoM91787f.requestedPermissionsFlags[i10] & 2) != 0) {
                        arrayList.add(strArr[i10]);
                    }
                    i10++;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ Object m57499D() {
        return this.f59209a;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context m57500a() {
        return this.f59213e;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VersionInfoParcel m57501b() {
        return this.f59214f;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ g40 m57502c() {
        return this.f59216h;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AtomicBoolean m57503d() {
        return this.f59224p;
    }

    /* JADX INFO: renamed from: e */
    public final g40 m57504e() {
        g40 g40Var;
        synchronized (this.f59209a) {
            g40Var = this.f59216h;
        }
        return g40Var;
    }

    /* JADX INFO: renamed from: f */
    public final void m57505f(Boolean bool) {
        synchronized (this.f59209a) {
            this.f59218j = bool;
        }
    }

    /* JADX INFO: renamed from: g */
    public final Boolean m57506g() {
        Boolean bool;
        synchronized (this.f59209a) {
            bool = this.f59218j;
        }
        return bool;
    }

    /* JADX INFO: renamed from: h */
    public final void m57507h() {
        this.f59221m.m57135a();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m57508i(boolean z10) {
        return this.f59225q.getAndSet(true);
    }

    /* JADX INFO: renamed from: j */
    public final void m57509j(Context context, VersionInfoParcel versionInfoParcel, j22 j22Var) {
        g40 g40Var;
        synchronized (this.f59209a) {
            try {
                if (!this.f59212d) {
                    this.f59213e = context.getApplicationContext();
                    this.f59214f = versionInfoParcel;
                    C19070s.m92445k().m52517b(this.f59211c);
                    this.f59210b.mo98928g(this.f59213e);
                    al0.m46324d(this.f59213e, this.f59214f);
                    this.f59217i = j22Var;
                    C19070s.m92451q();
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43625Q2)).booleanValue()) {
                        g40Var = new g40();
                    } else {
                        C21183m1.m98902k("CsiReporterFactory: CSI is not enabled. No CSI reporter created.");
                        g40Var = null;
                    }
                    this.f59216h = g40Var;
                    if (g40Var != null) {
                        nq0.m53596a(new sp0(this).mo54002b(), "AppState.registerCsiReporter", kq0.f51524h);
                    }
                    Context context2 = this.f59213e;
                    if (C18476o.m89658c()) {
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43717V9)).booleanValue()) {
                            try {
                                ((ConnectivityManager) context2.getSystemService("connectivity")).registerDefaultNetworkCallback(new tp0(this));
                            } catch (RuntimeException e10) {
                                int i10 = C21183m1.f102850b;
                                C0195o.m908g("Failed to register network callback", e10);
                                this.f59224p.set(true);
                            }
                        }
                    }
                    this.f59212d = true;
                    m57521v();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43757Xf)).booleanValue()) {
            return;
        }
        C19070s.m92441g().m98852P(context, versionInfoParcel.afmaVersion);
    }

    /* JADX INFO: renamed from: k */
    public final Resources m57510k() {
        if (this.f59214f.isClientJar) {
            return this.f59213e.getResources();
        }
        try {
            boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43482Hc)).booleanValue();
            Context context = this.f59213e;
            if (zBooleanValue) {
                return C0199s.m916b(context).getResources();
            }
            C0199s.m916b(context).getResources();
            return null;
        } catch (C0198r e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Cannot load resource from dynamite apk or local jar", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m57511l(Throwable th2, String str) {
        al0.m46324d(this.f59213e, this.f59214f).mo46331b(th2, str);
    }

    /* JADX INFO: renamed from: m */
    public final void m57512m(Throwable th2, String str) {
        al0.m46324d(this.f59213e, this.f59214f).mo46330a(th2, str, ((Double) o60.f53695f.m53280e()).floatValue());
    }

    /* JADX INFO: renamed from: n */
    public final void m57513n(Throwable th2, String str) {
        al0.m46326f(this.f59213e, this.f59214f).mo46331b(th2, str);
    }

    /* JADX INFO: renamed from: o */
    public final void m57514o() {
        this.f59219k.incrementAndGet();
    }

    /* JADX INFO: renamed from: p */
    public final void m57515p() {
        this.f59219k.decrementAndGet();
    }

    /* JADX INFO: renamed from: q */
    public final int m57516q() {
        return this.f59219k.get();
    }

    /* JADX INFO: renamed from: r */
    public final void m57517r() {
        this.f59220l.incrementAndGet();
    }

    /* JADX INFO: renamed from: s */
    public final int m57518s() {
        return this.f59220l.get();
    }

    /* JADX INFO: renamed from: t */
    public final InterfaceC21190o1 m57519t() {
        C21199r1 c21199r1;
        synchronized (this.f59209a) {
            c21199r1 = this.f59210b;
        }
        return c21199r1;
    }

    /* JADX INFO: renamed from: u */
    public final Context m57520u() {
        return this.f59213e;
    }

    /* JADX INFO: renamed from: v */
    public final InterfaceFutureC16850n m57521v() {
        if (this.f59213e != null) {
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43797a4)).booleanValue()) {
                synchronized (this.f59222n) {
                    try {
                        InterfaceFutureC16850n interfaceFutureC16850n = this.f59223o;
                        if (interfaceFutureC16850n != null) {
                            return interfaceFutureC16850n;
                        }
                        InterfaceFutureC16850n interfaceFutureC16850nSubmit = kq0.f51517a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.up0
                            @Override // java.util.concurrent.Callable
                            public final /* synthetic */ Object call() {
                                return this.f58036a.m57498C();
                            }
                        });
                        this.f59223o = interfaceFutureC16850nSubmit;
                        return interfaceFutureC16850nSubmit;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        return jf4.m51318a(new ArrayList());
    }

    /* JADX INFO: renamed from: w */
    public final bq0 m57522w() {
        return this.f59211c;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m57523x(Context context) {
        if (C18476o.m89658c()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43717V9)).booleanValue()) {
                return this.f59224p.get();
            }
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: y */
    public final void m57524y(String str) {
        this.f59215g = str;
    }

    /* JADX INFO: renamed from: z */
    public final String m57525z() {
        return this.f59215g;
    }
}
