package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class z93 {

    /* JADX INFO: renamed from: a */
    public final Object f60924a;

    /* JADX INFO: renamed from: b */
    public final String f60925b;

    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n f60926c;

    /* JADX INFO: renamed from: d */
    public final List f60927d;

    /* JADX INFO: renamed from: e */
    public final InterfaceFutureC16850n f60928e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ aa3 f60929f;

    public z93(aa3 aa3Var, Object obj, String str, InterfaceFutureC16850n interfaceFutureC16850n, List list, InterfaceFutureC16850n interfaceFutureC16850n2) {
        Objects.requireNonNull(aa3Var);
        this.f60929f = aa3Var;
        this.f60924a = obj;
        this.f60925b = str;
        this.f60926c = interfaceFutureC16850n;
        this.f60927d = list;
        this.f60928e = interfaceFutureC16850n2;
    }

    /* JADX INFO: renamed from: a */
    public final z93 m58565a(String str) {
        return new z93(this.f60929f, this.f60924a, str, this.f60926c, this.f60927d, this.f60928e);
    }

    /* JADX INFO: renamed from: b */
    public final z93 m58566b(final h93 h93Var) {
        return m58567c(new pe4() { // from class: com.google.android.gms.internal.ads.y93
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return jf4.m51318a(h93Var.mo48183a(obj));
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final z93 m58567c(pe4 pe4Var) {
        return m58568d(pe4Var, this.f60929f.m46131e());
    }

    /* JADX INFO: renamed from: d */
    public final z93 m58568d(pe4 pe4Var, Executor executor) {
        return new z93(this.f60929f, this.f60924a, this.f60925b, this.f60926c, this.f60927d, jf4.m51327j(this.f60928e, pe4Var, executor));
    }

    /* JADX INFO: renamed from: e */
    public final z93 m58569e(final InterfaceFutureC16850n interfaceFutureC16850n) {
        return m58568d(new pe4() { // from class: com.google.android.gms.internal.ads.v93
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return interfaceFutureC16850n;
            }
        }, kq0.f51524h);
    }

    /* JADX INFO: renamed from: f */
    public final z93 m58570f(Class cls, final h93 h93Var) {
        return m58571g(cls, new pe4(h93Var) { // from class: com.google.android.gms.internal.ads.w93
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return jf4.m51318a("");
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public final z93 m58571g(Class cls, pe4 pe4Var) {
        aa3 aa3Var = this.f60929f;
        tf4 tf4VarM46131e = aa3Var.m46131e();
        return new z93(aa3Var, this.f60924a, this.f60925b, this.f60926c, this.f60927d, jf4.m51325h(this.f60928e, cls, pe4Var, tf4VarM46131e));
    }

    /* JADX INFO: renamed from: h */
    public final z93 m58572h(long j10, TimeUnit timeUnit) {
        aa3 aa3Var = this.f60929f;
        ScheduledExecutorService scheduledExecutorServiceM46132f = aa3Var.m46132f();
        return new z93(aa3Var, this.f60924a, this.f60925b, this.f60926c, this.f60927d, jf4.m51326i(this.f60928e, j10, timeUnit, scheduledExecutorServiceM46132f));
    }

    /* JADX INFO: renamed from: i */
    public final p93 m58573i() {
        Object obj = this.f60924a;
        String strMo46130c = this.f60925b;
        if (strMo46130c == null) {
            strMo46130c = this.f60929f.mo46130c(obj);
        }
        final p93 p93Var = new p93(obj, strMo46130c, this.f60928e);
        this.f60929f.m46133g().mo46896X(p93Var);
        InterfaceFutureC16850n interfaceFutureC16850n = this.f60926c;
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.x93
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f59667a.f60929f.m46133g().mo46895U(p93Var);
            }
        };
        tf4 tf4Var = kq0.f51524h;
        interfaceFutureC16850n.mo245e(runnable, tf4Var);
        jf4.m51336s(p93Var, new u93(this, p93Var), tf4Var);
        return p93Var;
    }

    /* JADX INFO: renamed from: j */
    public final z93 m58574j(Object obj) {
        return this.f60929f.m46128a(obj, m58573i());
    }

    public /* synthetic */ z93(aa3 aa3Var, Object obj, String str, InterfaceFutureC16850n interfaceFutureC16850n, List list, InterfaceFutureC16850n interfaceFutureC16850n2, byte[] bArr) {
        this(aa3Var, obj, null, interfaceFutureC16850n, list, interfaceFutureC16850n2);
    }
}
