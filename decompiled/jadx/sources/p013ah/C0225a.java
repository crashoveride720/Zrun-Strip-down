package p013ah;

import bh.C1604d;
import ch.C2196a;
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
import p732xg.C20165b;
import p732xg.C20168e;
import p732xg.C20170g;

/* JADX INFO: renamed from: ah.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C0225a implements InterfaceC17681p {

    /* JADX INFO: renamed from: b */
    public static final C17685t[] f938b = new C17685t[0];

    /* JADX INFO: renamed from: a */
    public final C1604d f939a = new C1604d();

    /* JADX INFO: renamed from: c */
    public static C20165b m1147c(C20165b c20165b) throws C17678m {
        int[] iArrM95422k = c20165b.m95422k();
        int[] iArrM95418g = c20165b.m95418g();
        if (iArrM95422k == null || iArrM95418g == null) {
            throw C17678m.m86252a();
        }
        int iM1148d = m1148d(iArrM95422k, c20165b);
        int i10 = iArrM95422k[1];
        int i11 = iArrM95418g[1];
        int i12 = iArrM95422k[0];
        int i13 = ((iArrM95418g[0] - i12) + 1) / iM1148d;
        int i14 = ((i11 - i10) + 1) / iM1148d;
        if (i13 <= 0 || i14 <= 0) {
            throw C17678m.m86252a();
        }
        int i15 = iM1148d / 2;
        int i16 = i10 + i15;
        int i17 = i12 + i15;
        C20165b c20165b2 = new C20165b(i13, i14);
        for (int i18 = 0; i18 < i14; i18++) {
            int i19 = (i18 * iM1148d) + i16;
            for (int i20 = 0; i20 < i13; i20++) {
                if (c20165b.m95417f((i20 * iM1148d) + i17, i19)) {
                    c20165b2.m95425n(i20, i18);
                }
            }
        }
        return c20165b2;
    }

    /* JADX INFO: renamed from: d */
    public static int m1148d(int[] iArr, C20165b c20165b) throws C17678m {
        int iM95423l = c20165b.m95423l();
        int i10 = iArr[0];
        int i11 = iArr[1];
        while (i10 < iM95423l && c20165b.m95417f(i10, i11)) {
            i10++;
        }
        if (i10 == iM95423l) {
            throw C17678m.m86252a();
        }
        int i12 = i10 - iArr[0];
        if (i12 != 0) {
            return i12;
        }
        throw C17678m.m86252a();
    }

    @Override // p580qg.InterfaceC17681p
    /* JADX INFO: renamed from: a */
    public C17683r mo1149a(C17668c c17668c) throws C17678m, C17673h, C17669d {
        return mo1150b(c17668c, null);
    }

    @Override // p580qg.InterfaceC17681p
    /* JADX INFO: renamed from: b */
    public C17683r mo1150b(C17668c c17668c, Map<EnumC17670e, ?> map) throws C17678m, C17673h, C17669d {
        C17685t[] c17685tArrM95452b;
        C20168e c20168eM8315b;
        if (map == null || !map.containsKey(EnumC17670e.PURE_BARCODE)) {
            C20170g c20170gM9302b = new C2196a(c17668c.m86229a()).m9302b();
            C20168e c20168eM8315b2 = this.f939a.m8315b(c20170gM9302b.m95451a());
            c17685tArrM95452b = c20170gM9302b.m95452b();
            c20168eM8315b = c20168eM8315b2;
        } else {
            c20168eM8315b = this.f939a.m8315b(m1147c(c17668c.m86229a()));
            c17685tArrM95452b = f938b;
        }
        C17683r c17683r = new C17683r(c20168eM8315b.m95443h(), c20168eM8315b.m95440e(), c17685tArrM95452b, EnumC17666a.DATA_MATRIX);
        List<byte[]> listM95436a = c20168eM8315b.m95436a();
        if (listM95436a != null) {
            c17683r.m86261h(EnumC17684s.BYTE_SEGMENTS, listM95436a);
        }
        String strM95437b = c20168eM8315b.m95437b();
        if (strM95437b != null) {
            c17683r.m86261h(EnumC17684s.ERROR_CORRECTION_LEVEL, strM95437b);
        }
        return c17683r;
    }

    @Override // p580qg.InterfaceC17681p
    public void reset() {
    }
}
