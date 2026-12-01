package kp;

import kotlin.reflect.InterfaceC15538d;
import mp.C16335r2;
import p399ip.InterfaceC14675b;
import p563pp.AbstractC17522c;

/* JADX INFO: renamed from: kp.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15555b {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC15538d<?> m79980a(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        if (interfaceC15559f instanceof C15556c) {
            return ((C15556c) interfaceC15559f).f83384b;
        }
        if (interfaceC15559f instanceof C16335r2) {
            return m79980a(((C16335r2) interfaceC15559f).m82416k());
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f m79981b(AbstractC17522c abstractC17522c, InterfaceC15559f interfaceC15559f) {
        InterfaceC14675b interfaceC14675bM85542c;
        abstractC17522c.getClass();
        interfaceC15559f.getClass();
        InterfaceC15538d<?> interfaceC15538dM79980a = m79980a(interfaceC15559f);
        if (interfaceC15538dM79980a == null || (interfaceC14675bM85542c = AbstractC17522c.m85542c(abstractC17522c, interfaceC15538dM79980a, null, 2, null)) == null) {
            return null;
        }
        return interfaceC14675bM85542c.getDescriptor();
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC15559f m79982c(InterfaceC15559f interfaceC15559f, InterfaceC15538d<?> interfaceC15538d) {
        interfaceC15559f.getClass();
        interfaceC15538d.getClass();
        return new C15556c(interfaceC15559f, interfaceC15538d);
    }
}
