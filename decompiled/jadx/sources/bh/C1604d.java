package bh;

import p580qg.C17669d;
import p580qg.C17673h;
import p732xg.C20165b;
import p732xg.C20168e;
import p784zg.C21248a;
import p784zg.C21250c;
import p784zg.C21252e;

/* JADX INFO: renamed from: bh.d */
/* JADX INFO: loaded from: classes4.dex */
public final class C1604d {

    /* JADX INFO: renamed from: a */
    public final C21250c f7291a = new C21250c(C21248a.f102991m);

    /* JADX INFO: renamed from: a */
    public final void m8314a(byte[] bArr, int i10) throws C17669d {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = bArr[i11] & 255;
        }
        try {
            this.f7291a.m99087a(iArr, bArr.length - i10);
            for (int i12 = 0; i12 < i10; i12++) {
                bArr[i12] = (byte) iArr[i12];
            }
        } catch (C21252e unused) {
            throw C17669d.m86235a();
        }
    }

    /* JADX INFO: renamed from: b */
    public C20168e m8315b(C20165b c20165b) throws C17673h, C17669d {
        C1601a c1601a = new C1601a(c20165b);
        C1602b[] c1602bArrM8302b = C1602b.m8302b(c1601a.m8295c(), c1601a.m8294b());
        int iM8304c = 0;
        for (C1602b c1602b : c1602bArrM8302b) {
            iM8304c += c1602b.m8304c();
        }
        byte[] bArr = new byte[iM8304c];
        int length = c1602bArrM8302b.length;
        for (int i10 = 0; i10 < length; i10++) {
            C1602b c1602b2 = c1602bArrM8302b[i10];
            byte[] bArrM8303a = c1602b2.m8303a();
            int iM8304c2 = c1602b2.m8304c();
            m8314a(bArrM8303a, iM8304c2);
            for (int i11 = 0; i11 < iM8304c2; i11++) {
                bArr[(i11 * length) + i10] = bArrM8303a[i11];
            }
        }
        return C1603c.m8305a(bArr);
    }
}
