package p644u;

import p022b0.C1361e2;
import p022b0.C1366f2;
import p022b0.C1374h2;
import p022b0.InterfaceC1356d2;
import p270d0.C12936a;
import p630t1.InterfaceC18587a;
import p742y.C20303h1;

/* JADX INFO: renamed from: u.c */
/* JADX INFO: loaded from: classes.dex */
public class C18916c {

    /* JADX INFO: renamed from: a */
    public static volatile C1374h2 f96131a;

    static {
        C1366f2.m7287b().m7289c(C12936a.m69824a(), new InterfaceC18587a() { // from class: u.b
            @Override // p630t1.InterfaceC18587a
            public final void accept(Object obj) {
                C18916c.m91907a((C1361e2) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m91907a(C1361e2 c1361e2) {
        f96131a = new C1374h2(C18917d.m91910a(c1361e2));
        C20303h1.m95784a("DeviceQuirks", "camera2 DeviceQuirks = " + C1374h2.m7332d(f96131a));
    }

    /* JADX INFO: renamed from: b */
    public static <T extends InterfaceC1356d2> T m91908b(Class<T> cls) {
        return (T) f96131a.m7334b(cls);
    }

    /* JADX INFO: renamed from: c */
    public static C1374h2 m91909c() {
        return f96131a;
    }
}
