package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class pt0 implements Iterable {

    /* JADX INFO: renamed from: a */
    public final List f54642a = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final boolean m54379e(is0 is0Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterator();
        while (it.hasNext()) {
            ot0 ot0Var = (ot0) it.next();
            if (ot0Var.f54044c == is0Var) {
                arrayList.add(ot0Var);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((ot0) it2.next()).f54045d.mo46578l();
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final ot0 m54380g(is0 is0Var) {
        Iterator it = iterator();
        while (it.hasNext()) {
            ot0 ot0Var = (ot0) it.next();
            if (ot0Var.f54044c == is0Var) {
                return ot0Var;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final void m54381h(ot0 ot0Var) {
        this.f54642a.add(ot0Var);
    }

    /* JADX INFO: renamed from: i */
    public final void m54382i(ot0 ot0Var) {
        this.f54642a.remove(ot0Var);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f54642a.iterator();
    }
}
