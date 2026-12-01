package p766yo;

import bo.InterfaceC2018i;
import java.lang.reflect.InvocationTargetException;
import p290dp.C13188g;
import p739xn.C20220e;

/* JADX INFO: renamed from: yo.l0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20868l0 {
    /* JADX INFO: renamed from: a */
    public static final void m97957a(InterfaceC2018i interfaceC2018i, Throwable th2) {
        if (th2 instanceof C20925z0) {
            th2 = ((C20925z0) th2).getCause();
        }
        try {
            InterfaceC20863k0 interfaceC20863k0 = (InterfaceC20863k0) interfaceC2018i.mo6504j(InterfaceC20863k0.f102079o1);
            if (interfaceC20863k0 != null) {
                interfaceC20863k0.mo11678A0(interfaceC2018i, th2);
            } else {
                C13188g.m70855a(interfaceC2018i, th2);
            }
        } catch (Throwable th3) {
            C13188g.m70855a(interfaceC2018i, m97958b(th2, th3));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Throwable m97958b(Throwable th2, Throwable th3) throws IllegalAccessException, InvocationTargetException {
        if (th2 == th3) {
            return th2;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
        C20220e.m95598a(runtimeException, th2);
        return runtimeException;
    }
}
