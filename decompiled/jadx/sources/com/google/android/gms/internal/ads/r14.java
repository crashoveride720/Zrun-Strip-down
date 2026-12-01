package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class r14 {

    /* JADX INFO: renamed from: a */
    public final Set f55294a;

    /* JADX INFO: renamed from: b */
    public final l24 f55295b;

    public r14(l24 l24Var, Set set) {
        this.f55294a = set;
        this.f55295b = l24Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m54914a(List list) {
        this.f55295b.m52128d(list);
    }

    /* JADX INFO: renamed from: b */
    public final Map m54915b() {
        HashMap map = new HashMap();
        Iterator it = this.f55294a.iterator();
        while (it.hasNext()) {
            ((t14) it.next()).mo49040b(map);
        }
        return map;
    }

    /* JADX INFO: renamed from: c */
    public final Map m54916c(Context context, View view) {
        HashMap map = new HashMap();
        Iterator it = this.f55294a.iterator();
        while (it.hasNext()) {
            ((t14) it.next()).mo49041c(map, context, view);
        }
        return map;
    }

    /* JADX INFO: renamed from: d */
    public final Map m54917d() {
        HashMap map = new HashMap();
        Iterator it = this.f55294a.iterator();
        while (it.hasNext()) {
            ((t14) it.next()).mo49039a(map);
        }
        return map;
    }
}
