package p666uo;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.Iterator;
import p739xn.C20221e0;

/* JADX INFO: renamed from: uo.k */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC19127k<T> {
    /* JADX INFO: renamed from: a */
    public abstract Object mo92569a(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: b */
    public abstract Object mo92570b(Iterator<? extends T> it, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: c */
    public final Object m92574c(InterfaceC19125i<? extends T> interfaceC19125i, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objMo92570b = mo92570b(interfaceC19125i.iterator(), interfaceC2014e);
        return objMo92570b == C2524c.m10689f() ? objMo92570b : C20221e0.f100007a;
    }
}
