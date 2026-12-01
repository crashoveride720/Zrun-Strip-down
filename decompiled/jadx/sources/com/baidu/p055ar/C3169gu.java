package com.baidu.p055ar;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.gu */
/* JADX INFO: loaded from: classes.dex */
public class C3169gu implements InterfaceC3168gt {

    /* JADX INFO: renamed from: vp */
    private List<AbstractC3166gr<?, ?>> f15048vp = new ArrayList();

    public C3169gu(AbstractC3166gr abstractC3166gr) {
        mo13900d(abstractC3166gr);
    }

    /* JADX INFO: renamed from: b */
    public static <InT, OutT> InterfaceC3168gt m13901b(AbstractC3166gr<InT, OutT> abstractC3166gr, InT r10) {
        abstractC3166gr.m13899d(r10);
        return new C3169gu(abstractC3166gr);
    }

    @Override // com.baidu.p055ar.callback.ICancellable
    public void cancel() {
        Iterator<AbstractC3166gr<?, ?>> it = this.f15048vp.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3168gt
    /* JADX INFO: renamed from: d */
    public InterfaceC3168gt mo13900d(AbstractC3166gr<?, ?> abstractC3166gr) {
        if (!this.f15048vp.isEmpty()) {
            List<AbstractC3166gr<?, ?>> list = this.f15048vp;
            list.get(list.size() - 1).m13897a(abstractC3166gr);
        }
        this.f15048vp.add(abstractC3166gr);
        return this;
    }
}
