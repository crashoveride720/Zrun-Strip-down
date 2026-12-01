package p335fh;

import java.util.Map;
import p580qg.C17669d;
import p580qg.C17673h;
import p580qg.EnumC17670e;
import p732xg.C20165b;
import p732xg.C20168e;
import p784zg.C21248a;
import p784zg.C21250c;
import p784zg.C21252e;

/* JADX INFO: renamed from: fh.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C13685c {

    /* JADX INFO: renamed from: a */
    public final C21250c f76499a = new C21250c(C21248a.f102993o);

    /* JADX INFO: renamed from: a */
    public final void m73025a(byte[] bArr, int i10, int i11, int i12, int i13) throws C17669d {
        int i14 = i11 + i12;
        int i15 = i13 == 0 ? 1 : 2;
        int[] iArr = new int[i14 / i15];
        for (int i16 = 0; i16 < i14; i16++) {
            if (i13 == 0 || i16 % 2 == i13 - 1) {
                iArr[i16 / i15] = bArr[i16 + i10] & 255;
            }
        }
        try {
            this.f76499a.m99087a(iArr, i12 / i15);
            for (int i17 = 0; i17 < i11; i17++) {
                if (i13 == 0 || i17 % 2 == i13 - 1) {
                    bArr[i17 + i10] = (byte) iArr[i17 / i15];
                }
            }
        } catch (C21252e unused) {
            throw C17669d.m86235a();
        }
    }

    /* JADX INFO: renamed from: b */
    public C20168e m73026b(C20165b c20165b, Map<EnumC17670e, ?> map) throws C17673h, C17669d {
        byte[] bArr;
        byte[] bArrM73015a = new C13683a(c20165b).m73015a();
        m73025a(bArrM73015a, 0, 10, 10, 0);
        int i10 = bArrM73015a[0] & 15;
        if (i10 == 2 || i10 == 3 || i10 == 4) {
            m73025a(bArrM73015a, 20, 84, 40, 1);
            m73025a(bArrM73015a, 20, 84, 40, 2);
            bArr = new byte[94];
        } else {
            if (i10 != 5) {
                throw C17673h.m86239a();
            }
            m73025a(bArrM73015a, 20, 68, 56, 1);
            m73025a(bArrM73015a, 20, 68, 56, 2);
            bArr = new byte[78];
        }
        System.arraycopy(bArrM73015a, 0, bArr, 0, 10);
        System.arraycopy(bArrM73015a, 20, bArr, 10, bArr.length - 10);
        return C13684b.m73016a(bArr, i10);
    }
}
