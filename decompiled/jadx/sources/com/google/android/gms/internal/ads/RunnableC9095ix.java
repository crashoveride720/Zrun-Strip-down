package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.util.Iterator;
import java.util.Objects;
import p781zd.C21183m1;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ix */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC9095ix implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9132jx f50113a;

    public RunnableC9095ix(C9132jx c9132jx) {
        Objects.requireNonNull(c9132jx);
        this.f50113a = c9132jx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9132jx c9132jx = this.f50113a;
        synchronized (c9132jx.m51515f()) {
            if (c9132jx.m51516g().get() && c9132jx.m51517h()) {
                c9132jx.m51516g().set(false);
                int i10 = C21183m1.f102850b;
                C0195o.m902a("App went background");
                Iterator it = c9132jx.m51518i().iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceC9169kx) it.next()).mo46843X(false);
                    } catch (Exception e10) {
                        C0195o.m905d("", e10);
                    }
                }
            } else {
                int i11 = C21183m1.f102850b;
                C0195o.m902a("App is still foreground");
            }
        }
    }
}
