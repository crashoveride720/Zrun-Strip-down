package p472m3;

import java.util.ArrayList;
import java.util.List;
import p567q2.C17555d0;
import p631t2.C18615i0;
import p631t2.C18616j;
import p647u2.C18949g;

/* JADX INFO: renamed from: m3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C15865d {

    /* JADX INFO: renamed from: a */
    public final List<byte[]> f84188a;

    /* JADX INFO: renamed from: b */
    public final int f84189b;

    /* JADX INFO: renamed from: c */
    public final int f84190c;

    /* JADX INFO: renamed from: d */
    public final int f84191d;

    /* JADX INFO: renamed from: e */
    public final int f84192e;

    /* JADX INFO: renamed from: f */
    public final int f84193f;

    /* JADX INFO: renamed from: g */
    public final int f84194g;

    /* JADX INFO: renamed from: h */
    public final int f84195h;

    /* JADX INFO: renamed from: i */
    public final int f84196i;

    /* JADX INFO: renamed from: j */
    public final int f84197j;

    /* JADX INFO: renamed from: k */
    public final float f84198k;

    /* JADX INFO: renamed from: l */
    public final String f84199l;

    public C15865d(List<byte[]> list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, float f10, String str) {
        this.f84188a = list;
        this.f84189b = i10;
        this.f84190c = i11;
        this.f84191d = i12;
        this.f84192e = i13;
        this.f84193f = i14;
        this.f84194g = i15;
        this.f84195h = i16;
        this.f84196i = i17;
        this.f84197j = i18;
        this.f84198k = f10;
        this.f84199l = str;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m81135a(C18615i0 c18615i0) {
        int iM90104T = c18615i0.m90104T();
        int iM90120g = c18615i0.m90120g();
        c18615i0.m90114b0(iM90104T);
        return C18616j.m90156l(c18615i0.m90119f(), iM90120g, iM90104T);
    }

    /* JADX INFO: renamed from: b */
    public static C15865d m81136b(C18615i0 c18615i0) throws C17555d0 {
        String strM90150f;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f10;
        int i16;
        int i17;
        try {
            c18615i0.m90114b0(4);
            int iM90096L = (c18615i0.m90096L() & 3) + 1;
            if (iM90096L == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iM90096L2 = c18615i0.m90096L() & 31;
            for (int i18 = 0; i18 < iM90096L2; i18++) {
                arrayList.add(m81135a(c18615i0));
            }
            int iM90096L3 = c18615i0.m90096L();
            for (int i19 = 0; i19 < iM90096L3; i19++) {
                arrayList.add(m81135a(c18615i0));
            }
            if (iM90096L2 > 0) {
                C18949g.m mVarM92059C = C18949g.m92059C((byte[]) arrayList.get(0), C18949g.f96222a.length, ((byte[]) arrayList.get(0)).length);
                int i20 = mVarM92059C.f96289f;
                int i21 = mVarM92059C.f96290g;
                int i22 = mVarM92059C.f96292i + 8;
                int i23 = mVarM92059C.f96293j + 8;
                int i24 = mVarM92059C.f96300q;
                int i25 = mVarM92059C.f96301r;
                int i26 = mVarM92059C.f96302s;
                int i27 = mVarM92059C.f96303t;
                float f11 = mVarM92059C.f96291h;
                strM90150f = C18616j.m90150f(mVarM92059C.f96284a, mVarM92059C.f96285b, mVarM92059C.f96286c);
                i14 = i26;
                i15 = i27;
                f10 = f11;
                i13 = i23;
                i16 = i24;
                i17 = i25;
                i10 = i20;
                i11 = i21;
                i12 = i22;
            } else {
                strM90150f = null;
                i10 = -1;
                i11 = -1;
                i12 = -1;
                i13 = -1;
                i14 = -1;
                i15 = 16;
                f10 = 1.0f;
                i16 = -1;
                i17 = -1;
            }
            return new C15865d(arrayList, iM90096L, i10, i11, i12, i13, i16, i17, i14, i15, f10, strM90150f);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw C17555d0.m85644a("Error parsing AVC config", e10);
        }
    }
}
