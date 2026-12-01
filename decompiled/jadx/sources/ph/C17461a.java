package ph;

import java.util.List;
import java.util.Map;
import p580qg.C17668c;
import p580qg.C17669d;
import p580qg.C17673h;
import p580qg.C17678m;
import p580qg.C17683r;
import p580qg.C17685t;
import p580qg.EnumC17666a;
import p580qg.EnumC17670e;
import p580qg.EnumC17684s;
import p580qg.InterfaceC17681p;
import p581qh.C17693e;
import p581qh.C17697i;
import p607rh.C18143c;
import p732xg.C20165b;
import p732xg.C20168e;
import p732xg.C20170g;

/* JADX INFO: renamed from: ph.a */
/* JADX INFO: loaded from: classes4.dex */
public class C17461a implements InterfaceC17681p {

    /* JADX INFO: renamed from: b */
    public static final C17685t[] f89042b = new C17685t[0];

    /* JADX INFO: renamed from: a */
    public final C17693e f89043a = new C17693e();

    /* JADX INFO: renamed from: c */
    private static C20165b m85406c(C20165b c20165b) throws C17678m {
        int[] iArrM95422k = c20165b.m95422k();
        int[] iArrM95418g = c20165b.m95418g();
        if (iArrM95422k == null || iArrM95418g == null) {
            throw C17678m.m86252a();
        }
        float fM85407d = m85407d(iArrM95422k, c20165b);
        int i10 = iArrM95422k[1];
        int i11 = iArrM95418g[1];
        int i12 = iArrM95422k[0];
        int i13 = iArrM95418g[0];
        if (i12 >= i13 || i10 >= i11) {
            throw C17678m.m86252a();
        }
        int i14 = i11 - i10;
        if (i14 != i13 - i12 && (i13 = i12 + i14) >= c20165b.m95423l()) {
            throw C17678m.m86252a();
        }
        int iRound = Math.round(((i13 - i12) + 1) / fM85407d);
        int iRound2 = Math.round((i14 + 1) / fM85407d);
        if (iRound <= 0 || iRound2 <= 0) {
            throw C17678m.m86252a();
        }
        if (iRound2 != iRound) {
            throw C17678m.m86252a();
        }
        int i15 = (int) (fM85407d / 2.0f);
        int i16 = i10 + i15;
        int i17 = i12 + i15;
        int i18 = (((int) ((iRound - 1) * fM85407d)) + i17) - i13;
        if (i18 > 0) {
            if (i18 > i15) {
                throw C17678m.m86252a();
            }
            i17 -= i18;
        }
        int i19 = (((int) ((iRound2 - 1) * fM85407d)) + i16) - i11;
        if (i19 > 0) {
            if (i19 > i15) {
                throw C17678m.m86252a();
            }
            i16 -= i19;
        }
        C20165b c20165b2 = new C20165b(iRound, iRound2);
        for (int i20 = 0; i20 < iRound2; i20++) {
            int i21 = ((int) (i20 * fM85407d)) + i16;
            for (int i22 = 0; i22 < iRound; i22++) {
                if (c20165b.m95417f(((int) (i22 * fM85407d)) + i17, i21)) {
                    c20165b2.m95425n(i22, i20);
                }
            }
        }
        return c20165b2;
    }

    /* JADX INFO: renamed from: d */
    public static float m85407d(int[] iArr, C20165b c20165b) throws C17678m {
        int iM95420i = c20165b.m95420i();
        int iM95423l = c20165b.m95423l();
        int i10 = iArr[0];
        boolean z10 = true;
        int i11 = iArr[1];
        int i12 = 0;
        while (i10 < iM95423l && i11 < iM95420i) {
            if (z10 != c20165b.m95417f(i10, i11)) {
                i12++;
                if (i12 == 5) {
                    break;
                }
                z10 = !z10;
            }
            i10++;
            i11++;
        }
        if (i10 == iM95423l || i11 == iM95420i) {
            throw C17678m.m86252a();
        }
        return (i10 - iArr[0]) / 7.0f;
    }

    @Override // p580qg.InterfaceC17681p
    /* JADX INFO: renamed from: a */
    public C17683r mo1149a(C17668c c17668c) throws C17678m, C17673h, C17669d {
        return mo1150b(c17668c, null);
    }

    @Override // p580qg.InterfaceC17681p
    /* JADX INFO: renamed from: b */
    public final C17683r mo1150b(C17668c c17668c, Map<EnumC17670e, ?> map) throws C17678m, C17673h, C17669d {
        C17685t[] c17685tArrM95452b;
        C20168e c20168eM86289c;
        if (map == null || !map.containsKey(EnumC17670e.PURE_BARCODE)) {
            C20170g c20170gM88431e = new C18143c(c17668c.m86229a()).m88431e(map);
            C20168e c20168eM86289c2 = this.f89043a.m86289c(c20170gM88431e.m95451a(), map);
            c17685tArrM95452b = c20170gM88431e.m95452b();
            c20168eM86289c = c20168eM86289c2;
        } else {
            c20168eM86289c = this.f89043a.m86289c(m85406c(c17668c.m86229a()), map);
            c17685tArrM95452b = f89042b;
        }
        if (c20168eM86289c.m95439d() instanceof C17697i) {
            ((C17697i) c20168eM86289c.m95439d()).m86300a(c17685tArrM95452b);
        }
        C17683r c17683r = new C17683r(c20168eM86289c.m95443h(), c20168eM86289c.m95440e(), c17685tArrM95452b, EnumC17666a.QR_CODE);
        List<byte[]> listM95436a = c20168eM86289c.m95436a();
        if (listM95436a != null) {
            c17683r.m86261h(EnumC17684s.BYTE_SEGMENTS, listM95436a);
        }
        String strM95437b = c20168eM86289c.m95437b();
        if (strM95437b != null) {
            c17683r.m86261h(EnumC17684s.ERROR_CORRECTION_LEVEL, strM95437b);
        }
        if (c20168eM86289c.m95444i()) {
            c17683r.m86261h(EnumC17684s.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(c20168eM86289c.m95442g()));
            c17683r.m86261h(EnumC17684s.STRUCTURED_APPEND_PARITY, Integer.valueOf(c20168eM86289c.m95441f()));
        }
        return c17683r;
    }

    @Override // p580qg.InterfaceC17681p
    public void reset() {
    }
}
