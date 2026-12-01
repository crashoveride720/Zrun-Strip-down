package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class xx5 implements ux4 {

    /* JADX INFO: renamed from: a */
    public final ux4 f59958a;

    /* JADX INFO: renamed from: b */
    public final int f59959b;

    /* JADX INFO: renamed from: c */
    public final wx5 f59960c;

    /* JADX INFO: renamed from: d */
    public final byte[] f59961d;

    /* JADX INFO: renamed from: e */
    public int f59962e;

    public xx5(ux4 ux4Var, int i10, wx5 wx5Var) {
        g64.m49630a(i10 > 0);
        this.f59958a = ux4Var;
        this.f59959b = i10;
        this.f59960c = wx5Var;
        this.f59961d = new byte[1];
        this.f59962e = i10;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: I0 */
    public final Map mo46820I0() {
        return this.f59958a.mo46820I0();
    }

    @Override // com.google.android.gms.internal.ads.ti5
    /* JADX INFO: renamed from: U0 */
    public final int mo46821U0(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f59962e;
        if (i12 == 0) {
            ux4 ux4Var = this.f59958a;
            byte[] bArr2 = this.f59961d;
            int i13 = 0;
            if (ux4Var.mo46821U0(bArr2, 0, 1) != -1) {
                int i14 = (bArr2[0] & 255) << 4;
                if (i14 != 0) {
                    byte[] bArr3 = new byte[i14];
                    int i15 = i14;
                    while (i15 > 0) {
                        int iMo46821U0 = ux4Var.mo46821U0(bArr3, i13, i15);
                        if (iMo46821U0 != -1) {
                            i13 += iMo46821U0;
                            i15 -= iMo46821U0;
                        }
                    }
                    while (i14 > 0) {
                        int i16 = i14 - 1;
                        if (bArr3[i16] != 0) {
                            break;
                        }
                        i14 = i16;
                    }
                    if (i14 > 0) {
                        this.f59960c.mo50121a(new rq2(bArr3, i14));
                    }
                }
                i12 = this.f59959b;
                this.f59962e = i12;
            }
            return -1;
        }
        int iMo46821U1 = this.f59958a.mo46821U0(bArr, i10, Math.min(i12, i11));
        if (iMo46821U1 != -1) {
            this.f59962e -= iMo46821U1;
        }
        return iMo46821U1;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: a */
    public final void mo46822a(ni5 ni5Var) {
        ni5Var.getClass();
        this.f59958a.mo46822a(ni5Var);
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: b */
    public final long mo46823b(z15 z15Var) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: j */
    public final void mo46826j() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.ux4
    public final Uri zzc() {
        return this.f59958a.zzc();
    }
}
