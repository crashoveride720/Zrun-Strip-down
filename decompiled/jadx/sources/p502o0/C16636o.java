package p502o0;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p001a0.InterfaceC0030k;
import p022b0.C1360e1;
import p022b0.C1412r0;
import p022b0.InterfaceC1349c0;
import p270d0.C12936a;
import p293e0.C13228d;
import p293e0.C13238n;
import p293e0.InterfaceC13225a;
import p518og.InterfaceFutureC16850n;
import p630t1.C18595i;

/* JADX INFO: renamed from: o0.o */
/* JADX INFO: loaded from: classes.dex */
public class C16636o extends C1360e1 {

    /* JADX INFO: renamed from: c */
    public final C16627f.a f86486c;

    public C16636o(InterfaceC1349c0 interfaceC1349c0, C16627f.a aVar) {
        super(interfaceC1349c0);
        this.f86486c = aVar;
    }

    @Override // p022b0.C1360e1, p022b0.InterfaceC1349c0
    /* JADX INFO: renamed from: b */
    public InterfaceFutureC16850n<List<Void>> mo7201b(final List<C1412r0> list, int i10, int i11) {
        C18595i.m90002b(list.size() == 1, "Only support one capture config.");
        final InterfaceFutureC16850n<InterfaceC0030k> interfaceFutureC16850nMo7206h = mo7206h(i10, i11);
        return C13238n.m71004k(Collections.singletonList(C13228d.m70989a(interfaceFutureC16850nMo7206h).m70993f(new InterfaceC13225a() { // from class: o0.l
            @Override // p293e0.InterfaceC13225a
            public final InterfaceFutureC16850n apply(Object obj) {
                return ((InterfaceC0030k) interfaceFutureC16850nMo7206h.get()).mo97a();
            }
        }, C12936a.m69824a()).m70993f(new InterfaceC13225a() { // from class: o0.m
            @Override // p293e0.InterfaceC13225a
            public final InterfaceFutureC16850n apply(Object obj) {
                C16636o c16636o = this.f86483a;
                List list2 = list;
                return c16636o.f86486c.mo83350a(c16636o.m83410n((C1412r0) list2.get(0)), c16636o.m83411o((C1412r0) list2.get(0)));
            }
        }, C12936a.m69824a()).m70993f(new InterfaceC13225a() { // from class: o0.n
            @Override // p293e0.InterfaceC13225a
            public final InterfaceFutureC16850n apply(Object obj) {
                return ((InterfaceC0030k) interfaceFutureC16850nMo7206h.get()).mo98b();
            }
        }, C12936a.m69824a())));
    }

    /* JADX INFO: renamed from: n */
    public final int m83410n(C1412r0 c1412r0) {
        Integer num = (Integer) c1412r0.m7520g().mo7353h(C1412r0.f6488j, 100);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    /* JADX INFO: renamed from: o */
    public final int m83411o(C1412r0 c1412r0) {
        Integer num = (Integer) c1412r0.m7520g().mo7353h(C1412r0.f6487i, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }
}
