package p290dp;

import java.util.List;
import p739xn.C20224g;
import p766yo.AbstractC20875m2;

/* JADX INFO: renamed from: dp.u */
/* JADX INFO: loaded from: classes5.dex */
public final class C13215u {
    /* JADX INFO: renamed from: a */
    public static final C13216v m70968a(Throwable th2, String str) throws Throwable {
        if (th2 != null) {
            throw th2;
        }
        m70971d();
        throw new C20224g();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C13216v m70969b(Throwable th2, String str, int i10, Object obj) throws Throwable {
        if ((i10 & 1) != 0) {
            th2 = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        m70968a(th2, str);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m70970c(AbstractC20875m2 abstractC20875m2) {
        abstractC20875m2.mo97983C1();
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final Void m70971d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC20875m2 m70972e(InterfaceC13212s interfaceC13212s, List<? extends InterfaceC13212s> list) throws Throwable {
        try {
            return interfaceC13212s.mo70965b(list);
        } catch (Throwable th2) {
            m70968a(th2, interfaceC13212s.mo70964a());
            return null;
        }
    }
}
