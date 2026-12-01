package com.google.android.gms.internal.ads;

import java.util.Objects;
import retrofit2.C18109a0;

/* JADX INFO: loaded from: classes4.dex */
public final class db5 extends v75 {

    /* JADX INFO: renamed from: a */
    public final fb5 f45837a;

    /* JADX INFO: renamed from: b */
    public x75 f45838b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ gb5 f45839c;

    public db5(gb5 gb5Var) {
        Objects.requireNonNull(gb5Var);
        this.f45839c = gb5Var;
        this.f45837a = new fb5(gb5Var, null);
        this.f45838b = m48150a();
    }

    /* JADX INFO: renamed from: a */
    public final x75 m48150a() {
        fb5 fb5Var = this.f45837a;
        if (fb5Var.hasNext()) {
            return fb5Var.next().iterator();
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f45838b != null;
    }

    @Override // com.google.android.gms.internal.ads.x75
    /* JADX INFO: renamed from: k */
    public final byte mo48151k() {
        x75 x75Var = this.f45838b;
        if (x75Var == null) {
            C18109a0.m88300a();
            return (byte) 0;
        }
        byte bMo48151k = x75Var.mo48151k();
        if (!this.f45838b.hasNext()) {
            this.f45838b = m48150a();
        }
        return bMo48151k;
    }
}
