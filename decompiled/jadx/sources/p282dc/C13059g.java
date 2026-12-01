package p282dc;

import java.io.IOException;
import p614rp.C18248r0;
import p754yb.InterfaceC20590i;

/* JADX INFO: renamed from: dc.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C13059g {

    /* JADX INFO: renamed from: d */
    public static final long[] f73669d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a */
    public final byte[] f73670a = new byte[8];

    /* JADX INFO: renamed from: b */
    public int f73671b;

    /* JADX INFO: renamed from: c */
    public int f73672c;

    /* JADX INFO: renamed from: a */
    public static long m70324a(byte[] bArr, int i10, boolean z10) {
        long j10 = ((long) bArr[0]) & 255;
        if (z10) {
            j10 &= ~f73669d[i10 - 1];
        }
        for (int i11 = 1; i11 < i10; i11++) {
            j10 = (j10 << 8) | (((long) bArr[i11]) & 255);
        }
        return j10;
    }

    /* JADX INFO: renamed from: c */
    public static int m70325c(int i10) {
        int i11 = 0;
        while (true) {
            long[] jArr = f73669d;
            if (i11 >= jArr.length) {
                return -1;
            }
            if ((jArr[i11] & ((long) i10)) != 0) {
                return i11 + 1;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: b */
    public int m70326b() {
        return this.f73672c;
    }

    /* JADX INFO: renamed from: d */
    public long m70327d(InterfaceC20590i interfaceC20590i, boolean z10, boolean z11, int i10) throws IOException {
        if (this.f73671b == 0) {
            if (!interfaceC20590i.mo97091e(this.f73670a, 0, 1, z10)) {
                return -1L;
            }
            int iM70325c = m70325c(this.f73670a[0] & 255);
            this.f73672c = iM70325c;
            if (iM70325c == -1) {
                C18248r0.m88772a("No valid varint length mask found");
                return 0L;
            }
            this.f73671b = 1;
        }
        int i11 = this.f73672c;
        if (i11 > i10) {
            this.f73671b = 0;
            return -2L;
        }
        if (i11 != 1) {
            interfaceC20590i.readFully(this.f73670a, 1, i11 - 1);
        }
        this.f73671b = 0;
        return m70324a(this.f73670a, this.f73672c, z11);
    }

    /* JADX INFO: renamed from: e */
    public void m70328e() {
        this.f73671b = 0;
        this.f73672c = 0;
    }
}
