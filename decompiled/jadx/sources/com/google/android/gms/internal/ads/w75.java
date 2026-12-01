package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public final class w75 extends z75 {

    /* JADX INFO: renamed from: c */
    public final byte[] f58959c;

    /* JADX INFO: renamed from: d */
    public final int f58960d;

    /* JADX INFO: renamed from: e */
    public final int f58961e;

    public w75(byte[] bArr, int i10, int i11) {
        super(null);
        c85.m47687i(i10, i10 + i11, bArr.length);
        this.f58959c = bArr;
        this.f58960d = i10;
        this.f58961e = i11;
    }

    @Override // com.google.android.gms.internal.ads.z75
    /* JADX INFO: renamed from: M */
    public final boolean mo46093M(c85 c85Var, int i10, int i11) {
        if (i11 > c85Var.mo46096o()) {
            int i12 = this.f58961e;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 18 + String.valueOf(i12).length());
            sb2.append("Length too large: ");
            sb2.append(i11);
            sb2.append(i12);
            throw new IllegalArgumentException(sb2.toString());
        }
        int i13 = i10 + i11;
        if (i13 <= c85Var.mo46096o()) {
            if (c85Var instanceof a85) {
                return c85.m47688j(this.f58959c, this.f58960d, ((a85) c85Var).m46094N(), i10, i11);
            }
            if (c85Var instanceof w75) {
                w75 w75Var = (w75) c85Var;
                return c85.m47688j(this.f58959c, this.f58960d, w75Var.f58959c, w75Var.f58960d + i10, i11);
            }
            c85 c85VarMo46098r = c85Var.mo46098r(i10, i13);
            int i14 = this.f58960d;
            return c85VarMo46098r.equals(mo46098r(i14, i11 + i14));
        }
        int iMo46096o = c85Var.mo46096o();
        int length = String.valueOf(i10).length();
        StringBuilder sb3 = new StringBuilder(length + 24 + String.valueOf(i11).length() + 2 + String.valueOf(iMo46096o).length());
        sb3.append("Ran off end of other: ");
        sb3.append(i10);
        sb3.append(", ");
        sb3.append(i11);
        sb3.append(", ");
        sb3.append(iMo46096o);
        throw new IllegalArgumentException(sb3.toString());
    }

    /* JADX INFO: renamed from: N */
    public final /* synthetic */ byte[] m57278N() {
        return this.f58959c;
    }

    /* JADX INFO: renamed from: O */
    public final /* synthetic */ int m57279O() {
        return this.f58960d;
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: m */
    public final byte mo46095m(int i10) {
        return this.f58959c[this.f58960d + i10];
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: o */
    public final int mo46096o() {
        return this.f58961e;
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: q */
    public final c85 mo46097q(int i10, int i11) {
        int iM47687i = c85.m47687i(i10, i11, this.f58961e);
        return iM47687i == 0 ? c85.f45180b : new w75(this.f58959c, this.f58960d + i10, iM47687i);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: r */
    public final c85 mo46098r(int i10, int i11) {
        int iM47687i = c85.m47687i(i10, i11, this.f58961e);
        return iM47687i == 0 ? c85.f45180b : new w75(this.f58959c, this.f58960d + i10, iM47687i);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: s */
    public final void mo46099s(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f58959c, this.f58960d + i10, bArr, i11, i12);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: t */
    public final ByteBuffer mo46100t() {
        return ByteBuffer.wrap(this.f58959c, this.f58960d, this.f58961e).asReadOnlyBuffer();
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: u */
    public final void mo46101u(t75 t75Var) throws IOException {
        t75Var.mo51713a(this.f58959c, this.f58960d, this.f58961e);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: v */
    public final String mo46102v(Charset charset) {
        return new String(this.f58959c, this.f58960d, this.f58961e, charset);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: w */
    public final boolean mo46103w(c85 c85Var) {
        return ((c85Var instanceof a85) || (c85Var instanceof w75)) ? mo46093M(c85Var, 0, this.f58961e) : c85Var.mo46103w(this);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: y */
    public final int mo46104y(int i10, int i11, int i12) {
        return x95.m57779c(i10, this.f58959c, this.f58960d + i11, i12);
    }

    @Override // com.google.android.gms.internal.ads.c85
    /* JADX INFO: renamed from: z */
    public final i85 mo46105z() {
        return i85.m50647g(this.f58959c, this.f58960d, this.f58961e, true);
    }
}
