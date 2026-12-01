package md;

import java.util.ArrayList;
import java.util.List;
import p456ld.C15681b0;
import p456ld.C15686e;
import p456ld.C15715x;
import p640tb.C18798j2;

/* JADX INFO: renamed from: md.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C15952a {

    /* JADX INFO: renamed from: a */
    public final List<byte[]> f84487a;

    /* JADX INFO: renamed from: b */
    public final int f84488b;

    /* JADX INFO: renamed from: c */
    public final int f84489c;

    /* JADX INFO: renamed from: d */
    public final int f84490d;

    /* JADX INFO: renamed from: e */
    public final float f84491e;

    /* JADX INFO: renamed from: f */
    public final String f84492f;

    public C15952a(List<byte[]> list, int i10, int i11, int i12, float f10, String str) {
        this.f84487a = list;
        this.f84488b = i10;
        this.f84489c = i11;
        this.f84490d = i12;
        this.f84491e = f10;
        this.f84492f = str;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m81463a(C15681b0 c15681b0) {
        int iM80428J = c15681b0.m80428J();
        int iM80440e = c15681b0.m80440e();
        c15681b0.m80435Q(iM80428J);
        return C15686e.m80489d(c15681b0.m80439d(), iM80440e, iM80428J);
    }

    /* JADX INFO: renamed from: b */
    public static C15952a m81464b(C15681b0 c15681b0) throws C18798j2 {
        float f10;
        String strM80486a;
        int i10;
        int i11;
        try {
            c15681b0.m80435Q(4);
            int iM80422D = (c15681b0.m80422D() & 3) + 1;
            if (iM80422D == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iM80422D2 = c15681b0.m80422D() & 31;
            for (int i12 = 0; i12 < iM80422D2; i12++) {
                arrayList.add(m81463a(c15681b0));
            }
            int iM80422D3 = c15681b0.m80422D();
            for (int i13 = 0; i13 < iM80422D3; i13++) {
                arrayList.add(m81463a(c15681b0));
            }
            if (iM80422D2 > 0) {
                C15715x.c cVarM80756l = C15715x.m80756l((byte[]) arrayList.get(0), iM80422D, ((byte[]) arrayList.get(0)).length);
                int i14 = cVarM80756l.f83901e;
                int i15 = cVarM80756l.f83902f;
                f10 = cVarM80756l.f83903g;
                strM80486a = C15686e.m80486a(cVarM80756l.f83897a, cVarM80756l.f83898b, cVarM80756l.f83899c);
                i10 = i14;
                i11 = i15;
            } else {
                f10 = 1.0f;
                strM80486a = null;
                i10 = -1;
                i11 = -1;
            }
            return new C15952a(arrayList, iM80422D, i10, i11, f10, strM80486a);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw C18798j2.m91184a("Error parsing AVC config", e10);
        }
    }
}
