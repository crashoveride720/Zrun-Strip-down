package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class nu0 implements ux4 {

    /* JADX INFO: renamed from: a */
    public final ux4 f53523a;

    /* JADX INFO: renamed from: b */
    public final long f53524b;

    /* JADX INFO: renamed from: c */
    public final ux4 f53525c;

    /* JADX INFO: renamed from: d */
    public long f53526d;

    /* JADX INFO: renamed from: e */
    public Uri f53527e;

    public nu0(ux4 ux4Var, int i10, ux4 ux4Var2) {
        this.f53523a = ux4Var;
        this.f53524b = i10;
        this.f53525c = ux4Var2;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: I0 */
    public final Map mo46820I0() {
        return p94.m54186a();
    }

    @Override // com.google.android.gms.internal.ads.ti5
    /* JADX INFO: renamed from: U0 */
    public final int mo46821U0(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        long j10 = this.f53526d;
        long j11 = this.f53524b;
        if (j10 < j11) {
            int iMo46821U0 = this.f53523a.mo46821U0(bArr, i10, (int) Math.min(i11, j11 - j10));
            long j12 = this.f53526d + ((long) iMo46821U0);
            this.f53526d = j12;
            i12 = iMo46821U0;
            j10 = j12;
        } else {
            i12 = 0;
        }
        if (j10 < j11) {
            return i12;
        }
        int iMo46821U1 = this.f53525c.mo46821U0(bArr, i10 + i12, i11 - i12);
        int i13 = i12 + iMo46821U1;
        this.f53526d += (long) iMo46821U1;
        return i13;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: a */
    public final void mo46822a(ni5 ni5Var) {
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: b */
    public final long mo46823b(z15 z15Var) throws IOException {
        Uri uri;
        z15 z15Var2;
        Uri uri2 = z15Var.f60662a;
        this.f53527e = uri2;
        long j10 = z15Var.f60666e;
        long j11 = this.f53524b;
        z15 z15Var3 = null;
        if (j10 >= j11) {
            uri = uri2;
            z15Var2 = null;
        } else {
            long j12 = z15Var.f60667f;
            long jMin = j11 - j10;
            if (j12 != -1) {
                jMin = Math.min(j12, jMin);
            }
            uri = uri2;
            z15Var2 = new z15(uri, j10, jMin, null);
        }
        long j13 = z15Var.f60667f;
        if (j13 == -1 || j10 + j13 > j11) {
            z15Var3 = new z15(uri, Math.max(j11, j10), j13 != -1 ? Math.min(j13, (j10 + j13) - j11) : -1L, null);
        }
        long jMo46823b = z15Var2 != null ? this.f53523a.mo46823b(z15Var2) : 0L;
        long jMo46823b2 = z15Var3 != null ? this.f53525c.mo46823b(z15Var3) : 0L;
        this.f53526d = j10;
        if (jMo46823b == -1 || jMo46823b2 == -1) {
            return -1L;
        }
        return jMo46823b + jMo46823b2;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: j */
    public final void mo46826j() throws IOException {
        this.f53523a.mo46826j();
        this.f53525c.mo46826j();
    }

    @Override // com.google.android.gms.internal.ads.ux4
    public final Uri zzc() {
        return this.f53527e;
    }
}
