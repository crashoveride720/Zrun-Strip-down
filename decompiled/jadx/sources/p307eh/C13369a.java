package p307eh;

import java.util.Map;
import p335fh.C13685c;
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

/* JADX INFO: renamed from: eh.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C13369a implements InterfaceC17681p {

    /* JADX INFO: renamed from: b */
    public static final C17685t[] f75195b = new C17685t[0];

    /* JADX INFO: renamed from: a */
    public final C13685c f75196a = new C13685c();

    /* JADX INFO: renamed from: c */
    private static C20165b m71802c(C20165b c20165b) throws C17678m {
        int[] iArrM95419h = c20165b.m95419h();
        if (iArrM95419h == null) {
            throw C17678m.m86252a();
        }
        int i10 = iArrM95419h[0];
        int i11 = iArrM95419h[1];
        int i12 = iArrM95419h[2];
        int i13 = iArrM95419h[3];
        C20165b c20165b2 = new C20165b(30, 33);
        for (int i14 = 0; i14 < 33; i14++) {
            int i15 = (((i14 * i13) + (i13 / 2)) / 33) + i11;
            for (int i16 = 0; i16 < 30; i16++) {
                if (c20165b.m95417f(((((i16 * i12) + (i12 / 2)) + (((i14 & 1) * i12) / 2)) / 30) + i10, i15)) {
                    c20165b2.m95425n(i16, i14);
                }
            }
        }
        return c20165b2;
    }

    @Override // p580qg.InterfaceC17681p
    /* JADX INFO: renamed from: a */
    public C17683r mo1149a(C17668c c17668c) throws C17678m, C17673h, C17669d {
        return mo1150b(c17668c, null);
    }

    @Override // p580qg.InterfaceC17681p
    /* JADX INFO: renamed from: b */
    public C17683r mo1150b(C17668c c17668c, Map<EnumC17670e, ?> map) throws C17678m, C17673h, C17669d {
        C20168e c20168eM73026b = this.f75196a.m73026b(m71802c(c17668c.m86229a()), map);
        C17683r c17683r = new C17683r(c20168eM73026b.m95443h(), c20168eM73026b.m95440e(), f75195b, EnumC17666a.MAXICODE);
        String strM95437b = c20168eM73026b.m95437b();
        if (strM95437b != null) {
            c17683r.m86261h(EnumC17684s.ERROR_CORRECTION_LEVEL, strM95437b);
        }
        return c17683r;
    }

    @Override // p580qg.InterfaceC17681p
    public void reset() {
    }
}
