package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class jb4 extends m94 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ kb4 f50708c;

    public jb4(kb4 kb4Var) {
        Objects.requireNonNull(kb4Var);
        this.f50708c = kb4Var;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        kb4 kb4Var = this.f50708c;
        g64.m49641l(i10, kb4Var.m51765J(), "index");
        int i11 = i10 + i10;
        Object obj = kb4Var.m51764I()[i11];
        Objects.requireNonNull(obj);
        Object obj2 = kb4Var.m51764I()[i11 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: m */
    public final boolean mo50275m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f50708c.m51765J();
    }
}
