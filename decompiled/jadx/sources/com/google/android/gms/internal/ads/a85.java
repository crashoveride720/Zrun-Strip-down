package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class a85 extends z75 {

    /* JADX INFO: renamed from: c */
    public final byte[] f42633c;

    public a85(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.f42633c = bArr;
    }

    @Override // com.google.android.gms.internal.ads.z75
    /* JADX INFO: renamed from: M */
    public final boolean mo46093M(c85 c85Var, int i10, int i11) {
        if (i11 > c85Var.mo46096o()) {
            byte[] bArr = this.f42633c;
            int length = String.valueOf(i11).length();
            int length2 = bArr.length;
            StringBuilder sb2 = new StringBuilder(length + 18 + String.valueOf(length2).length());
            sb2.append("Length too large: ");
            sb2.append(i11);
            sb2.append(length2);
            throw new IllegalArgumentException(sb2.toString());
        }
        int i12 = i10 + i11;
        if (i12 <= c85Var.mo46096o()) {
            if (c85Var instanceof a85) {
                return c85.m47688j(this.f42633c, 0, ((a85) c85Var).f42633c, i10, i11);
            }
            if (!(c85Var instanceof w75)) {
                return c85Var.mo46098r(i10, i12).equals(mo46098r(0, i11));
            }
            w75 w75Var = (w75) c85Var;
            return c85.m47688j(this.f42633c, 0, w75Var.m57278N(), w75Var.m57279O() + i10, i11);
        }
        int iMo46096o = c85Var.mo46096o();
        int length3 = String.valueOf(i10).length();
        StringBuilder sb3 = new StringBuilder(length3 + 24 + String.valueOf(i11).length() + 2 + String.valueOf(iMo46096o).length());
        sb3.append("Ran off end of other: ");
        sb3.append(i10);
        sb3.append(", ");
        sb3.append(i11);
        sb3.append(", ");
        sb3.append(iMo46096o);
        throw new IllegalArgumentException(sb3.toString());
    }

    /* JADX INFO: renamed from: N */
    public final /* synthetic */ byte[] m46094N() {
        return this.f42633c;
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: m */
    public final byte mo46095m(int i10) {
        return this.f42633c[i10];
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: o */
    public final int mo46096o() {
        return this.f42633c.length;
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: q */
    public final c85 mo46097q(int i10, int i11) {
        byte[] bArr = this.f42633c;
        int iM47687i = c85.m47687i(i10, i11, bArr.length);
        return iM47687i == 0 ? c85.f45180b : new w75(bArr, i10, iM47687i);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: r */
    public final c85 mo46098r(int i10, int i11) {
        byte[] bArr = this.f42633c;
        int iM47687i = c85.m47687i(i10, i11, bArr.length);
        return iM47687i == 0 ? c85.f45180b : new w75(bArr, i10, iM47687i);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: s */
    public final void mo46099s(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f42633c, i10, bArr, i11, i12);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: t */
    public final ByteBuffer mo46100t() {
        return ByteBuffer.wrap(this.f42633c).asReadOnlyBuffer();
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: u */
    public final void mo46101u(t75 t75Var) throws IOException {
        byte[] bArr = this.f42633c;
        t75Var.mo51713a(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: v */
    public final String mo46102v(Charset charset) {
        return new String(this.f42633c, charset);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: w */
    public final boolean mo46103w(c85 c85Var) {
        if (c85Var instanceof a85) {
            return Arrays.equals(this.f42633c, ((a85) c85Var).f42633c);
        }
        return c85Var instanceof w75 ? mo46093M(c85Var, 0, this.f42633c.length) : c85Var.mo46103w(this);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: y */
    public final int mo46104y(int i10, int i11, int i12) {
        return x95.m57779c(i10, this.f42633c, i11, i12);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: z */
    public final i85 mo46105z() {
        byte[] bArr = this.f42633c;
        return i85.m50647g(bArr, 0, bArr.length, true);
    }
}
