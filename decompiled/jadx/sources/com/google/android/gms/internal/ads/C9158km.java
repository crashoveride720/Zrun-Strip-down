package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.km */
/* JADX INFO: loaded from: classes4.dex */
public final class C9158km implements InterfaceC9085im {

    /* JADX INFO: renamed from: a */
    public int f51478a = (((((~1539942439) & 2070175971) | 1100945533) + ((1539942439 & (-1166483302)) | (-2145608135))) - 96382817) ^ (1143565421 % 981914693);

    /* JADX INFO: renamed from: b */
    public final byte[] f51479b = new byte[(((((~991039875) & 475472926) | 1225689584) + ((991039875 & 357672014) | 1805818736)) - (-1256743880)) ^ (1671581032 % 1337434154)];

    /* JADX INFO: renamed from: c */
    public final C9233mm f51480c;

    public C9158km(C9233mm c9233mm) {
        this.f51480c = c9233mm;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9085im
    /* JADX INFO: renamed from: a */
    public final C9532um mo50759a(C9532um c9532um, int i10, int i11) {
        if (i10 < 0 || i10 > i11 || i11 > c9532um.f58012a.length) {
            throw new IndexOutOfBoundsException();
        }
        byte[] bArr = new byte[i11 - i10];
        int i12 = 0;
        while (i10 < i11) {
            bArr[i12] = mo50760b(c9532um, i10);
            i10++;
            i12++;
        }
        return C9532um.m56627e(bArr);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9085im
    /* JADX INFO: renamed from: b */
    public final byte mo50760b(C9532um c9532um, int i10) {
        int i11 = ((((~1264448664) & 231739608) | 1128901767) + ((1264448664 & 479203675) | 860794247)) - 1823332376;
        int i12 = 1761855727 % 1384724137;
        int i13 = (((((~143154913) & 992498304) | 439467622) + ((143154913 & 1627930754) | 1212551295)) - (-2089988634)) ^ (2033018190 % 70061690);
        int i14 = ((((~1661299468) & 613450408) | 2017391535) + ((1661299468 & 109051904) | 2071555381)) - (-441392543);
        int i15 = 1694830070 % 1383960411;
        int i16 = i10 >>> i13;
        if (i16 != this.f51478a) {
            this.f51480c.m52933a(i16, this.f51479b);
            this.f51478a = i16;
        }
        int i17 = i14 ^ i15;
        return (byte) (((c9532um.m56632b(i10) ^ this.f51479b[i10 % (i11 ^ i12)]) << i17) >> i17);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9085im
    public final /* bridge */ /* synthetic */ InterfaceC9085im zzc() {
        return new C9158km(this.f51480c);
    }
}
