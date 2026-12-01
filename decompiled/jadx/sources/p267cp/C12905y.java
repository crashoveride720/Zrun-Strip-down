package p267cp;

import bo.InterfaceC2018i;
import no.InterfaceC16571p;
import p290dp.C13177a0;
import p766yo.InterfaceC20820b2;

/* JADX INFO: renamed from: cp.y */
/* JADX INFO: loaded from: classes5.dex */
public final class C12905y {
    /* JADX INFO: renamed from: a */
    public static int m69742a(C12902v c12902v, int i10, InterfaceC2018i.b bVar) {
        InterfaceC2018i.c<?> key = bVar.getKey();
        InterfaceC2018i.b bVarMo6504j = c12902v.f73141i.mo6504j(key);
        if (key != InterfaceC20820b2.f102024q1) {
            if (bVar != bVarMo6504j) {
                return Integer.MIN_VALUE;
            }
            return i10 + 1;
        }
        InterfaceC20820b2 interfaceC20820b2 = (InterfaceC20820b2) bVarMo6504j;
        InterfaceC20820b2 interfaceC20820b2M69744c = m69744c((InterfaceC20820b2) bVar, interfaceC20820b2);
        if (interfaceC20820b2M69744c == interfaceC20820b2) {
            return interfaceC20820b2 == null ? i10 : i10 + 1;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC20820b2M69744c + ", expected child of " + interfaceC20820b2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }

    /* JADX INFO: renamed from: b */
    public static final void m69743b(final C12902v<?> c12902v, InterfaceC2018i interfaceC2018i) {
        if (((Number) interfaceC2018i.mo6502d(0, new InterfaceC16571p() { // from class: cp.x
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C12905y.m69742a(c12902v, ((Integer) obj).intValue(), (InterfaceC2018i.b) obj2));
            }
        })).intValue() == c12902v.f73142j) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + c12902v.f73141i + ",\n\t\tbut emission happened in " + interfaceC2018i + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC20820b2 m69744c(InterfaceC20820b2 interfaceC20820b2, InterfaceC20820b2 interfaceC20820b3) {
        while (interfaceC20820b2 != null) {
            if (interfaceC20820b2 == interfaceC20820b3 || !(interfaceC20820b2 instanceof C13177a0)) {
                return interfaceC20820b2;
            }
            interfaceC20820b2 = ((C13177a0) interfaceC20820b2).m97898V();
        }
        return null;
    }
}
