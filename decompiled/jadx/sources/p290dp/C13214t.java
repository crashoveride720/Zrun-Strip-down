package p290dp;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import p666uo.C19134r;
import p666uo.C19138v;
import p766yo.AbstractC20875m2;

/* JADX INFO: renamed from: dp.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C13214t {

    /* JADX INFO: renamed from: a */
    public static final C13214t f74334a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC20875m2 f74335b;

    static {
        C13214t c13214t = new C13214t();
        f74334a = c13214t;
        C13187f0.m70852f("kotlinx.coroutines.fast.service.loader", true);
        f74335b = c13214t.m70967a();
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC20875m2 m70967a() throws Throwable {
        Object next;
        AbstractC20875m2 abstractC20875m2M70972e;
        try {
            List listM92601I = C19138v.m92601I(C19134r.m92581g(ServiceLoader.load(InterfaceC13212s.class, InterfaceC13212s.class.getClassLoader()).iterator()));
            Iterator it = listM92601I.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iMo70966c = ((InterfaceC13212s) next).mo70966c();
                    do {
                        Object next2 = it.next();
                        int iMo70966c2 = ((InterfaceC13212s) next2).mo70966c();
                        if (iMo70966c < iMo70966c2) {
                            next = next2;
                            iMo70966c = iMo70966c2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            InterfaceC13212s interfaceC13212s = (InterfaceC13212s) next;
            if (interfaceC13212s != null && (abstractC20875m2M70972e = C13215u.m70972e(interfaceC13212s, listM92601I)) != null) {
                return abstractC20875m2M70972e;
            }
            C13215u.m70969b(null, null, 3, null);
            return null;
        } catch (Throwable th2) {
            C13215u.m70969b(th2, null, 2, null);
            return null;
        }
    }
}
