package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.b1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8804b1 {

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArrayList f43303a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a */
    public final void m46789a(Handler handler, InterfaceC8840c1 interfaceC8840c1) {
        m46790b(interfaceC8840c1);
        this.f43303a.add(new C8766a1(handler, interfaceC8840c1));
    }

    /* JADX INFO: renamed from: b */
    public final void m46790b(InterfaceC8840c1 interfaceC8840c1) {
        CopyOnWriteArrayList<C8766a1> copyOnWriteArrayList = this.f43303a;
        for (C8766a1 c8766a1 : copyOnWriteArrayList) {
            if (c8766a1.m45895c() == interfaceC8840c1) {
                c8766a1.m45893a();
                copyOnWriteArrayList.remove(c8766a1);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m46791c(final int i10, final long j10, final long j11) {
        for (final C8766a1 c8766a1 : this.f43303a) {
            if (!c8766a1.m45896d()) {
                c8766a1.m45894b().post(new Runnable() { // from class: com.google.android.gms.internal.ads.z0
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        c8766a1.m45895c().mo46448V(i10, j10, j11);
                    }
                });
            }
        }
    }
}
