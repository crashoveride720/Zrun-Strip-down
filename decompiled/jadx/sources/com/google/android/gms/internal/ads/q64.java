package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class q64 implements Iterable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CharSequence f54848a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ w64 f54849b;

    public q64(w64 w64Var, CharSequence charSequence) {
        this.f54848a = charSequence;
        Objects.requireNonNull(w64Var);
        this.f54849b = w64Var;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f54849b.m57269h(this.f54848a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        a64.m46044b(sb2, this, ", ");
        sb2.append(']');
        return sb2.toString();
    }
}
