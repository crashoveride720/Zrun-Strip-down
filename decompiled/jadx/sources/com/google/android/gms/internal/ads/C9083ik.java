package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ik */
/* JADX INFO: loaded from: classes4.dex */
public final class C9083ik {

    /* JADX INFO: renamed from: a */
    public final AtomicInteger f49941a;

    /* JADX INFO: renamed from: b */
    public final Set f49942b;

    /* JADX INFO: renamed from: c */
    public final PriorityBlockingQueue f49943c;

    /* JADX INFO: renamed from: d */
    public final PriorityBlockingQueue f49944d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC9305oj f49945e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC9641xj f49946f;

    /* JADX INFO: renamed from: g */
    public final C9678yj[] f49947g;

    /* JADX INFO: renamed from: h */
    public C9380qj f49948h;

    /* JADX INFO: renamed from: i */
    public final List f49949i;

    /* JADX INFO: renamed from: j */
    public final List f49950j;

    /* JADX INFO: renamed from: k */
    public final C9566vj f49951k;

    public C9083ik(InterfaceC9305oj interfaceC9305oj, InterfaceC9641xj interfaceC9641xj, int i10) {
        C9566vj c9566vj = new C9566vj(new Handler(Looper.getMainLooper()));
        this.f49941a = new AtomicInteger();
        this.f49942b = new HashSet();
        this.f49943c = new PriorityBlockingQueue();
        this.f49944d = new PriorityBlockingQueue();
        this.f49949i = new ArrayList();
        this.f49950j = new ArrayList();
        this.f49945e = interfaceC9305oj;
        this.f49946f = interfaceC9641xj;
        this.f49947g = new C9678yj[4];
        this.f49951k = c9566vj;
    }

    /* JADX INFO: renamed from: a */
    public final void m50745a() {
        C9380qj c9380qj = this.f49948h;
        if (c9380qj != null) {
            c9380qj.m54714a();
        }
        C9678yj[] c9678yjArr = this.f49947g;
        for (int i10 = 0; i10 < 4; i10++) {
            C9678yj c9678yj = c9678yjArr[i10];
            if (c9678yj != null) {
                c9678yj.m58258a();
            }
        }
        PriorityBlockingQueue priorityBlockingQueue = this.f49943c;
        PriorityBlockingQueue priorityBlockingQueue2 = this.f49944d;
        InterfaceC9305oj interfaceC9305oj = this.f49945e;
        C9566vj c9566vj = this.f49951k;
        C9380qj c9380qj2 = new C9380qj(priorityBlockingQueue, priorityBlockingQueue2, interfaceC9305oj, c9566vj);
        this.f49948h = c9380qj2;
        c9380qj2.start();
        for (int i11 = 0; i11 < 4; i11++) {
            C9678yj c9678yj2 = new C9678yj(priorityBlockingQueue2, this.f49946f, interfaceC9305oj, c9566vj);
            c9678yjArr[i11] = c9678yj2;
            c9678yj2.start();
        }
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC8971fk m50746b(AbstractC8971fk abstractC8971fk) {
        abstractC8971fk.m49306e(this);
        Set set = this.f49942b;
        synchronized (set) {
            set.add(abstractC8971fk);
        }
        abstractC8971fk.m49307f(this.f49941a.incrementAndGet());
        abstractC8971fk.m49303b("add-to-queue");
        m50748d(abstractC8971fk, 0);
        this.f49943c.add(abstractC8971fk);
        return abstractC8971fk;
    }

    /* JADX INFO: renamed from: c */
    public final void m50747c(AbstractC8971fk abstractC8971fk) {
        Set set = this.f49942b;
        synchronized (set) {
            set.remove(abstractC8971fk);
        }
        List list = this.f49949i;
        synchronized (list) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC9046hk) it.next()).m50376k();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m50748d(abstractC8971fk, 5);
    }

    /* JADX INFO: renamed from: d */
    public final void m50748d(AbstractC8971fk abstractC8971fk, int i10) {
        List list = this.f49950j;
        synchronized (list) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC9009gk) it.next()).m49750k();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
