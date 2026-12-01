package p395ih;

import com.baidu.location.BDLocation;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.p055ar.face.algo.FAUEnum;
import com.jieli.jl_rcsp.constant.Command;
import com.umeng.commonsdk.statistics.UMErrorCode;
import gh.AbstractC13982r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.internal.p524ws.WebSocketProtocol;
import org.bouncycastle.math.Primes;
import p373hh.AbstractC14367a;
import p373hh.C14368b;
import p373hh.C14369c;
import p373hh.C14372f;
import p417jh.AbstractC14909j;
import p580qg.C17673h;
import p580qg.C17678m;
import p580qg.C17683r;
import p580qg.C17685t;
import p580qg.EnumC17666a;
import p580qg.EnumC17670e;
import p732xg.C20164a;
import p758yg.C20666a;

/* JADX INFO: renamed from: ih.d */
/* JADX INFO: loaded from: classes4.dex */
public final class C14629d extends AbstractC14367a {

    /* JADX INFO: renamed from: k */
    public static final int[] f80078k = {7, 5, 4, 3, 1};

    /* JADX INFO: renamed from: l */
    public static final int[] f80079l = {4, 20, 52, 104, 204};

    /* JADX INFO: renamed from: m */
    public static final int[] f80080m = {0, 348, 1388, 2948, 3988};

