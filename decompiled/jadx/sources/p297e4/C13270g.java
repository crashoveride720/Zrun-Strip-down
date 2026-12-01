package p297e4;

import java.io.IOException;
import p472m3.InterfaceC15891q;
import p614rp.C18248r0;

/* JADX INFO: renamed from: e4.g */
/* JADX INFO: loaded from: classes.dex */
public final class C13270g {

    /* JADX INFO: renamed from: d */
    public static final long[] f74852d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a */
    public final byte[] f74853a = new byte[8];

    /* JADX INFO: renamed from: b */
    public int f74854b;

    /* JADX INFO: renamed from: c */
    public int f74855c;

    /* JADX INFO: renamed from: a */
    public static long m71473a(byte[] bArr, int i10, boolean z10) {
        long j10 = ((long) bArr[0]) & 255;
        if (z10) {
            j10 &= ~f74852d[i10 - 1];
        }
        for (int i11 = 1; i11 < i10; i11++) {
            j10 = (j10 << 8) | (((long) bArr[i11]) & 255);
        }
        return j10;
    }

    /* JADX INFO: renamed from: c */
    public static int m71474c(int i10) {
        int i11 = 0;
        while (true) {
            long[] jArr = f74852d;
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
    public int m71475b() {
        return this.f74855c;
    }

    /* JADX INFO: renamed from: d */
    public long m71476d(InterfaceC15891q interfaceC15891q, boolean z10, boolean z11, int i10) throws IOException {
        if (this.f74854b == 0) {
            if (!interfaceC15891q.mo81220e(this.f74853a, 0, 1, z10)) {
                return -1L;
            }
            int iM71474c = m71474c(this.f74853a[0] & 255);
            this.f74855c = iM71474c;
            if (iM71474c == -1) {
                C18248r0.m88772a("No valid varint length mask found");
                return 0L;
            }
            this.f74854b = 1;
        }
        int i11 = this.f74855c;
        if (i11 > i10) {
            this.f74854b = 0;
            return -2L;
        }
        if (i11 != 1) {
            interfaceC15891q.readFully(this.f74853a, 1, i11 - 1);
        }
        this.f74854b = 0;
        return m71473a(this.f74853a, this.f74855c, z11);
    }

    /* JADX INFO: renamed from: e */
    public void m71477e() {
        this.f74854b = 0;
        this.f74855c = 0;
    }
}
