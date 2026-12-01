package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class cu0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f45535a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public long f45536b;

    /* JADX INFO: renamed from: a */
    public final long m47941a() {
        Iterator it = this.f45535a.iterator();
        while (it.hasNext()) {
            for (Map.Entry entry : ((i95) it.next()).mo46820I0().entrySet()) {
                try {
                    if ("content-length".equalsIgnoreCase((String) entry.getKey())) {
                        this.f45536b = Math.max(this.f45536b, Long.parseLong((String) ((List) entry.getValue()).get(0)));
                    }
                } catch (RuntimeException unused) {
                }
            }
            it.remove();
        }
        return this.f45536b;
    }

    /* JADX INFO: renamed from: b */
    public final void m47942b(i95 i95Var) {
        this.f45535a.add(i95Var);
    }
}
