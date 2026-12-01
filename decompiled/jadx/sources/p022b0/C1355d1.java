package p022b0;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: b0.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1355d1 {

    /* JADX INFO: renamed from: a */
    public static final Object f6273a = new Object();

    /* JADX INFO: renamed from: b */
    public static final Map<Object, InterfaceC1339a0> f6274b = new HashMap();

    /* JADX INFO: renamed from: a */
    public static InterfaceC1339a0 m7248a(Object obj) {
        InterfaceC1339a0 interfaceC1339a0;
        synchronized (f6273a) {
            interfaceC1339a0 = f6274b.get(obj);
        }
        return interfaceC1339a0 == null ? InterfaceC1339a0.f6240a : interfaceC1339a0;
    }
}
