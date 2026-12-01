package p565q0;

import p022b0.C1361e2;
import p022b0.C1366f2;
import p022b0.C1374h2;
import p022b0.InterfaceC1356d2;
import p270d0.C12936a;
import p630t1.InterfaceC18587a;
import p742y.C20303h1;

/* JADX INFO: renamed from: q0.b */
/* JADX INFO: loaded from: classes.dex */
public class C17529b {

    /* JADX INFO: renamed from: a */
    public static volatile C1374h2 f89340a;

    static {
        C1366f2.m7287b().m7289c(C12936a.m69824a(), new InterfaceC18587a() { // from class: q0.a
            @Override // p630t1.InterfaceC18587a
            public final void accept(Object obj) {
                C17529b.m85559a((C1361e2) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m85559a(C1361e2 c1361e2) {
        f89340a = new C1374h2(C17530c.m85561a(c1361e2));
        C20303h1.m95784a("DeviceQuirks", "extensions DeviceQuirks = " + C1374h2.m7332d(f89340a));
    }

    /* JADX INFO: renamed from: b */
    public static <T extends InterfaceC1356d2> T m85560b(Class<T> cls) {
        return (T) f89340a.m7334b(cls);
    }
}
