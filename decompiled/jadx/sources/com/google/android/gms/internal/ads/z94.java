package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public class z94<K, V> extends u94<K, V> implements va4<K, V> {

    /* JADX INFO: renamed from: f */
    public final transient w94<V> f60930f;

    /* JADX INFO: renamed from: g */
    public transient w94 f60931g;

    public z94(p94 p94Var, int i10, Comparator comparator) {
        super(p94Var, i10);
        this.f60930f = pb4.f54366i;
    }

    /* JADX INFO: renamed from: h */
    public final w94 m58575h() {
        w94 w94Var = this.f60931g;
        if (w94Var != null) {
            return w94Var;
        }
        y94 y94Var = new y94(this);
        this.f60931g = y94Var;
        return y94Var;
    }
}
