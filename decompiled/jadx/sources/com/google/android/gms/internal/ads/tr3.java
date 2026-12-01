package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class tr3 {

    /* JADX INFO: renamed from: a */
    public final lh5 f57342a;

    /* JADX INFO: renamed from: b */
    public final lh5 f57343b;

    /* JADX INFO: renamed from: c */
    public final ExecutorService f57344c;

    /* JADX INFO: renamed from: d */
    public final lh5 f57345d;

    /* JADX INFO: renamed from: e */
    public InterfaceFutureC16850n f57346e = null;

    public tr3(lh5 lh5Var, lh5 lh5Var2, ExecutorService executorService, lh5 lh5Var3) {
        this.f57342a = lh5Var;
        this.f57343b = lh5Var2;
        this.f57344c = executorService;
        this.f57345d = lh5Var3;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized InterfaceFutureC16850n m56327a() {
        try {
            InterfaceFutureC16850n interfaceFutureC16850n = this.f57346e;
            if (interfaceFutureC16850n != null) {
                return interfaceFutureC16850n;
            }
            Set set = (Set) this.f57343b.m52294p();
            ArrayList arrayList = new ArrayList(set.size());
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(((qr3) it.next()).mo46564k());
            }
            a34 a34Var = (a34) this.f57345d.m52294p();
            InterfaceFutureC16850n interfaceFutureC16850nM51328k = jf4.m51328k(jf4.m51330m(arrayList), new x54() { // from class: com.google.android.gms.internal.ads.rr3
                @Override // com.google.android.gms.internal.ads.x54
                public final /* synthetic */ Object apply(Object obj) {
                    return null;
                }
            }, this.f57344c);
            a34Var.m46009e(2, interfaceFutureC16850nM51328k);
            this.f57346e = interfaceFutureC16850nM51328k;
            Iterator it2 = ((Set) this.f57342a.m52294p()).iterator();
            while (it2.hasNext()) {
                ((qr3) it2.next()).mo46564k();
            }
            InterfaceFutureC16850n interfaceFutureC16850n2 = this.f57346e;
            if (interfaceFutureC16850n2 != null) {
                return interfaceFutureC16850n2;
            }
            throw null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized InterfaceFutureC16850n m56328b() {
        InterfaceFutureC16850n interfaceFutureC16850n;
        interfaceFutureC16850n = this.f57346e;
        if (interfaceFutureC16850n == null) {
            throw null;
        }
        return interfaceFutureC16850n;
    }
}
