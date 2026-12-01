package p627sp;

import com.baidu.p055ar.C2968b0;
import com.baidu.p055ar.C3091e0;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.EOFException;
import java.util.ArrayList;
import kotlin.jvm.internal.C15526s;
import p614rp.C18231j;
import p614rp.C18238m0;
import p614rp.C18241o;
import p739xn.C20221e0;
import p765yn.C20771a0;
import p765yn.C20808w;

/* JADX INFO: renamed from: sp.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C18531e {

    /* JADX INFO: renamed from: a */
    public static final C18241o f94292a;

    /* JADX INFO: renamed from: b */
    public static final C18241o f94293b;

    /* JADX INFO: renamed from: c */
    public static final C18241o f94294c;

    /* JADX INFO: renamed from: d */
    public static final C18241o f94295d;

    /* JADX INFO: renamed from: e */
    public static final C18241o f94296e;

    static {
        C18241o.a aVar = C18241o.f93358d;
        f94292a = aVar.m88748d(WatchConstant.FAT_FS_ROOT);
        f94293b = aVar.m88748d("\\");
        f94294c = aVar.m88748d("/\\");
        f94295d = aVar.m88748d(".");
        f94296e = aVar.m88748d("..");
    }

    /* JADX INFO: renamed from: j */
    public static final C18238m0 m89862j(C18238m0 c18238m0, C18238m0 c18238m1, boolean z10) {
        c18238m0.getClass();
        c18238m1.getClass();
        if (c18238m1.isAbsolute() || c18238m1.m88701q() != null) {
            return c18238m1;
        }
        C18241o c18241oM89865m = m89865m(c18238m0);
        if (c18241oM89865m == null && (c18241oM89865m = m89865m(c18238m1)) == null) {
            c18241oM89865m = m89871s(C18238m0.f93350c);
        }
        C18231j c18231j = new C18231j();
        c18231j.mo88627Y(c18238m0.m88691b());
        if (c18231j.size() > 0) {
            c18231j.mo88627Y(c18241oM89865m);
        }
        c18231j.mo88627Y(c18238m1.m88691b());
        return m89869q(c18231j, z10);
    }

    /* JADX INFO: renamed from: k */
    public static final C18238m0 m89863k(String str, boolean z10) {
        str.getClass();
        return m89869q(new C18231j().mo88620O(str), z10);
    }

    /* JADX INFO: renamed from: l */
    public static final int m89864l(C18238m0 c18238m0) {
        int iM88712w = C18241o.m88712w(c18238m0.m88691b(), f94292a, 0, 2, null);
        return iM88712w != -1 ? iM88712w : C18241o.m88712w(c18238m0.m88691b(), f94293b, 0, 2, null);
    }

    /* JADX INFO: renamed from: m */
    public static final C18241o m89865m(C18238m0 c18238m0) {
        C18241o c18241oM88691b = c18238m0.m88691b();
        C18241o c18241o = f94292a;
        if (C18241o.m88711r(c18241oM88691b, c18241o, 0, 2, null) != -1) {
            return c18241o;
        }
        C18241o c18241oM88691b2 = c18238m0.m88691b();
        C18241o c18241o2 = f94293b;
        if (C18241o.m88711r(c18241oM88691b2, c18241o2, 0, 2, null) != -1) {
            return c18241o2;
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m89866n(C18238m0 c18238m0) {
        return c18238m0.m88691b().m88729e(f94296e) && (c18238m0.m88691b().m88719F() == 2 || c18238m0.m88691b().mo88743z(c18238m0.m88691b().m88719F() + (-3), f94292a, 0, 1) || c18238m0.m88691b().mo88743z(c18238m0.m88691b().m88719F() + (-3), f94293b, 0, 1));
    }

    /* JADX INFO: renamed from: o */
    public static final int m89867o(C18238m0 c18238m0) {
        if (c18238m0.m88691b().m88719F() == 0) {
            return -1;
        }
        if (c18238m0.m88691b().m88730f(0) == 47) {
            return 1;
        }
        if (c18238m0.m88691b().m88730f(0) == 92) {
            if (c18238m0.m88691b().m88719F() <= 2 || c18238m0.m88691b().m88730f(1) != 92) {
                return 1;
            }
            int iM88736o = c18238m0.m88691b().m88736o(f94293b, 2);
            return iM88736o == -1 ? c18238m0.m88691b().m88719F() : iM88736o;
        }
        if (c18238m0.m88691b().m88719F() > 2 && c18238m0.m88691b().m88730f(1) == 58 && c18238m0.m88691b().m88730f(2) == 92) {
            char cM88730f = (char) c18238m0.m88691b().m88730f(0);
            if ('a' <= cM88730f && cM88730f < '{') {
                return 3;
            }
            if ('A' <= cM88730f && cM88730f < '[') {
                return 3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m89868p(C18231j c18231j, C18241o c18241o) {
        if (!C15526s.m79938b(c18241o, f94293b) || c18231j.size() < 2 || c18231j.m88610F(1L) != 58) {
            return false;
        }
        char cM88610F = (char) c18231j.m88610F(0L);
        if ('a' > cM88610F || cM88610F >= '{') {
            return 'A' <= cM88610F && cM88610F < '[';
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static final C18238m0 m89869q(C18231j c18231j, boolean z10) throws EOFException {
        C18241o c18241o;
        C18241o c18241oMo88603B0;
        c18231j.getClass();
        C18231j c18231j2 = new C18231j();
        C18241o c18241oM89870r = null;
        int i10 = 0;
        while (true) {
            if (!c18231j.mo88619N0(0L, f94292a)) {
                c18241o = f94293b;
                if (!c18231j.mo88619N0(0L, c18241o)) {
                    break;
                }
            }
            byte b10 = c18231j.readByte();
            if (c18241oM89870r == null) {
                c18241oM89870r = m89870r(b10);
            }
            i10++;
        }
        boolean z11 = i10 >= 2 && C15526s.m79938b(c18241oM89870r, c18241o);
        if (z11) {
            c18241oM89870r.getClass();
            c18231j2.mo88627Y(c18241oM89870r);
            c18231j2.mo88627Y(c18241oM89870r);
        } else if (i10 > 0) {
            c18241oM89870r.getClass();
            c18231j2.mo88627Y(c18241oM89870r);
        } else {
            long jMo88631b1 = c18231j.mo88631b1(f94294c);
            if (c18241oM89870r == null) {
                c18241oM89870r = jMo88631b1 == -1 ? m89871s(C18238m0.f93350c) : m89870r(c18231j.m88610F(jMo88631b1));
            }
            if (m89868p(c18231j, c18241oM89870r)) {
                if (jMo88631b1 == 2) {
                    c18231j2.write(c18231j, 3L);
                } else {
                    c18231j2.write(c18231j, 2L);
                }
            }
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
        boolean z12 = c18231j2.size() > 0;
        ArrayList arrayList = new ArrayList();
        while (!c18231j.mo88618M0()) {
            long jMo88631b2 = c18231j.mo88631b1(f94294c);
            if (jMo88631b2 == -1) {
                c18241oMo88603B0 = c18231j.mo88633c1();
            } else {
                c18241oMo88603B0 = c18231j.mo88603B0(jMo88631b2);
                c18231j.readByte();
            }
            C18241o c18241o2 = f94296e;
            if (C15526s.m79938b(c18241oMo88603B0, c18241o2)) {
                if (!z12 || !arrayList.isEmpty()) {
                    if (!z10 || (!z12 && (arrayList.isEmpty() || C15526s.m79938b(C20771a0.m97544j0(arrayList), c18241o2)))) {
                        arrayList.add(c18241oMo88603B0);
                    } else if (!z11 || arrayList.size() != 1) {
                        C20808w.m97749J(arrayList);
                    }
                }
            } else if (!C15526s.m79938b(c18241oMo88603B0, f94295d) && !C15526s.m79938b(c18241oMo88603B0, C18241o.f93359e)) {
                arrayList.add(c18241oMo88603B0);
            }
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 > 0) {
                c18231j2.mo88627Y(c18241oM89870r);
            }
            c18231j2.mo88627Y((C18241o) arrayList.get(i11));
        }
        if (c18231j2.size() == 0) {
            c18231j2.mo88627Y(f94295d);
        }
        return new C18238m0(c18231j2.mo88633c1());
    }

    /* JADX INFO: renamed from: r */
    public static final C18241o m89870r(byte b10) {
        if (b10 == 47) {
            return f94292a;
        }
        if (b10 == 92) {
            return f94293b;
        }
        C3091e0.m13616a("not a directory separator: ", b10);
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static final C18241o m89871s(String str) {
        if (C15526s.m79938b(str, WatchConstant.FAT_FS_ROOT)) {
            return f94292a;
        }
        if (C15526s.m79938b(str, "\\")) {
            return f94293b;
        }
        C2968b0.m13077a("not a directory separator: ", str);
        return null;
    }
}
