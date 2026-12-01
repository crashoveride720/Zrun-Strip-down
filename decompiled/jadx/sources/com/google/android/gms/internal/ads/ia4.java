package com.google.android.gms.internal.ads;

import java.util.ListIterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ia4 extends bc4 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ja4 f49818b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia4(ja4 ja4Var, ListIterator listIterator) {
        super(listIterator);
        Objects.requireNonNull(ja4Var);
        this.f49818b = ja4Var;
    }

    @Override // com.google.android.gms.internal.ads.ac4
    /* JADX INFO: renamed from: a */
    public final Object mo46168a(Object obj) {
        return this.f49818b.f50694b.apply(obj);
    }
}
