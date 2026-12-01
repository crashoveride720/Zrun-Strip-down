package p035bp;

import bo.C2019j;
import bo.InterfaceC2018i;
import kotlin.jvm.internal.C15526s;
import p020ap.EnumC1304a;
import p267cp.C12888h;
import p267cp.InterfaceC12897q;
import p490n6.C16412h0;
import p614rp.C18211b1;
import p614rp.C18230i0;
import p766yo.InterfaceC20820b2;

/* JADX INFO: renamed from: bp.j */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C2038j {
    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC2026d<T> m8739a(InterfaceC2026d<? extends T> interfaceC2026d, int i10, EnumC1304a enumC1304a) {
        if (i10 < 0 && i10 != -2 && i10 != -1) {
            C18211b1.m88531a("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ", i10);
            return null;
        }
        if (i10 == -1 && enumC1304a != EnumC1304a.SUSPEND) {
            C16412h0.m82600a("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            return null;
        }
        if (i10 == -1) {
            enumC1304a = EnumC1304a.DROP_OLDEST;
            i10 = 0;
        }
        int i11 = i10;
        EnumC1304a enumC1304a2 = enumC1304a;
        return interfaceC2026d instanceof InterfaceC12897q ? InterfaceC12897q.a.m69735a((InterfaceC12897q) interfaceC2026d, null, i11, enumC1304a2, 1, null) : new C12888h(interfaceC2026d, null, i11, enumC1304a2, 2, null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC2026d m8740b(InterfaceC2026d interfaceC2026d, int i10, EnumC1304a enumC1304a, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -2;
        }
        if ((i11 & 2) != 0) {
            enumC1304a = EnumC1304a.SUSPEND;
        }
        return C2030f.m8697c(interfaceC2026d, i10, enumC1304a);
    }

    /* JADX INFO: renamed from: c */
    public static final void m8741c(InterfaceC2018i interfaceC2018i) {
        if (interfaceC2018i.mo6504j(InterfaceC20820b2.f102024q1) == null) {
            return;
        }
        C18230i0.m88597a("Flow context cannot contain job in it. Had ", interfaceC2018i);
    }

    /* JADX INFO: renamed from: d */
    public static final <T> InterfaceC2026d<T> m8742d(InterfaceC2026d<? extends T> interfaceC2026d) {
        return m8740b(interfaceC2026d, -1, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static final <T> InterfaceC2026d<T> m8743e(InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC2018i interfaceC2018i) {
        m8741c(interfaceC2018i);
        if (C15526s.m79938b(interfaceC2018i, C2019j.f9277a)) {
            return interfaceC2026d;
        }
        return interfaceC2026d instanceof InterfaceC12897q ? InterfaceC12897q.a.m69735a((InterfaceC12897q) interfaceC2026d, interfaceC2018i, 0, null, 6, null) : new C12888h(interfaceC2026d, interfaceC2018i, 0, null, 12, null);
    }
}
