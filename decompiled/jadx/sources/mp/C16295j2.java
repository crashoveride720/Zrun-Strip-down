package mp;

import java.util.Arrays;
import java.util.Iterator;
import kp.AbstractC15565l;
import kp.C15562i;
import kp.InterfaceC15559f;
import no.InterfaceC16567l;
import p765yn.C20771a0;
import to.C18912h;

/* JADX INFO: renamed from: mp.j2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16295j2 {
    /* JADX INFO: renamed from: a */
    public static CharSequence m82320a(InterfaceC15559f interfaceC15559f, int i10) {
        return interfaceC15559f.mo79987f(i10) + ": " + interfaceC15559f.mo79989h(i10).mo79990i();
    }

    /* JADX INFO: renamed from: b */
    public static final int m82321b(InterfaceC15559f interfaceC15559f, InterfaceC15559f[] interfaceC15559fArr) {
        interfaceC15559f.getClass();
        interfaceC15559fArr.getClass();
        int iHashCode = (interfaceC15559f.mo79990i().hashCode() * 31) + Arrays.hashCode(interfaceC15559fArr);
        Iterable<InterfaceC15559f> iterableM79995a = C15562i.m79995a(interfaceC15559f);
        Iterator<InterfaceC15559f> it = iterableM79995a.iterator();
        int iHashCode2 = 1;
        int i10 = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!it.hasNext()) {
                break;
            }
            int i11 = i10 * 31;
            String strMo79990i = it.next().mo79990i();
            if (strMo79990i != null) {
                iHashCode3 = strMo79990i.hashCode();
            }
            i10 = i11 + iHashCode3;
        }
        Iterator<InterfaceC15559f> it2 = iterableM79995a.iterator();
        while (it2.hasNext()) {
            int i12 = iHashCode2 * 31;
            AbstractC15565l abstractC15565lMo79985d = it2.next().mo79985d();
            iHashCode2 = i12 + (abstractC15565lMo79985d != null ? abstractC15565lMo79985d.hashCode() : 0);
        }
        return (((iHashCode * 31) + i10) * 31) + iHashCode2;
    }

    /* JADX INFO: renamed from: c */
    public static final String m82322c(final InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        return C20771a0.m97542h0(C18912h.m91904p(0, interfaceC15559f.mo79986e()), ", ", interfaceC15559f.mo79990i() + '(', ")", 0, null, new InterfaceC16567l() { // from class: mp.i2
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16295j2.m82320a(interfaceC15559f, ((Integer) obj).intValue());
            }
        }, 24, null);
    }
}
