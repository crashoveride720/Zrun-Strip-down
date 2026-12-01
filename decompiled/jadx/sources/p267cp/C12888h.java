package p267cp;

import bo.C2019j;
import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import kotlin.jvm.internal.C15509j;
import p020ap.EnumC1304a;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p739xn.C20221e0;

/* JADX INFO: renamed from: cp.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C12888h<T> extends AbstractC12887g<T, T> {
    public /* synthetic */ C12888h(InterfaceC2026d interfaceC2026d, InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a, int i11, C15509j c15509j) {
        this(interfaceC2026d, (i11 & 2) != 0 ? C2019j.f9277a : interfaceC2018i, (i11 & 4) != 0 ? -3 : i10, (i11 & 8) != 0 ? EnumC1304a.SUSPEND : enumC1304a);
    }

    @Override // p267cp.AbstractC12885e
    /* JADX INFO: renamed from: j */
    public AbstractC12885e<T> mo8628j(InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a) {
        return new C12888h(this.f73085d, interfaceC2018i, i10, enumC1304a);
    }

    @Override // p267cp.AbstractC12885e
    /* JADX INFO: renamed from: k */
    public InterfaceC2026d<T> mo8629k() {
        return (InterfaceC2026d<T>) this.f73085d;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p267cp.AbstractC12887g
    /* JADX INFO: renamed from: r */
    public Object mo69728r(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objMo1397a = this.f73085d.mo1397a((InterfaceC2028e<? super S>) interfaceC2028e, interfaceC2014e);
        return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
    }

    public C12888h(InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a) {
        super(interfaceC2026d, interfaceC2018i, i10, enumC1304a);
    }
}
