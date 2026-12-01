package com.google.android.gms.internal.ads;

import java.util.Objects;
import retrofit2.C18109a0;

/* JADX INFO: loaded from: classes4.dex */
public final class u75 extends v75 {

    /* JADX INFO: renamed from: a */
    public int f57812a;

    /* JADX INFO: renamed from: b */
    public final int f57813b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ c85 f57814c;

    public u75(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.f57814c = c85Var;
        this.f57812a = 0;
        this.f57813b = c85Var.mo46096o();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f57812a < this.f57813b;
    }

    @Override // com.google.android.gms.internal.ads.x75
    /* JADX INFO: renamed from: k */
    public final byte mo48151k() {
        int i10 = this.f57812a;
        if (i10 < this.f57813b) {
            this.f57812a = i10 + 1;
            return this.f57814c.mo46095m(i10);
        }
        C18109a0.m88300a();
        return (byte) 0;
    }
}
