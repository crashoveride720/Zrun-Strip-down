package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.sk */
/* JADX INFO: loaded from: classes4.dex */
public final class C9455sk implements InterfaceC8897dk {

    /* JADX INFO: renamed from: a */
    public final Map f56483a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final C9380qj f56484b;

    /* JADX INFO: renamed from: c */
    public final BlockingQueue f56485c;

    /* JADX INFO: renamed from: d */
    public final C9566vj f56486d;

    public C9455sk(C9380qj c9380qj, BlockingQueue blockingQueue, C9566vj c9566vj) {
        this.f56486d = c9566vj;
        this.f56484b = c9380qj;
        this.f56485c = blockingQueue;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8897dk
    /* JADX INFO: renamed from: a */
    public final synchronized void mo48255a(AbstractC8971fk abstractC8971fk) {
        try {
            Map map = this.f56483a;
            String strM49309h = abstractC8971fk.m49309h();
            List list = (List) map.remove(strM49309h);
            if (list == null || list.isEmpty()) {
                return;
            }
            if (C9418rk.f55661b) {
                C9418rk.m55136a("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(list.size()), strM49309h);
            }
            AbstractC8971fk abstractC8971fk2 = (AbstractC8971fk) list.remove(0);
            map.put(strM49309h, list);
            abstractC8971fk2.m49322x(this);
            try {
                this.f56485c.put(abstractC8971fk2);
            } catch (InterruptedException e10) {
                C9418rk.m55138c("Couldn't add request to queue. %s", e10.toString());
                Thread.currentThread().interrupt();
                this.f56484b.m54714a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8897dk
    /* JADX INFO: renamed from: b */
    public final void mo48256b(AbstractC8971fk abstractC8971fk, C9194lk c9194lk) {
        List list;
        C9268nj c9268nj = c9194lk.f52047b;
        if (c9268nj == null || c9268nj.m53487a(System.currentTimeMillis())) {
            mo48255a(abstractC8971fk);
            return;
        }
        String strM49309h = abstractC8971fk.m49309h();
        synchronized (this) {
            list = (List) this.f56483a.remove(strM49309h);
        }
        if (list != null) {
            if (C9418rk.f55661b) {
                C9418rk.m55136a("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(list.size()), strM49309h);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f56486d.m56988a((AbstractC8971fk) it.next(), c9194lk, null);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m55733c(AbstractC8971fk abstractC8971fk) {
        try {
            Map map = this.f56483a;
            String strM49309h = abstractC8971fk.m49309h();
            if (!map.containsKey(strM49309h)) {
                map.put(strM49309h, null);
                abstractC8971fk.m49322x(this);
                if (C9418rk.f55661b) {
                    C9418rk.m55137b("new request, sending to network %s", strM49309h);
                }
                return false;
            }
            List arrayList = (List) map.get(strM49309h);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            abstractC8971fk.m49303b("waiting-for-response");
            arrayList.add(abstractC8971fk);
            map.put(strM49309h, arrayList);
            if (C9418rk.f55661b) {
                C9418rk.m55137b("Request for cacheKey=%s is in flight, putting on hold.", strM49309h);
            }
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
