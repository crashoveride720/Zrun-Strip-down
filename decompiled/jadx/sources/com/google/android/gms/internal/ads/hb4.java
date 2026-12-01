package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class hb4 implements Comparator {
    /* JADX INFO: renamed from: b */
    public static hb4 m50298b() {
        return fb4.f47455a;
    }

    /* JADX INFO: renamed from: c */
    public static hb4 m50299c(Comparator comparator) {
        return new u84(comparator);
    }

    /* JADX INFO: renamed from: a */
    public hb4 mo49166a() {
        return new rb4(this);
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);

    /* JADX INFO: renamed from: d */
    public final hb4 m50300d(x54 x54Var) {
        return new f84(x54Var, this);
    }
}
