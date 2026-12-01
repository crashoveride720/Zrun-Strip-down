package p024b2;

import java.io.File;
import java.util.List;
import no.InterfaceC16556a;
import p040c2.C2099a;
import p040c2.C2100b;
import p765yn.C20802q;
import p765yn.C20803r;
import p766yo.C20834e1;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: b2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1463g {

    /* JADX INFO: renamed from: a */
    public static final C1463g f6738a = new C1463g();

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC1462f m7759b(C1463g c1463g, InterfaceC1467k interfaceC1467k, C2100b c2100b, List list, InterfaceC20877n0 interfaceC20877n0, InterfaceC16556a interfaceC16556a, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            c2100b = null;
        }
        if ((i10 & 4) != 0) {
            list = C20803r.m97725l();
        }
        if ((i10 & 8) != 0) {
            interfaceC20877n0 = C20881o0.m98017a(C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)));
        }
        return c1463g.m7760a(interfaceC1467k, c2100b, list, interfaceC20877n0, interfaceC16556a);
    }

    /* JADX INFO: renamed from: a */
    public final <T> InterfaceC1462f<T> m7760a(InterfaceC1467k<T> interfaceC1467k, C2100b<T> c2100b, List<? extends InterfaceC1460d<T>> list, InterfaceC20877n0 interfaceC20877n0, InterfaceC16556a<? extends File> interfaceC16556a) {
        interfaceC1467k.getClass();
        list.getClass();
        interfaceC20877n0.getClass();
        interfaceC16556a.getClass();
        return new C1469m(interfaceC16556a, interfaceC1467k, C20802q.m97718e(C1461e.f6720a.m7753b(list)), new C2099a(), interfaceC20877n0);
    }
}
