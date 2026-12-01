package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class o04 implements i04 {

    /* JADX INFO: renamed from: a */
    public final ey3 f53604a;

    /* JADX INFO: renamed from: b */
    public final ExecutorService f53605b;

    /* JADX INFO: renamed from: c */
    public final a34 f53606c;

    public o04(ey3 ey3Var, ExecutorService executorService, a34 a34Var) {
        this.f53604a = ey3Var;
        this.f53605b = executorService;
        this.f53606c = a34Var;
    }

    @Override // com.google.android.gms.internal.ads.h04
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo50137a(final es3 es3Var, final byte[] bArr, final byte[] bArr2) {
        InterfaceFutureC16850n interfaceFutureC16850nM51321d = jf4.m51321d(new Callable() { // from class: com.google.android.gms.internal.ads.m04
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                this.f52356a.m53698f(es3Var, bArr, bArr2);
                return null;
            }
        }, this.f53605b);
        this.f53606c.m46009e(15321, interfaceFutureC16850nM51321d);
        return interfaceFutureC16850nM51321d;
    }

    @Override // com.google.android.gms.internal.ads.h04
    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n mo50138b(final es3 es3Var, final byte[] bArr) {
        InterfaceFutureC16850n interfaceFutureC16850nM51321d = jf4.m51321d(new Callable() { // from class: com.google.android.gms.internal.ads.l04
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                this.f51771a.m53697e(es3Var, bArr);
                return null;
            }
        }, this.f53605b);
        this.f53606c.m46009e(15305, interfaceFutureC16850nM51321d);
        return interfaceFutureC16850nM51321d;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ es3 m53695c() {
        es3 es3VarM48974c = this.f53604a.m48974c(1);
        return es3VarM48974c == null ? es3.m48838m0() : es3VarM48974c;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ dl3 m53696d() {
        return this.f53604a.m48973b(1);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Void m53697e(es3 es3Var, byte[] bArr) {
        this.f53604a.m48972a(es3Var, null, bArr);
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Void m53698f(es3 es3Var, byte[] bArr, byte[] bArr2) {
        this.f53604a.m48972a(es3Var, bArr, bArr2);
        return null;
    }

    @Override // com.google.android.gms.internal.ads.i04
    /* JADX INFO: renamed from: i */
    public final InterfaceFutureC16850n mo50545i() {
        InterfaceFutureC16850n interfaceFutureC16850nM51321d = jf4.m51321d(new Callable() { // from class: com.google.android.gms.internal.ads.k04
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f51079a.m53696d();
            }
        }, this.f53605b);
        this.f53606c.m46009e(15314, interfaceFutureC16850nM51321d);
        return interfaceFutureC16850nM51321d;
    }

    @Override // com.google.android.gms.internal.ads.h04
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo50139k() {
        return jf4.m51318a(Boolean.TRUE);
    }

    @Override // com.google.android.gms.internal.ads.h04
    /* JADX INFO: renamed from: p */
    public final InterfaceFutureC16850n mo50140p() {
        InterfaceFutureC16850n interfaceFutureC16850nM51321d = jf4.m51321d(new Callable() { // from class: com.google.android.gms.internal.ads.n04
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f53057a.m53695c();
            }
        }, this.f53605b);
        this.f53606c.m46009e(15302, interfaceFutureC16850nM51321d);
        return interfaceFutureC16850nM51321d;
    }
}