    /* JADX INFO: renamed from: n */
    public static final int[][] f80081n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};

    /* JADX INFO: renamed from: o */
    public static final int[][] f80082o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, 209, FAUEnum.PR_TRACK_FAILED}, new int[]{Command.CMD_ADV_GET_INFO, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{BNExpandConstraintLayout.MIN_DISTANCE, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, 138, 203, 187, 139, FAUEnum.PR_TRACK_ERROR, 196, Command.CMD_SPORTS_INFO_STATUS_SYNC}, new int[]{76, 17, 51, 153, 37, 111, UMErrorCode.E_UM_BE_ERROR_WORK_MODE, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, 200, 178, 112, 125, Command.CMD_NFC_OPERATION}, new int[]{70, 210, 208, 202, 184, 130, 179, 115}, new int[]{134, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{UMErrorCode.E_UM_BE_NOT_MAINPROCESS, 149, 25, 75, 14, 42, WebSocketProtocol.PAYLOAD_SHORT, BDLocation.TypeServerError}, new int[]{79, 26, 78, 23, 69, FAUEnum.PR_TRACK_NO_RESULT, 199, 175}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{161, 61, 183, 127, 170, 88, 53, 159}, new int[]{55, Command.CMD_HEALTH_SETTING, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, 160, 58, 174, 100, 89}};

    /* JADX INFO: renamed from: p */
    public static final int[][] f80083p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    /* JADX INFO: renamed from: g */
    public final List<C14627b> f80084g = new ArrayList(11);

    /* JADX INFO: renamed from: h */
    public final List<C14628c> f80085h = new ArrayList();

    /* JADX INFO: renamed from: i */
    public final int[] f80086i = new int[2];

    /* JADX INFO: renamed from: j */
    public boolean f80087j;

    /* JADX INFO: renamed from: A */
    public static boolean m76156A(C14369c c14369c, boolean z10, boolean z11) {
        return (c14369c.m75139c() == 0 && z10 && z11) ? false : true;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m76157B(Iterable<C14627b> iterable, Iterable<C14628c> iterable2) {
        for (C14628c c14628c : iterable2) {
            for (C14627b c14627b : iterable) {
                Iterator<C14627b> it = c14628c.m76153a().iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (c14627b.equals(it.next())) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m76158C(List<C14627b> list) {
        for (int[] iArr : f80083p) {
            if (list.size() <= iArr.length) {
                for (int i10 = 0; i10 < list.size(); i10++) {
                    if (list.get(i10).m76149a().m75139c() == iArr[i10]) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: E */
    public static void m76159E(Collection<C14627b> collection, Collection<C14628c> collection2) {
        Iterator<C14628c> it = collection2.iterator();
        while (it.hasNext()) {
            C14628c next = it.next();
            if (next.m76153a().size() != collection.size()) {
                Iterator<C14627b> it2 = next.m76153a().iterator();
                do {
                    if (!it2.hasNext()) {
                        it.remove();
                        break;
                    }
                } while (collection.contains(it2.next()));
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public static void m76160G(int[] iArr) {
        int length = iArr.length;
        for (int i10 = 0; i10 < length / 2; i10++) {
            int i11 = iArr[i10];
            int i12 = (length - i10) - 1;
            iArr[i10] = iArr[i12];
            iArr[i12] = i11;
        }
    }

    /* JADX INFO: renamed from: v */
    public static C17683r m76161v(List<C14627b> list) throws C17678m, C17673h {
        String strMo77326d = AbstractC14909j.m77332a(C14626a.m76148a(list)).mo77326d();
        C17685t[] c17685tArrM75137a = list.get(0).m76149a().m75137a();
        C17685t[] c17685tArrM75137a2 = list.get(list.size() - 1).m76149a().m75137a();
        return new C17683r(strMo77326d, null, new C17685t[]{c17685tArrM75137a[0], c17685tArrM75137a[1], c17685tArrM75137a2[0], c17685tArrM75137a2[1]}, EnumC17666a.RSS_EXPANDED);
    }

    /* JADX INFO: renamed from: z */
    public static int m76162z(C20164a c20164a, int i10) {
        return c20164a.m95401h(i10) ? c20164a.m95403j(c20164a.m95404k(i10)) : c20164a.m95404k(c20164a.m95403j(i10));
    }

    /* JADX INFO: renamed from: D */
    public final C14369c m76163D(C20164a c20164a, int i10, boolean z10) {
        int i11;
        int iM95404k;
        int i12;
        int[] iArr = this.f80086i;
        if (z10) {
            int i13 = iArr[0] - 1;
            while (i13 >= 0 && !c20164a.m95401h(i13)) {
                i13--;
            }
            i11 = i13 + 1;
            int[] iArr2 = this.f80086i;
            i12 = iArr2[0] - i11;
            iM95404k = iArr2[1];
        } else {
            i11 = iArr[0];
            iM95404k = c20164a.m95404k(iArr[1] + 1);
            i12 = iM95404k - this.f80086i[1];
        }
        int i14 = iM95404k;
        int i15 = i11;
        int[] iArrM75130j = m75130j();
        System.arraycopy(iArrM75130j, 0, iArrM75130j, 1, iArrM75130j.length - 1);
        iArrM75130j[0] = i12;
        try {
            return new C14369c(AbstractC14367a.m75128q(iArrM75130j, f80081n), new int[]{i15, i14}, i15, i14, i10);
        } catch (C17678m unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: F */
    public C14627b m76164F(C20164a c20164a, List<C14627b> list, int i10) throws C17678m {
        C14369c c14369cM76163D;
        C14368b c14368bM76170w;
        boolean z10 = list.size() % 2 == 0;
        if (this.f80087j) {
            z10 = !z10;
        }
        int iM76162z = -1;
        boolean z11 = true;
        do {
            m76172y(c20164a, list, iM76162z);
            c14369cM76163D = m76163D(c20164a, i10, z10);
            if (c14369cM76163D == null) {
                iM76162z = m76162z(c20164a, this.f80086i[0]);
            } else {
                z11 = false;
            }
        } while (z11);
        C14368b c14368bM76170w2 = m76170w(c20164a, c14369cM76163D, z10, true);
        if (!list.isEmpty() && list.get(list.size() - 1).m76152d()) {
            throw C17678m.m86252a();
        }
        try {
            c14368bM76170w = m76170w(c20164a, c14369cM76163D, z10, false);
        } catch (C17678m unused) {
            c14368bM76170w = null;
        }
        return new C14627b(c14368bM76170w2, c14368bM76170w, c14369cM76163D);
    }

    /* JADX INFO: renamed from: H */
    public final void m76165H(int i10) {
        boolean zM76155c;
        int i11 = 0;
        boolean zM76155c2 = false;
        while (true) {
            if (i11 >= this.f80085h.size()) {
                zM76155c = false;
                break;
            }
            C14628c c14628c = this.f80085h.get(i11);
            int iM76154b = c14628c.m76154b();
            List<C14627b> list = this.f80084g;
            if (iM76154b > i10) {
                zM76155c = c14628c.m76155c(list);
                break;
            } else {
                zM76155c2 = c14628c.m76155c(list);
                i11++;
            }
        }
        if (zM76155c || zM76155c2 || m76157B(this.f80084g, this.f80085h)) {
            return;
        }
        this.f80085h.add(i11, new C14628c(this.f80084g, i10, false));
        m76159E(this.f80084g, this.f80085h);
    }

    @Override // gh.AbstractC13982r
    /* JADX INFO: renamed from: c */
    public C17683r mo73792c(int i10, C20164a c20164a, Map<EnumC17670e, ?> map) throws C17678m, C17673h {
        this.f80084g.clear();
        this.f80087j = false;
        try {
            return m76161v(m76171x(i10, c20164a));
        } catch (C17678m unused) {
            this.f80084g.clear();
            this.f80087j = true;
            return m76161v(m76171x(i10, c20164a));
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m76166r(int i10) throws C17678m {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int iM97274d = C20666a.m97274d(m75133m());
        int iM97274d2 = C20666a.m97274d(m75131k());
        boolean z14 = true;
        if (iM97274d > 13) {
            z11 = true;
            z10 = false;
        } else if (iM97274d < 4) {
            z10 = true;
            z11 = false;
        } else {
            z10 = false;
            z11 = false;
        }
        if (iM97274d2 > 13) {
            z13 = true;
            z12 = false;
        } else if (iM97274d2 < 4) {
            z12 = true;
            z13 = false;
        } else {
            z12 = false;
            z13 = false;
        }
        int i11 = (iM97274d + iM97274d2) - i10;
        boolean z15 = (iM97274d & 1) == 1;
        boolean z16 = (iM97274d2 & 1) == 0;
        if (i11 != -1) {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw C17678m.m86252a();
                }
                if (z15) {
                    if (z16) {
                        throw C17678m.m86252a();
                    }
                    z11 = true;
                } else {
                    if (!z16) {
                        throw C17678m.m86252a();
                    }
                    z13 = true;
                }
            } else if (z15) {
                if (!z16) {
                    throw C17678m.m86252a();
                }
                if (iM97274d < iM97274d2) {
                    z13 = true;
                } else {
                    z12 = true;
                    z11 = true;
                }
            } else if (z16) {
                throw C17678m.m86252a();
            }
            z14 = z10;
        } else if (z15) {
            if (z16) {
                throw C17678m.m86252a();
            }
        } else {
            if (!z16) {
                throw C17678m.m86252a();
            }
            z12 = true;
            z14 = z10;
        }
        if (z14) {
            if (z11) {
                throw C17678m.m86252a();
            }
            AbstractC14367a.m75126o(m75133m(), m75134n());
        }
        if (z11) {
            AbstractC14367a.m75125h(m75133m(), m75134n());
        }
        if (z12) {
            if (z13) {
                throw C17678m.m86252a();
            }
            AbstractC14367a.m75126o(m75131k(), m75134n());
        }
        if (z13) {
            AbstractC14367a.m75125h(m75131k(), m75132l());
        }
    }

    @Override // gh.AbstractC13982r, p580qg.InterfaceC17681p
    public void reset() {
        this.f80084g.clear();
        this.f80085h.clear();
    }

    /* JADX INFO: renamed from: s */
    public final boolean m76167s() {
        C14627b c14627b = this.f80084g.get(0);
        C14368b c14368bM76150b = c14627b.m76150b();
        C14368b c14368bM76151c = c14627b.m76151c();
        if (c14368bM76151c == null) {
            return false;
        }
        int iM75135a = c14368bM76151c.m75135a();
        int i10 = 2;
        for (int i11 = 1; i11 < this.f80084g.size(); i11++) {
            C14627b c14627b2 = this.f80084g.get(i11);
            iM75135a += c14627b2.m76150b().m75135a();
            int i12 = i10 + 1;
            C14368b c14368bM76151c2 = c14627b2.m76151c();
            if (c14368bM76151c2 != null) {
                iM75135a += c14368bM76151c2.m75135a();
                i10 += 2;
            } else {
                i10 = i12;
            }
        }
        return ((i10 + (-4)) * Primes.SMALL_FACTOR_LIMIT) + (iM75135a % Primes.SMALL_FACTOR_LIMIT) == c14368bM76150b.m75136b();
    }

    /* JADX INFO: renamed from: t */
    public final List<C14627b> m76168t(List<C14628c> list, int i10) throws C17678m {
        while (i10 < this.f80085h.size()) {
            C14628c c14628c = this.f80085h.get(i10);
            this.f80084g.clear();
            Iterator<C14628c> it = list.iterator();
            while (it.hasNext()) {
                this.f80084g.addAll(it.next().m76153a());
            }
            this.f80084g.addAll(c14628c.m76153a());
            if (m76158C(this.f80084g)) {
                if (m76167s()) {
                    return this.f80084g;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(c14628c);
                try {
                    return m76168t(arrayList, i10 + 1);
                } catch (C17678m unused) {
                    continue;
                }
            }
            i10++;
        }
        throw C17678m.m86252a();
    }

    /* JADX INFO: renamed from: u */
    public final List<C14627b> m76169u(boolean z10) {
        List<C14627b> listM76168t = null;
        if (this.f80085h.size() > 25) {
            this.f80085h.clear();
            return null;
        }
        this.f80084g.clear();
        if (z10) {
            Collections.reverse(this.f80085h);
        }
        try {
            listM76168t = m76168t(new ArrayList(), 0);
        } catch (C17678m unused) {
        }
        if (z10) {
            Collections.reverse(this.f80085h);
        }
        return listM76168t;
    }

    /* JADX INFO: renamed from: w */
    public C14368b m76170w(C20164a c20164a, C14369c c14369c, boolean z10, boolean z11) throws C17678m {
        int[] iArrM75129i = m75129i();
        Arrays.fill(iArrM75129i, 0);
        if (z11) {
            AbstractC13982r.m73838g(c20164a, c14369c.m75138b()[0], iArrM75129i);
        } else {
            AbstractC13982r.m73837f(c20164a, c14369c.m75138b()[1], iArrM75129i);
            int i10 = 0;
            for (int length = iArrM75129i.length - 1; i10 < length; length--) {
                int i11 = iArrM75129i[i10];
                iArrM75129i[i10] = iArrM75129i[length];
                iArrM75129i[length] = i11;
                i10++;
            }
        }
        float fM97274d = C20666a.m97274d(iArrM75129i) / 17.0f;
        float f10 = (c14369c.m75138b()[1] - c14369c.m75138b()[0]) / 15.0f;
        if (Math.abs(fM97274d - f10) / f10 > 0.3f) {
            throw C17678m.m86252a();
        }
        int[] iArrM75133m = m75133m();
        int[] iArrM75131k = m75131k();
        float[] fArrM75134n = m75134n();
        float[] fArrM75132l = m75132l();
        for (int i12 = 0; i12 < iArrM75129i.length; i12++) {
            float f11 = (iArrM75129i[i12] * 1.0f) / fM97274d;
            int i13 = (int) (0.5f + f11);
            if (i13 <= 0) {
                if (f11 < 0.3f) {
                    throw C17678m.m86252a();
                }
                i13 = 1;
            } else if (i13 > 8) {
                if (f11 > 8.7f) {
                    throw C17678m.m86252a();
                }
                i13 = 8;
            }
            int i14 = i12 / 2;
            if ((i12 & 1) == 0) {
                iArrM75133m[i14] = i13;
                fArrM75134n[i14] = f11 - i13;
            } else {
                iArrM75131k[i14] = i13;
                fArrM75132l[i14] = f11 - i13;
            }
        }
        m76166r(17);
        int iM75139c = (((c14369c.m75139c() * 4) + (z10 ? 0 : 2)) + (!z11 ? 1 : 0)) - 1;
        int i15 = 0;
        int i16 = 0;
        for (int length2 = iArrM75133m.length - 1; length2 >= 0; length2--) {
            if (m76156A(c14369c, z10, z11)) {
                i15 += iArrM75133m[length2] * f80082o[iM75139c][length2 * 2];
            }
            i16 += iArrM75133m[length2];
        }
        int i17 = 0;
        for (int length3 = iArrM75131k.length - 1; length3 >= 0; length3--) {
            if (m76156A(c14369c, z10, z11)) {
                i17 += iArrM75131k[length3] * f80082o[iM75139c][(length3 * 2) + 1];
            }
        }
        int i18 = i15 + i17;
        if ((i16 & 1) != 0 || i16 > 13 || i16 < 4) {
            throw C17678m.m86252a();
        }
        int i19 = (13 - i16) / 2;
        int i20 = f80078k[i19];
        return new C14368b((C14372f.m75152b(iArrM75133m, i20, true) * f80079l[i19]) + C14372f.m75152b(iArrM75131k, 9 - i20, false) + f80080m[i19], i18);
    }

    /* JADX INFO: renamed from: x */
    public List<C14627b> m76171x(int i10, C20164a c20164a) throws C17678m {
        boolean z10 = false;
        while (!z10) {
            try {
                List<C14627b> list = this.f80084g;
                list.add(m76164F(c20164a, list, i10));
            } catch (C17678m e10) {
                if (this.f80084g.isEmpty()) {
                    throw e10;
                }
                z10 = true;
            }
        }
        if (m76167s()) {
            return this.f80084g;
        }
        boolean zIsEmpty = this.f80085h.isEmpty();
        m76165H(i10);
        if (!zIsEmpty) {
            List<C14627b> listM76169u = m76169u(false);
            if (listM76169u != null) {
                return listM76169u;
            }
            List<C14627b> listM76169u2 = m76169u(true);
            if (listM76169u2 != null) {
                return listM76169u2;
            }
        }
        throw C17678m.m86252a();
    }

    /* JADX INFO: renamed from: y */
    public final void m76172y(C20164a c20164a, List<C14627b> list, int i10) throws C17678m {
        int[] iArrM75130j = m75130j();
        iArrM75130j[0] = 0;
        iArrM75130j[1] = 0;
        iArrM75130j[2] = 0;
        iArrM75130j[3] = 0;
        int iM95405l = c20164a.m95405l();
        if (i10 < 0) {
            i10 = list.isEmpty() ? 0 : list.get(list.size() - 1).m76149a().m75138b()[1];
        }
        boolean z10 = list.size() % 2 != 0;
        if (this.f80087j) {
            z10 = !z10;
        }
        boolean z11 = false;
        while (i10 < iM95405l) {
            boolean zM95401h = c20164a.m95401h(i10);
            boolean z12 = !zM95401h;
            if (zM95401h) {
                z11 = z12;
                break;
            } else {
                i10++;
                z11 = z12;
            }
        }
        int i11 = 0;
        boolean z13 = z11;
        int i12 = i10;
        while (i10 < iM95405l) {
            if (c20164a.m95401h(i10) != z13) {
                iArrM75130j[i11] = iArrM75130j[i11] + 1;
            } else {
                if (i11 == 3) {
                    if (z10) {
                        m76160G(iArrM75130j);
                    }
                    if (AbstractC14367a.m75127p(iArrM75130j)) {
                        int[] iArr = this.f80086i;
                        iArr[0] = i12;
                        iArr[1] = i10;
                        return;
                    }
                    if (z10) {
                        m76160G(iArrM75130j);
                    }
                    i12 += iArrM75130j[0] + iArrM75130j[1];
                    iArrM75130j[0] = iArrM75130j[2];
                    iArrM75130j[1] = iArrM75130j[3];
                    iArrM75130j[2] = 0;
                    iArrM75130j[3] = 0;
                    i11--;
                } else {
                    i11++;
                }
                iArrM75130j[i11] = 1;
                z13 = !z13;
            }
            i10++;
        }
        throw C17678m.m86252a();
    }
}
