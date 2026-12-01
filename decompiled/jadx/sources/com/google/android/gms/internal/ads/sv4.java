package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.util.Base64;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes4.dex */
public final class sv4 extends mp4 {

    /* JADX INFO: renamed from: e */
    public z15 f56653e;

    /* JADX INFO: renamed from: f */
    public byte[] f56654f;

    /* JADX INFO: renamed from: g */
    public int f56655g;

    /* JADX INFO: renamed from: h */
    public int f56656h;

    public sv4() {
        super(false);
    }

    @Override // com.google.android.gms.internal.ads.ti5
    /* JADX INFO: renamed from: U0 */
    public final int mo46821U0(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f56656h;
        if (i12 == 0) {
            return -1;
        }
        int iMin = Math.min(i11, i12);
        byte[] bArr2 = this.f56654f;
        String str = m93.f52494a;
        System.arraycopy(bArr2, this.f56655g, bArr, i10, iMin);
        this.f56655g += iMin;
        this.f56656h -= iMin;
        m53063f(iMin);
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: b */
    public final long mo46823b(z15 z15Var) throws IOException {
        m53061d(z15Var);
        this.f56653e = z15Var;
        Uri uriNormalizeScheme = z15Var.f60662a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        g64.m49635f("data".equals(scheme), "Unsupported scheme: %s", scheme);
        String schemeSpecificPart = uriNormalizeScheme.getSchemeSpecificPart();
        String str = m93.f52494a;
        String[] strArrSplit = schemeSpecificPart.split(SystemInfoUtil.COMMA, -1);
        if (strArrSplit.length != 2) {
            throw C8896dj.m48236a("Unexpected URI format: ".concat(String.valueOf(uriNormalizeScheme)), null);
        }
        String str2 = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.f56654f = Base64.decode(str2, 0);
            } catch (IllegalArgumentException e10) {
                throw C8896dj.m48236a("Error while parsing Base64 encoded string: ".concat(String.valueOf(str2)), e10);
            }
        } else {
            this.f56654f = URLDecoder.decode(str2, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
        }
        long j10 = z15Var.f60666e;
        int length = this.f56654f.length;
        if (j10 > length) {
            this.f56654f = null;
            throw new vy4(2008);
        }
        int i10 = (int) j10;
        this.f56655g = i10;
        int i11 = length - i10;
        this.f56656h = i11;
        long j11 = z15Var.f60667f;
        if (j11 != -1) {
            this.f56656h = (int) Math.min(i11, j11);
        }
        m53062e(z15Var);
        return j11 != -1 ? j11 : this.f56656h;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: j */
    public final void mo46826j() {
        if (this.f56654f != null) {
            this.f56654f = null;
            m53064g();
        }
        this.f56653e = null;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    public final Uri zzc() {
        z15 z15Var = this.f56653e;
        if (z15Var != null) {
            return z15Var.f60662a;
        }
        return null;
    }
}
