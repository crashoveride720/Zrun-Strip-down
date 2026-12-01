package p290dp;

import bo.InterfaceC2018i;
import java.lang.reflect.InvocationTargetException;
import no.InterfaceC16567l;
import p739xn.C20220e;
import p739xn.C20221e0;
import p766yo.C20868l0;

/* JADX INFO: renamed from: dp.x */
/* JADX INFO: loaded from: classes5.dex */
public final class C13218x {
    /* JADX INFO: renamed from: a */
    public static final <E> void m70974a(InterfaceC16567l<? super E, C20221e0> interfaceC16567l, E e10, InterfaceC2018i interfaceC2018i) throws IllegalAccessException, InvocationTargetException {
        C13213s0 c13213s0M70975b = m70975b(interfaceC16567l, e10, null);
        if (c13213s0M70975b != null) {
            C20868l0.m97957a(interfaceC2018i, c13213s0M70975b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final <E> C13213s0 m70975b(InterfaceC16567l<? super E, C20221e0> interfaceC16567l, E e10, C13213s0 c13213s0) throws IllegalAccessException, InvocationTargetException {
        try {
            interfaceC16567l.invoke(e10);
            return c13213s0;
        } catch (Throwable th2) {
            if (c13213s0 != null && c13213s0.getCause() != th2) {
                C20220e.m95598a(c13213s0, th2);
                return c13213s0;
            }
            return new C13213s0("Exception in undelivered element handler for " + e10, th2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ C13213s0 m70976c(InterfaceC16567l interfaceC16567l, Object obj, C13213s0 c13213s0, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            c13213s0 = null;
        }
        return m70975b(interfaceC16567l, obj, c13213s0);
    }
}
