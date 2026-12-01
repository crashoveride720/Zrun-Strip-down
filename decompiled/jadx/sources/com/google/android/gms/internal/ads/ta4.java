package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ta4 extends AbstractMap {

    /* JADX INFO: renamed from: a */
    public transient Set f56912a;

    /* JADX INFO: renamed from: b */
    public transient Collection f56913b;

    /* JADX INFO: renamed from: a */
    public abstract Set mo53302a();

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f56912a;
        if (set != null) {
            return set;
        }
        Set setMo53302a = mo53302a();
        this.f56912a = setMo53302a;
        return setMo53302a;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.f56913b;
        if (collection != null) {
            return collection;
        }
        sa4 sa4Var = new sa4(this);
        this.f56913b = sa4Var;
        return sa4Var;
    }
}
