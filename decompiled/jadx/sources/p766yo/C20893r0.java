package p766yo;

import bo.InterfaceC2014e;
import p290dp.C13192i;
import p739xn.C20233o;
import p739xn.C20234p;

/* JADX INFO: renamed from: yo.r0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20893r0 {
    /* JADX INFO: renamed from: a */
    public static final String m98038a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: b */
    public static final String m98039b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* JADX INFO: renamed from: c */
    public static final String m98040c(InterfaceC2014e<?> interfaceC2014e) {
        Object objM95611b;
        if (interfaceC2014e instanceof C13192i) {
            return ((C13192i) interfaceC2014e).toString();
        }
        try {
            C20233o.a aVar = C20233o.f100018b;
            objM95611b = C20233o.m95611b(interfaceC2014e + '@' + m98039b(interfaceC2014e));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        if (C20233o.m95614e(objM95611b) != null) {
            objM95611b = interfaceC2014e.getClass().getName() + '@' + m98039b(interfaceC2014e);
        }
        return (String) objM95611b;
    }
}
