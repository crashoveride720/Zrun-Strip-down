package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import p518og.InterfaceFutureC16850n;
import p614rp.C18246q0;

/* JADX INFO: loaded from: classes4.dex */
public final class ms3 {

    /* JADX INFO: renamed from: a */
    public final lh5 f52822a;

    /* JADX INFO: renamed from: b */
    public final lh5 f52823b;

    /* JADX INFO: renamed from: c */
    public final lh5 f52824c;

    /* JADX INFO: renamed from: d */
    public final lh5 f52825d;

    /* JADX INFO: renamed from: e */
    public final ExecutorService f52826e;

    /* JADX INFO: renamed from: f */
    public final a34 f52827f;

    /* JADX INFO: renamed from: g */
    public final int f52828g;

    public ms3(lh5 lh5Var, lh5 lh5Var2, lh5 lh5Var3, lh5 lh5Var4, np3 np3Var, ExecutorService executorService, a34 a34Var) {
        this.f52822a = lh5Var;
        this.f52823b = lh5Var2;
        this.f52824c = lh5Var3;
        this.f52825d = lh5Var4;
        this.f52826e = executorService;
        this.f52827f = a34Var;
        this.f52828g = np3Var.m53578t0();
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ a34 m53108a() {
        return this.f52827f;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n m53109b(int i10, boolean z10) {
        InterfaceFutureC16850n interfaceFutureC16850nM53111d = m53111d(i10);
        return (!z10 || i10 == this.f52828g) ? interfaceFutureC16850nM53111d : (ze4) jf4.m51327j((ze4) jf4.m51324g(ze4.m58686C(interfaceFutureC16850nM53111d), Throwable.class, new x54() { // from class: com.google.android.gms.internal.ads.ls3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return null;
            }
        }, ag4.m46226a()), new hs3(this), ag4.m46226a());
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ fs3 m53110c(int i10) {
        int i11 = i10 - 1;
        if (i11 == 1) {
            return (fs3) this.f52822a.m52294p();
        }
        if (i11 == 2) {
            return (fs3) this.f52823b.m52294p();
        }
        if (i11 == 3) {
            return (fs3) this.f52824c.m52294p();
        }
        if (i11 == 4) {
            return (fs3) this.f52825d.m52294p();
        }
        C18246q0.m88765a();
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int m53112e() {
        return this.f52828g;
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final InterfaceFutureC16850n m53111d(final int i10) {
        return (ze4) jf4.m51327j(ze4.m58686C(jf4.m51321d(new Callable() { // from class: com.google.android.gms.internal.ads.is3
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f50049a.m53110c(i10);
            }
        }, this.f52826e)), new pe4() { // from class: com.google.android.gms.internal.ads.js3
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                final fs3 fs3Var = (fs3) obj;
                return jf4.m51328k(fs3Var.mo46679p(), new x54() { // from class: com.google.android.gms.internal.ads.ks3
                    @Override // com.google.android.gms.internal.ads.x54
                    public final /* synthetic */ Object apply(Object obj2) {
                        return fs3Var;
                    }
                }, ag4.m46226a());
            }
        }, ag4.m46226a());
    }
}
