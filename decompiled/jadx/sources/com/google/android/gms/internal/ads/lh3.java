package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
public final class lh3 {

    /* JADX INFO: renamed from: c */
    public static final lh3 f51989c = new lh3();

    /* JADX INFO: renamed from: a */
    public final ArrayList f51990a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final ArrayList f51991b = new ArrayList();

    /* JADX INFO: renamed from: a */
    public static lh3 m52285a() {
        return f51989c;
    }

    /* JADX INFO: renamed from: b */
    public final void m52286b(dg3 dg3Var) {
        this.f51990a.add(dg3Var);
    }

    /* JADX INFO: renamed from: c */
    public final void m52287c(dg3 dg3Var) {
        ArrayList arrayList = this.f51991b;
        boolean zM52291g = m52291g();
        arrayList.add(dg3Var);
        if (zM52291g) {
            return;
        }
        th3.m56143b().m56145d();
    }

    /* JADX INFO: renamed from: d */
    public final void m52288d(dg3 dg3Var) {
        ArrayList arrayList = this.f51990a;
        boolean zM52291g = m52291g();
        arrayList.remove(dg3Var);
        this.f51991b.remove(dg3Var);
        if (!zM52291g || m52291g()) {
            return;
        }
        th3.m56143b().m56146e();
    }

    /* JADX INFO: renamed from: e */
    public final Collection m52289e() {
        return Collections.unmodifiableCollection(this.f51990a);
    }

    /* JADX INFO: renamed from: f */
    public final Collection m52290f() {
        return Collections.unmodifiableCollection(this.f51991b);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m52291g() {
        return this.f51991b.size() > 0;
    }
}
