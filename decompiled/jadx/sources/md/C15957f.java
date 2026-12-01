package md;

import java.util.Collections;
import java.util.List;
import p456ld.C15681b0;
import p456ld.C15686e;
import p456ld.C15715x;
import p640tb.C18798j2;

/* JADX INFO: renamed from: md.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C15957f {

    /* JADX INFO: renamed from: a */
    public final List<byte[]> f84516a;

    /* JADX INFO: renamed from: b */
    public final int f84517b;

    /* JADX INFO: renamed from: c */
    public final int f84518c;

    /* JADX INFO: renamed from: d */
    public final int f84519d;

    /* JADX INFO: renamed from: e */
    public final float f84520e;

    /* JADX INFO: renamed from: f */
    public final String f84521f;

    public C15957f(List<byte[]> list, int i10, int i11, int i12, float f10, String str) {
        this.f84516a = list;
        this.f84517b = i10;
        this.f84518c = i11;
        this.f84519d = i12;
        this.f84520e = f10;
        this.f84521f = str;
    }

    /* JADX INFO: renamed from: a */
    public static C15957f m81484a(C15681b0 c15681b0) throws C18798j2 {
        boolean z10;
        try {
            c15681b0.m80435Q(21);
            int iM80422D = c15681b0.m80422D() & 3;
            int iM80422D2 = c15681b0.m80422D();
            int iM80440e = c15681b0.m80440e();
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                z10 = true;
                if (i11 >= iM80422D2) {
                    break;
                }
                c15681b0.m80435Q(1);
                int iM80428J = c15681b0.m80428J();
                for (int i13 = 0; i13 < iM80428J; i13++) {
                    int iM80428J2 = c15681b0.m80428J();
                    i12 += iM80428J2 + 4;
                    c15681b0.m80435Q(iM80428J2);
                }
                i11++;
            }
            c15681b0.m80434P(iM80440e);
            byte[] bArr = new byte[i12];
            int i14 = -1;
            int i15 = -1;
            float f10 = 1.0f;
            String strM80488c = null;
            int i16 = 0;
            int i17 = 0;
            while (i16 < iM80422D2) {
                int iM80422D3 = c15681b0.m80422D() & 127;
                int iM80428J3 = c15681b0.m80428J();
                int i18 = i10;
                while (i18 < iM80428J3) {
                    int iM80428J4 = c15681b0.m80428J();
                    boolean z11 = z10;
                    byte[] bArr2 = C15715x.f83880a;
                    int i19 = iM80422D;
                    System.arraycopy(bArr2, i10, bArr, i17, bArr2.length);
                    int length = i17 + bArr2.length;
                    System.arraycopy(c15681b0.m80439d(), c15681b0.m80440e(), bArr, length, iM80428J4);
                    if (iM80422D3 == 33 && i18 == 0) {
                        C15715x.a aVarM80752h = C15715x.m80752h(bArr, length, length + iM80428J4);
                        i14 = aVarM80752h.f83891h;
                        i15 = aVarM80752h.f83892i;
                        f10 = aVarM80752h.f83893j;
                        strM80488c = C15686e.m80488c(aVarM80752h.f83884a, aVarM80752h.f83885b, aVarM80752h.f83886c, aVarM80752h.f83887d, aVarM80752h.f83888e, aVarM80752h.f83889f);
                    }
                    i17 = length + iM80428J4;
                    c15681b0.m80435Q(iM80428J4);
                    i18++;
                    z10 = z11;
                    iM80422D = i19;
                    iM80422D2 = iM80422D2;
                    i10 = 0;
                }
                i16++;
                i10 = 0;
            }
            return new C15957f(i12 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iM80422D + 1, i14, i15, f10, strM80488c);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw C18798j2.m91184a("Error parsing HEVC config", e10);
        }
    }
}
