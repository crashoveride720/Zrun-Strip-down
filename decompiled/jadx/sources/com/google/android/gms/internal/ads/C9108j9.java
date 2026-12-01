package com.google.android.gms.internal.ads;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.j9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9108j9 implements InterfaceC9486td {

    /* JADX INFO: renamed from: a */
    public final int f50678a;

    /* JADX INFO: renamed from: b */
    public final String f50679b;

    /* JADX INFO: renamed from: c */
    public final String f50680c;

    /* JADX INFO: renamed from: d */
    public final int f50681d;

    /* JADX INFO: renamed from: e */
    public final int f50682e;

    /* JADX INFO: renamed from: f */
    public final int f50683f;

    /* JADX INFO: renamed from: g */
    public final int f50684g;

    /* JADX INFO: renamed from: h */
    public final byte[] f50685h;

    public C9108j9(int i10, String str, String str2, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f50678a = i10;
        this.f50679b = str;
        this.f50680c = str2;
        this.f50681d = i11;
        this.f50682e = i12;
        this.f50683f = i13;
        this.f50684g = i14;
        this.f50685h = bArr;
    }

    /* JADX INFO: renamed from: b */
    public static C9108j9 m51185b(rq2 rq2Var) {
        int iM55258b = rq2Var.m55258b();
        String strM58230h = C9676yh.m58230h(rq2Var.m55267k(rq2Var.m55258b(), StandardCharsets.US_ASCII));
        String strM55267k = rq2Var.m55267k(rq2Var.m55258b(), StandardCharsets.UTF_8);
        int iM55258b2 = rq2Var.m55258b();
        int iM55258b3 = rq2Var.m55258b();
        int iM55258b4 = rq2Var.m55258b();
        int iM55258b5 = rq2Var.m55258b();
        int iM55258b6 = rq2Var.m55258b();
        byte[] bArr = new byte[iM55258b6];
        rq2Var.m55243L(bArr, 0, iM55258b6);
        return new C9108j9(iM55258b, strM58230h, strM55267k, iM55258b2, iM55258b3, iM55258b4, iM55258b5, bArr);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9486td
    /* JADX INFO: renamed from: a */
    public final void mo46891a(C9409rb c9409rb) {
        c9409rb.m55035E(this.f50685h, this.f50678a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9108j9.class == obj.getClass()) {
            C9108j9 c9108j9 = (C9108j9) obj;
            if (this.f50678a == c9108j9.f50678a && this.f50679b.equals(c9108j9.f50679b) && this.f50680c.equals(c9108j9.f50680c) && this.f50681d == c9108j9.f50681d && this.f50682e == c9108j9.f50682e && this.f50683f == c9108j9.f50683f && this.f50684g == c9108j9.f50684g && Arrays.equals(this.f50685h, c9108j9.f50685h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((this.f50678a + 527) * 31) + this.f50679b.hashCode()) * 31) + this.f50680c.hashCode()) * 31) + this.f50681d) * 31) + this.f50682e) * 31) + this.f50683f) * 31) + this.f50684g) * 31) + Arrays.hashCode(this.f50685h);
    }

    public final String toString() {
        String str = this.f50679b;
        int length = String.valueOf(str).length();
        String str2 = this.f50680c;
        StringBuilder sb2 = new StringBuilder(length + 32 + str2.length());
        sb2.append("Picture: mimeType=");
        sb2.append(str);
        sb2.append(", description=");
        sb2.append(str2);
        return sb2.toString();
    }
}
