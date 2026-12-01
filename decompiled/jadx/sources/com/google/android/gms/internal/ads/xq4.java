package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class xq4 {

    /* JADX INFO: renamed from: b */
    public static final xq4 f59850b = new xq4();

    /* JADX INFO: renamed from: a */
    public final AtomicReference f59851a;

    public xq4() {
        byte[] bArr = null;
        this.f59851a = new AtomicReference(new ur4(new rr4(bArr), bArr));
    }

    /* JADX INFO: renamed from: a */
    public static xq4 m57946a() {
        return f59850b;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m57947b(qr4 qr4Var) throws GeneralSecurityException {
        AtomicReference atomicReference = this.f59851a;
        byte[] bArr = null;
        rr4 rr4Var = new rr4((ur4) atomicReference.get(), bArr);
        rr4Var.m55287a(qr4Var);
        atomicReference.set(new ur4(rr4Var, bArr));
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m57948c(wr4 wr4Var) throws GeneralSecurityException {
        AtomicReference atomicReference = this.f59851a;
        byte[] bArr = null;
        rr4 rr4Var = new rr4((ur4) atomicReference.get(), bArr);
        rr4Var.m55288b(wr4Var);
        atomicReference.set(new ur4(rr4Var, bArr));
    }

    /* JADX INFO: renamed from: d */
    public final Object m57949d(gh4 gh4Var, Class cls) throws GeneralSecurityException {
        return ((ur4) this.f59851a.get()).m56677a(gh4Var, cls);
    }

    /* JADX INFO: renamed from: e */
    public final Object m57950e(th4 th4Var, Class cls) throws GeneralSecurityException {
        return ((ur4) this.f59851a.get()).m56678b(th4Var, cls);
    }
}
