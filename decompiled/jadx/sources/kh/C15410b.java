package kh;

import java.util.ArrayList;
import java.util.Map;
import p460lh.C15736j;
import p496nh.C16480a;
import p496nh.C16481b;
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
import p732xg.C20168e;

/* JADX INFO: renamed from: kh.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C15410b implements InterfaceC17681p {

    /* JADX INFO: renamed from: a */
    public static final C17683r[] f83135a = new C17683r[0];

    /* JADX INFO: renamed from: c */
    public static C17683r[] m79761c(C17668c c17668c, Map<EnumC17670e, ?> map, boolean z10) throws C17678m, C17673h, C17669d {
        ArrayList arrayList = new ArrayList();
        C16481b c16481bM82808c = C16480a.m82808c(c17668c, map, z10);
        for (C17685t[] c17685tArr : c16481bM82808c.m82814b()) {
            C20168e c20168eM80860i = C15736j.m80860i(c16481bM82808c.m82813a(), c17685tArr[4], c17685tArr[5], c17685tArr[6], c17685tArr[7], m79764f(c17685tArr), m79762d(c17685tArr));
            C17683r c17683r = new C17683r(c20168eM80860i.m95443h(), c20168eM80860i.m95440e(), c17685tArr, EnumC17666a.PDF_417);
            c17683r.m86261h(EnumC17684s.ERROR_CORRECTION_LEVEL, c20168eM80860i.m95437b());
            C15411c c15411c = (C15411c) c20168eM80860i.m95439d();
            if (c15411c != null) {
                c17683r.m86261h(EnumC17684s.PDF417_EXTRA_METADATA, c15411c);
            }
            arrayList.add(c17683r);
        }
        return (C17683r[]) arrayList.toArray(f83135a);
    }

    /* JADX INFO: renamed from: d */
    public static int m79762d(C17685t[] c17685tArr) {
        return Math.max(Math.max(m79763e(c17685tArr[0], c17685tArr[4]), (m79763e(c17685tArr[6], c17685tArr[2]) * 17) / 18), Math.max(m79763e(c17685tArr[1], c17685tArr[5]), (m79763e(c17685tArr[7], c17685tArr[3]) * 17) / 18));
    }

    /* JADX INFO: renamed from: e */
    public static int m79763e(C17685t c17685t, C17685t c17685t2) {
        if (c17685t == null || c17685t2 == null) {
            return 0;
        }
        return (int) Math.abs(c17685t.m86265c() - c17685t2.m86265c());
    }

    /* JADX INFO: renamed from: f */
    public static int m79764f(C17685t[] c17685tArr) {
        return Math.min(Math.min(m79765g(c17685tArr[0], c17685tArr[4]), (m79765g(c17685tArr[6], c17685tArr[2]) * 17) / 18), Math.min(m79765g(c17685tArr[1], c17685tArr[5]), (m79765g(c17685tArr[7], c17685tArr[3]) * 17) / 18));
    }

    /* JADX INFO: renamed from: g */
    public static int m79765g(C17685t c17685t, C17685t c17685t2) {
        if (c17685t == null || c17685t2 == null) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.abs(c17685t.m86265c() - c17685t2.m86265c());
    }

    @Override // p580qg.InterfaceC17681p
    /* JADX INFO: renamed from: a */
    public C17683r mo1149a(C17668c c17668c) throws C17678m, C17673h, C17669d {
        return mo1150b(c17668c, null);
    }

    @Override // p580qg.InterfaceC17681p
    /* JADX INFO: renamed from: b */
    public C17683r mo1150b(C17668c c17668c, Map<EnumC17670e, ?> map) throws C17678m, C17673h, C17669d {
        C17683r c17683r;
        C17683r[] c17683rArrM79761c = m79761c(c17668c, map, false);
        if (c17683rArrM79761c.length == 0 || (c17683r = c17683rArrM79761c[0]) == null) {
            throw C17678m.m86252a();
        }
        return c17683r;
    }

    @Override // p580qg.InterfaceC17681p
    public void reset() {
    }
}
