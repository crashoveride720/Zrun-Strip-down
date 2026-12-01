package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class sb4 extends h74 {

    /* JADX INFO: renamed from: c */
    public final Iterator f56331c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Set f56332d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Set f56333e;

    public sb4(tb4 tb4Var, Set set, Set set2) {
        this.f56332d = set;
        this.f56333e = set2;
        Objects.requireNonNull(tb4Var);
        this.f56331c = set.iterator();
    }

    @Override // com.google.android.gms.internal.ads.h74
    /* JADX INFO: renamed from: a */
    public final Object mo46898a() {
        Set set;
        Object next;
        do {
            Iterator it = this.f56331c;
            if (!it.hasNext()) {
                m50193b();
                return null;
            }
            set = this.f56333e;
            next = it.next();
        } while (!set.contains(next));
        return next;
    }
}
