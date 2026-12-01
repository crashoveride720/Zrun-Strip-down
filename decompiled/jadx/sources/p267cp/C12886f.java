package p267cp;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2523b;
import co.C2524c;
import kotlin.jvm.internal.C15520o0;
import no.InterfaceC16571p;
import p035bp.InterfaceC2028e;
import p290dp.C13199l0;
import p314eo.AbstractC13430a;
import p314eo.C13437h;

/* JADX INFO: renamed from: cp.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C12886f {
    /* JADX INFO: renamed from: b */
    public static final <T, V> Object m69722b(InterfaceC2018i interfaceC2018i, V v10, Object obj, InterfaceC16571p<? super V, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super T> interfaceC2014e) {
        Object objM70900f = C13199l0.m70900f(interfaceC2018i, obj);
        try {
            C12879a0 c12879a0 = new C12879a0(interfaceC2014e, interfaceC2018i);
            Object objM10687d = !(interfaceC16571p instanceof AbstractC13430a) ? C2523b.m10687d(interfaceC16571p, v10, c12879a0) : ((InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2)).invoke(v10, c12879a0);
            C13199l0.m70898d(interfaceC2018i, objM70900f);
            if (objM10687d == C2524c.m10689f()) {
                C13437h.m71971c(interfaceC2014e);
            }
            return objM10687d;
        } catch (Throwable th2) {
            C13199l0.m70898d(interfaceC2018i, objM70900f);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m69723c(InterfaceC2018i interfaceC2018i, Object obj, Object obj2, InterfaceC16571p interfaceC16571p, InterfaceC2014e interfaceC2014e, int i10, Object obj3) {
        if ((i10 & 4) != 0) {
            obj2 = C13199l0.m70899e(interfaceC2018i);
        }
        return m69722b(interfaceC2018i, obj, obj2, interfaceC16571p, interfaceC2014e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final <T> InterfaceC2028e<T> m69724d(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2018i interfaceC2018i) {
        return ((interfaceC2028e instanceof C12906z) || (interfaceC2028e instanceof C12899s)) ? interfaceC2028e : new C12883c0(interfaceC2028e, interfaceC2018i);
    }
}
