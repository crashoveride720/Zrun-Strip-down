package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class mi5 implements ux4 {

    /* JADX INFO: renamed from: a */
    public final ux4 f52637a;

    /* JADX INFO: renamed from: b */
    public long f52638b;

    /* JADX INFO: renamed from: c */
    public Uri f52639c = Uri.EMPTY;

    /* JADX INFO: renamed from: d */
    public Map f52640d = Collections.EMPTY_MAP;

    public mi5(ux4 ux4Var) {
        this.f52637a = ux4Var;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: I0 */
    public final Map mo46820I0() {
        return this.f52637a.mo46820I0();
    }

    @Override // com.google.android.gms.internal.ads.ti5
    /* JADX INFO: renamed from: U0 */
    public final int mo46821U0(byte[] bArr, int i10, int i11) throws IOException {
        int iMo46821U0 = this.f52637a.mo46821U0(bArr, i10, i11);
        if (iMo46821U0 != -1) {
            this.f52638b += (long) iMo46821U0;
        }
        return iMo46821U0;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: a */
    public final void mo46822a(ni5 ni5Var) {
        ni5Var.getClass();
        this.f52637a.mo46822a(ni5Var);
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: b */
    public final long mo46823b(z15 z15Var) throws IOException {
        this.f52639c = z15Var.f60662a;
        this.f52640d = Collections.EMPTY_MAP;
        try {
            long jMo46823b = this.f52637a.mo46823b(z15Var);
            if (zzc() != null) {
            }
            return jMo46823b;
        } finally {
            Uri uriZzc = zzc();
            if (uriZzc != null) {
                this.f52639c = uriZzc;
            }
            this.f52640d = mo46820I0();
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: j */
    public final void mo46826j() throws IOException {
        this.f52637a.mo46826j();
    }

    @Override // com.google.android.gms.internal.ads.ux4
    public final Uri zzc() {
        return this.f52637a.zzc();
    }
}
