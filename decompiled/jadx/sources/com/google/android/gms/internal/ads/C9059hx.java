package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p657ud.C19070s;
import p781zd.C21183m1;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.hx */
/* JADX INFO: loaded from: classes4.dex */
public final class C9059hx {

    /* JADX INFO: renamed from: b */
    public int f49523b;

    /* JADX INFO: renamed from: a */
    public final Object f49522a = new Object();

    /* JADX INFO: renamed from: c */
    public final List f49524c = new LinkedList();

    /* JADX INFO: renamed from: a */
    public final boolean m50470a(C9022gx c9022gx) {
        synchronized (this.f49522a) {
            try {
                return this.f49524c.contains(c9022gx);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m50471b(C9022gx c9022gx) {
        synchronized (this.f49522a) {
            try {
                Iterator it = this.f49524c.iterator();
                while (it.hasNext()) {
                    C9022gx c9022gx2 = (C9022gx) it.next();
                    if (C19070s.m92446l().m57519t().zzc()) {
                        if (!C19070s.m92446l().m57519t().mo98930i() && !c9022gx.equals(c9022gx2) && c9022gx2.m50067c().equals(c9022gx.m50067c())) {
                            it.remove();
                            return true;
                        }
                    } else if (!c9022gx.equals(c9022gx2) && c9022gx2.m50066b().equals(c9022gx.m50066b())) {
                        it.remove();
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m50472c(C9022gx c9022gx) {
        synchronized (this.f49522a) {
            try {
                List list = this.f49524c;
                if (list.size() >= 10) {
                    int size = list.size();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 30);
                    sb2.append("Queue is full, current size = ");
                    sb2.append(size);
                    String string = sb2.toString();
                    int i10 = C21183m1.f102850b;
                    C0195o.m902a(string);
                    list.remove(0);
                }
                int i11 = this.f49523b;
                this.f49523b = i11 + 1;
                c9022gx.m50075k(i11);
                c9022gx.m50072h();
                list.add(c9022gx);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
