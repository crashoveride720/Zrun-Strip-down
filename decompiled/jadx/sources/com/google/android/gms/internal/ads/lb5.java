package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Objects;
import retrofit2.C18109a0;

/* JADX INFO: loaded from: classes4.dex */
public final class lb5 implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f51932a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ nb5 f51933b;

    public /* synthetic */ lb5(nb5 nb5Var, byte[] bArr) {
        Objects.requireNonNull(nb5Var);
        this.f51933b = nb5Var;
        this.f51932a = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        nb5 nb5Var = this.f51933b;
        nb5Var.m53375d();
        return this.f51932a + 1 < nb5Var.m53378i();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        nb5 nb5Var = this.f51933b;
        nb5Var.m53375d();
        if (!hasNext()) {
            C18109a0.m88300a();
            return null;
        }
        int i10 = this.f51932a + 1;
        this.f51932a = i10;
        return (kb5) nb5Var.m53377f()[i10];
    }
}
