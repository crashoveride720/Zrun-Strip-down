package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.Date;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ul */
/* JADX INFO: loaded from: classes4.dex */
public final class C9531ul extends ah5 {

    /* JADX INFO: renamed from: j */
    public Date f57991j;

    /* JADX INFO: renamed from: k */
    public Date f57992k;

    /* JADX INFO: renamed from: l */
    public long f57993l;

    /* JADX INFO: renamed from: m */
    public long f57994m;

    /* JADX INFO: renamed from: n */
    public double f57995n;

    /* JADX INFO: renamed from: o */
    public float f57996o;

    /* JADX INFO: renamed from: p */
    public kh5 f57997p;

    /* JADX INFO: renamed from: q */
    public long f57998q;

    public C9531ul() {
        super("mvhd");
        this.f57995n = 1.0d;
        this.f57996o = 1.0f;
        this.f57997p = kh5.f51422j;
    }

    @Override // com.google.android.gms.internal.ads.yg5
    /* JADX INFO: renamed from: b */
    public final void mo46996b(ByteBuffer byteBuffer) {
        m46266f(byteBuffer);
        if (m46265e() == 1) {
            this.f57991j = fh5.m49267a(C9382ql.m54731d(byteBuffer));
            this.f57992k = fh5.m49267a(C9382ql.m54731d(byteBuffer));
            this.f57993l = C9382ql.m54728a(byteBuffer);
            this.f57994m = C9382ql.m54731d(byteBuffer);
        } else {
            this.f57991j = fh5.m49267a(C9382ql.m54728a(byteBuffer));
            this.f57992k = fh5.m49267a(C9382ql.m54728a(byteBuffer));
            this.f57993l = C9382ql.m54728a(byteBuffer);
            this.f57994m = C9382ql.m54728a(byteBuffer);
        }
        this.f57995n = C9382ql.m54732e(byteBuffer);
        byte[] bArr = new byte[2];
        byteBuffer.get(bArr);
        this.f57996o = ((short) ((bArr[1] & 255) | ((short) (65280 & (bArr[0] << 8))))) / 256.0f;
        C9382ql.m54729b(byteBuffer);
        C9382ql.m54728a(byteBuffer);
        C9382ql.m54728a(byteBuffer);
        this.f57997p = new kh5(C9382ql.m54732e(byteBuffer), C9382ql.m54732e(byteBuffer), C9382ql.m54732e(byteBuffer), C9382ql.m54732e(byteBuffer), C9382ql.m54733f(byteBuffer), C9382ql.m54733f(byteBuffer), C9382ql.m54733f(byteBuffer), C9382ql.m54732e(byteBuffer), C9382ql.m54732e(byteBuffer));
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        this.f57998q = C9382ql.m54728a(byteBuffer);
    }

    /* JADX INFO: renamed from: g */
    public final long m56619g() {
        return this.f57993l;
    }

    /* JADX INFO: renamed from: h */
    public final long m56620h() {
        return this.f57994m;
    }

    public final String toString() {
        return "MovieHeaderBox[creationTime=" + this.f57991j + ";modificationTime=" + this.f57992k + ";timescale=" + this.f57993l + ";duration=" + this.f57994m + ";rate=" + this.f57995n + ";volume=" + this.f57996o + ";matrix=" + this.f57997p + ";nextTrackId=" + this.f57998q + "]";
    }
}
