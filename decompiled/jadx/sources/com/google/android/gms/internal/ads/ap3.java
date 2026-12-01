package com.google.android.gms.internal.ads;

import com.umeng.analytics.pro.C11759a0;
import p306ef.AbstractC13350i;
import p306ef.C13338a;
import p306ef.InterfaceC13346e;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class ap3 {
    /* JADX INFO: renamed from: a */
    public static InterfaceFutureC16850n m46401a(AbstractC13350i abstractC13350i, C13338a c13338a) {
        final yo3 yo3Var = new yo3(abstractC13350i, null);
        abstractC13350i.mo71755c(ag4.m46226a(), new InterfaceC13346e() { // from class: com.google.android.gms.internal.ads.zo3
            @Override // p306ef.InterfaceC13346e
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo58760a(AbstractC13350i abstractC13350i2) {
                yo3 yo3Var2 = yo3Var;
                if (abstractC13350i2.mo71763k()) {
                    yo3Var2.cancel(false);
                    return;
                }
                if (abstractC13350i2.mo71765m()) {
                    yo3Var2.mo49719k(abstractC13350i2.mo71762j());
                    return;
                }
                Exception excMo71761i = abstractC13350i2.mo71761i();
                if (excMo71761i != null) {
                    yo3Var2.mo49720l(excMo71761i);
                } else {
                    C11759a0.m64510a();
                }
            }
        });
        return yo3Var;
    }
}
