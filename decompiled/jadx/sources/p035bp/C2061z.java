package p035bp;

import bo.InterfaceC2014e;
import co.C2524c;
import no.InterfaceC16571p;
import p739xn.C20221e0;

/* JADX INFO: renamed from: bp.z */
/* JADX INFO: loaded from: classes5.dex */
public final class C2061z<T> extends AbstractC2020a<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16571p<InterfaceC2028e<? super T>, InterfaceC2014e<? super C20221e0>, Object> f9484a;

    /* JADX WARN: Multi-variable type inference failed */
    public C2061z(InterfaceC16571p<? super InterfaceC2028e<? super T>, ? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16571p) {
        this.f9484a = interfaceC16571p;
    }

    @Override // p035bp.AbstractC2020a
    /* JADX INFO: renamed from: g */
    public Object mo8624g(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objInvoke = this.f9484a.invoke(interfaceC2028e, interfaceC2014e);
        return objInvoke == C2524c.m10689f() ? objInvoke : C20221e0.f100007a;
    }
}
