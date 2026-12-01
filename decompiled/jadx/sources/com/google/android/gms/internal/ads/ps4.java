package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class ps4 extends mp4 {

    /* JADX INFO: renamed from: e */
    public final or4 f54631e;

    /* JADX INFO: renamed from: f */
    public Uri f54632f;

    /* JADX INFO: renamed from: g */
    public byte[] f54633g;

    /* JADX INFO: renamed from: h */
    public int f54634h;

    /* JADX INFO: renamed from: i */
    public int f54635i;

    /* JADX INFO: renamed from: j */
    public boolean f54636j;

    public ps4(final byte[] bArr) {
        or4 or4Var = new or4() { // from class: com.google.android.gms.internal.ads.nq4
            @Override // com.google.android.gms.internal.ads.or4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ byte[] mo53603a(Uri uri) {
                return bArr;
            }
        };
        super(false);
        this.f54631e = or4Var;
        g64.m49630a(bArr.length > 0);
    }

    @Override // com.google.android.gms.internal.ads.ti5
    /* JADX INFO: renamed from: U0 */
    public final int mo46821U0(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f54635i;
        if (i12 == 0) {
            return -1;
        }
        int iMin = Math.min(i11, i12);
        byte[] bArr2 = this.f54633g;
        bArr2.getClass();
        System.arraycopy(bArr2, this.f54634h, bArr, i10, iMin);
        this.f54634h += iMin;
        this.f54635i -= iMin;
        m53063f(iMin);
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: b */
    public final long mo46823b(z15 z15Var) throws IOException {
        m53061d(z15Var);
        Uri uri = z15Var.f60662a;
        this.f54632f = uri;
        byte[] bArrMo53603a = this.f54631e.mo53603a(uri);
        this.f54633g = bArrMo53603a;
        long j10 = z15Var.f60666e;
        int length = bArrMo53603a.length;
        if (j10 > length) {
            throw new vy4(2008);
        }
        int i10 = (int) j10;
        this.f54634h = i10;
        int i11 = length - i10;
        this.f54635i = i11;
        long j11 = z15Var.f60667f;
        if (j11 != -1) {
            this.f54635i = (int) Math.min(i11, j11);
        }
        this.f54636j = true;
        m53062e(z15Var);
        return j11 != -1 ? j11 : this.f54635i;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: j */
    public final void mo46826j() {
        if (this.f54636j) {
            this.f54636j = false;
            m53064g();
        }
        this.f54632f = null;
        this.f54633g = null;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    public final Uri zzc() {
        return this.f54632f;
    }
}
