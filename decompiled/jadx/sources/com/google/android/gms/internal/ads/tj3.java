package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Map;
import java.util.concurrent.Executor;
import p306ef.AbstractC13350i;
import p306ef.C13351j;
import p306ef.InterfaceC13340b;

/* JADX INFO: loaded from: classes4.dex */
public class tj3 {

    /* JADX INFO: renamed from: e */
    public static volatile int f57045e = 1;

    /* JADX INFO: renamed from: a */
    public final Context f57046a;

    /* JADX INFO: renamed from: b */
    public final Executor f57047b;

    /* JADX INFO: renamed from: c */
    public final AbstractC13350i f57048c;

    /* JADX INFO: renamed from: d */
    public final boolean f57049d;

    public tj3(Context context, Executor executor, AbstractC13350i abstractC13350i, boolean z10) {
        this.f57046a = context;
        this.f57047b = executor;
        this.f57048c = abstractC13350i;
        this.f57049d = z10;
    }

    /* JADX INFO: renamed from: a */
    public static tj3 m56153a(final Context context, Executor executor, boolean z10) {
        final C13351j c13351j = new C13351j();
        if (z10) {
            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.pj3
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    int i10 = tj3.f57045e;
                    c13351j.m71778c(ol3.m53930b(context, "GLAS", null));
                }
            });
        } else {
            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.rj3
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    int i10 = tj3.f57045e;
                    c13351j.m71778c(ol3.m53931c());
                }
            });
        }
        return new tj3(context, executor, c13351j.m71776a(), z10);
    }

    /* JADX INFO: renamed from: g */
    public static void m56154g(int i10) {
        f57045e = i10;
    }

    /* JADX INFO: renamed from: b */
    public AbstractC13350i mo56155b(int i10, long j10) {
        return m56160h(i10, j10, null, null, null, null);
    }

    /* JADX INFO: renamed from: c */
    public AbstractC13350i mo56156c(int i10, long j10, Exception exc) {
        return m56160h(i10, j10, exc, null, null, null);
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC13350i m56157d(int i10, long j10, String str, Map map) {
        return m56160h(i10, j10, null, str, null, null);
    }

    /* JADX INFO: renamed from: e */
    public AbstractC13350i mo56158e(int i10, String str) {
        return m56160h(i10, 0L, null, null, null, str);
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC13350i m56159f(int i10, long j10, String str) {
        return m56160h(i10, j10, null, null, null, str);
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC13350i m56160h(final int i10, long j10, Exception exc, String str, Map map, String str2) {
        if (!this.f57049d) {
            return this.f57048c.mo71758f(this.f57047b, new InterfaceC13340b() { // from class: com.google.android.gms.internal.ads.sj3
                @Override // p306ef.InterfaceC13340b
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Object mo54717a(AbstractC13350i abstractC13350i) {
                    return new Boolean(abstractC13350i.mo71765m());
                }
            });
        }
        Context context = this.f57046a;
        final C9645xn c9645xnM47171f0 = C8827bo.m47171f0();
        c9645xnM47171f0.m57900A(context.getPackageName());
        c9645xnM47171f0.m57901B(j10);
        c9645xnM47171f0.m57906G(f57045e);
        if (exc != null) {
            Object obj = d74.f45769a;
            StringWriter stringWriter = new StringWriter();
            exc.printStackTrace(new PrintWriter(stringWriter));
            c9645xnM47171f0.m57902C(stringWriter.toString());
            c9645xnM47171f0.m57903D(exc.getClass().getName());
        }
        if (str2 != null) {
            c9645xnM47171f0.m57904E(str2);
        }
        if (str != null) {
            c9645xnM47171f0.m57905F(str);
        }
        return this.f57048c.mo71758f(this.f57047b, new InterfaceC13340b() { // from class: com.google.android.gms.internal.ads.qj3
            @Override // p306ef.InterfaceC13340b
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object mo54717a(AbstractC13350i abstractC13350i) {
                int i11 = tj3.f57045e;
                if (!abstractC13350i.mo71765m()) {
                    return Boolean.FALSE;
                }
                int i12 = i10;
                nl3 nl3VarM53932a = ((ol3) abstractC13350i.mo71762j()).m53932a(((C8827bo) c9645xnM47171f0.m48133v()).m51687e());
                nl3VarM53932a.m53514c(i12);
                nl3VarM53932a.m53512a();
                return Boolean.TRUE;
            }
        });
    }
}
