package com.google.android.gms.internal.ads;

import java.util.ListIterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ka4 extends bc4 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ na4 f51274b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka4(na4 na4Var, ListIterator listIterator) {
        super(listIterator);
        Objects.requireNonNull(na4Var);
        this.f51274b = na4Var;
    }

    @Override // com.google.android.gms.internal.ads.ac4
    /* JADX INFO: renamed from: a */
    public final Object mo46168a(Object obj) {
        return this.f51274b.f53230b.apply(obj);
    }
}
