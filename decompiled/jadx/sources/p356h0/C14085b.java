package p356h0;

import p022b0.C1361e2;
import p022b0.C1366f2;
import p022b0.C1374h2;
import p022b0.InterfaceC1356d2;
import p270d0.C12936a;
import p630t1.InterfaceC18587a;
import p742y.C20303h1;

/* JADX INFO: renamed from: h0.b */
/* JADX INFO: loaded from: classes.dex */
public class C14085b {

    /* JADX INFO: renamed from: a */
    public static volatile C1374h2 f77690a;

    static {
        C1366f2.m7287b().m7289c(C12936a.m69824a(), new InterfaceC18587a() { // from class: h0.a
            @Override // p630t1.InterfaceC18587a
            public final void accept(Object obj) {
                C14085b.m74070a((C1361e2) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m74070a(C1361e2 c1361e2) {
        f77690a = new C1374h2(C14086c.m74073a(c1361e2));
        C20303h1.m95784a("DeviceQuirks", "core DeviceQuirks = " + C1374h2.m7332d(f77690a));
    }

    /* JADX INFO: renamed from: b */
    public static <T extends InterfaceC1356d2> T m74071b(Class<T> cls) {
        return (T) f77690a.m7334b(cls);
    }

    /* JADX INFO: renamed from: c */
    public static C1374h2 m74072c() {
        return f77690a;
    }
}
