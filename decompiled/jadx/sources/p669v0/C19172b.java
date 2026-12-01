package p669v0;

import p022b0.C1361e2;
import p022b0.C1366f2;
import p022b0.C1374h2;
import p022b0.InterfaceC1356d2;
import p270d0.C12936a;
import p630t1.InterfaceC18587a;
import p742y.C20303h1;

/* JADX INFO: renamed from: v0.b */
/* JADX INFO: loaded from: classes.dex */
public class C19172b {

    /* JADX INFO: renamed from: a */
    public static volatile C1374h2 f96979a;

    static {
        C1366f2.m7287b().m7289c(C12936a.m69824a(), new InterfaceC18587a() { // from class: v0.a
            @Override // p630t1.InterfaceC18587a
            public final void accept(Object obj) {
                C19172b.m92667a((C1361e2) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m92667a(C1361e2 c1361e2) {
        f96979a = new C1374h2(C19173c.m92669a(c1361e2));
        C20303h1.m95784a("DeviceQuirks", "view DeviceQuirks = " + C1374h2.m7332d(f96979a));
    }

    /* JADX INFO: renamed from: b */
    public static <T extends InterfaceC1356d2> T m92668b(Class<T> cls) {
        return (T) f96979a.m7334b(cls);
    }
}
