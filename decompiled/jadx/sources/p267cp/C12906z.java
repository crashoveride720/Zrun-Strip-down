package p267cp;

import bo.InterfaceC2014e;
import co.C2524c;
import p020ap.InterfaceC1328x;
import p035bp.InterfaceC2028e;
import p739xn.C20221e0;

/* JADX INFO: renamed from: cp.z */
/* JADX INFO: loaded from: classes5.dex */
public final class C12906z<T> implements InterfaceC2028e<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1328x<T> f73148a;

    /* JADX WARN: Multi-variable type inference failed */
    public C12906z(InterfaceC1328x<? super T> interfaceC1328x) {
        this.f73148a = interfaceC1328x;
    }

    @Override // p035bp.InterfaceC2028e
    public Object emit(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objMo7048t = this.f73148a.mo7048t(t10, interfaceC2014e);
        return objMo7048t == C2524c.m10689f() ? objMo7048t : C20221e0.f100007a;
    }
}
