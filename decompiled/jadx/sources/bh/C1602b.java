package bh;

import p614rp.C18246q0;

/* JADX INFO: renamed from: bh.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C1602b {

    /* JADX INFO: renamed from: a */
    public final int f7275a;

    /* JADX INFO: renamed from: b */
    public final byte[] f7276b;

    public C1602b(int i10, byte[] bArr) {
        this.f7275a = i10;
        this.f7276b = bArr;
    }

    /* JADX INFO: renamed from: b */
    public static C1602b[] m8302b(byte[] bArr, C1605e c1605e) {
        C1605e.c cVarM8320d = c1605e.m8320d();
        C1605e.b[] bVarArrM8327a = cVarM8320d.m8327a();
        int iM8325a = 0;
        for (C1605e.b bVar : bVarArrM8327a) {
            iM8325a += bVar.m8325a();
        }
        C1602b[] c1602bArr = new C1602b[iM8325a];
        int i10 = 0;
        for (C1605e.b bVar2 : bVarArrM8327a) {
            int i11 = 0;
            while (i11 < bVar2.m8325a()) {
                int iM8326b = bVar2.m8326b();
                c1602bArr[i10] = new C1602b(iM8326b, new byte[cVarM8320d.m8328b() + iM8326b]);
                i11++;
                i10++;
            }
        }
        int length = c1602bArr[0].f7276b.length - cVarM8320d.m8328b();
        int i12 = length - 1;
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            int i15 = 0;
            while (i15 < i10) {
                c1602bArr[i15].f7276b[i14] = bArr[i13];
                i15++;
                i13++;
            }
        }
        boolean z10 = c1605e.m8324i() == 24;
        int i16 = z10 ? 8 : i10;
        int i17 = 0;
        while (i17 < i16) {
            c1602bArr[i17].f7276b[i12] = bArr[i13];
            i17++;
            i13++;
        }
        int length2 = c1602bArr[0].f7276b.length;
        while (length < length2) {
            int i18 = 0;
            while (i18 < i10) {
                int i19 = z10 ? (i18 + 8) % i10 : i18;
                c1602bArr[i19].f7276b[(!z10 || i19 <= 7) ? length : length - 1] = bArr[i13];
                i18++;
                i13++;
            }
            length++;
        }
        if (i13 == bArr.length) {
            return c1602bArr;
        }
        C18246q0.m88765a();
        return null;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m8303a() {
        return this.f7276b;
    }

    /* JADX INFO: renamed from: c */
    public int m8304c() {
        return this.f7275a;
    }
}
