package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import p657ud.C19070s;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public class vk1 {

    /* JADX INFO: renamed from: a */
    public final Map f58546a = new HashMap();

    public vk1(Set set) {
        m56995M0(set);
    }

    /* JADX INFO: renamed from: D0 */
    public final synchronized void m56993D0(ym1 ym1Var) {
        m56994E0(ym1Var.f60350a, ym1Var.f60351b);
    }

    /* JADX INFO: renamed from: E0 */
    public final synchronized void m56994E0(Object obj, Executor executor) {
        this.f58546a.put(obj, executor);
    }

    /* JADX INFO: renamed from: M0 */
    public final synchronized void m56995M0(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            m56993D0((ym1) it.next());
        }
    }

    /* JADX INFO: renamed from: O0 */
    public final synchronized void m56996O0(final tk1 tk1Var) {
        for (Map.Entry entry : this.f58546a.entrySet()) {
            final Object key = entry.getKey();
            ((Executor) entry.getValue()).execute(new Runnable() { // from class: com.google.android.gms.internal.ads.sk1
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    try {
                        tk1Var.mo46264a(key);
                    } catch (Throwable th2) {
                        C19070s.m92446l().m57512m(th2, "EventEmitter.notify");
                        C21183m1.m98903l("Event emitter exception.", th2);
                    }
                }
            });
        }
    }
}
