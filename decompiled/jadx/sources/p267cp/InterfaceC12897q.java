package p267cp;

import bo.C2019j;
import bo.InterfaceC2018i;
import p020ap.EnumC1304a;
import p035bp.InterfaceC2026d;
import p614rp.C18237m;

/* JADX INFO: renamed from: cp.q */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC12897q<T> extends InterfaceC2026d<T> {

    /* JADX INFO: renamed from: cp.q$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ InterfaceC2026d m69735a(InterfaceC12897q interfaceC12897q, InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a, int i11, Object obj) {
            if (obj != null) {
                C18237m.m88688a("Super calls with default arguments not supported in this target, function: fuse");
                return null;
            }
            if ((i11 & 1) != 0) {
                interfaceC2018i = C2019j.f9277a;
            }
            if ((i11 & 2) != 0) {
                i10 = -3;
            }
            if ((i11 & 4) != 0) {
                enumC1304a = EnumC1304a.SUSPEND;
            }
            return interfaceC12897q.mo8668c(interfaceC2018i, i10, enumC1304a);
        }
    }

    /* JADX INFO: renamed from: c */
    InterfaceC2026d<T> mo8668c(InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a);
}
