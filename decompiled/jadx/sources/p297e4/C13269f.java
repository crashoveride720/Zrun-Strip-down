package p297e4;

import java.io.IOException;
import p472m3.InterfaceC15891q;
import p631t2.C18615i0;

/* JADX INFO: renamed from: e4.f */
/* JADX INFO: loaded from: classes.dex */
public final class C13269f {

    /* JADX INFO: renamed from: a */
    public final C18615i0 f74850a = new C18615i0(8);

    /* JADX INFO: renamed from: b */
    public int f74851b;

    /* JADX INFO: renamed from: a */
    public final long m71471a(InterfaceC15891q interfaceC15891q) throws IOException {
        int i10 = 0;
        interfaceC15891q.mo81226k(this.f74850a.m90119f(), 0, 1);
        int i11 = this.f74850a.m90119f()[0] & 255;
        if (i11 == 0) {
            return Long.MIN_VALUE;
        }
        int i12 = 128;
        int i13 = 0;
        while ((i11 & i12) == 0) {
            i12 >>= 1;
            i13++;
        }
        int i14 = i11 & (~i12);
        interfaceC15891q.mo81226k(this.f74850a.m90119f(), 1, i13);
        while (i10 < i13) {
            i10++;
            i14 = (this.f74850a.m90119f()[i10] & 255) + (i14 << 8);
        }
        this.f74851b += i13 + 1;
        return i14;
    }

    /* JADX INFO: renamed from: b */
    public boolean m71472b(InterfaceC15891q interfaceC15891q) throws IOException {
        long length = interfaceC15891q.getLength();
        long j10 = 1024;
        if (length != -1 && length <= 1024) {
            j10 = length;
        }
        int i10 = (int) j10;
        interfaceC15891q.mo81226k(this.f74850a.m90119f(), 0, 4);
        long jM90098N = this.f74850a.m90098N();
        this.f74851b = 4;
        while (jM90098N != 440786851) {
            int i11 = this.f74851b + 1;
            this.f74851b = i11;
            if (i11 == i10) {
                return false;
            }
            interfaceC15891q.mo81226k(this.f74850a.m90119f(), 0, 1);
            jM90098N = ((jM90098N << 8) & (-256)) | ((long) (this.f74850a.m90119f()[0] & 255));
        }
        long jM71471a = m71471a(interfaceC15891q);
        long j11 = this.f74851b;
        if (jM71471a != Long.MIN_VALUE && (length == -1 || j11 + jM71471a < length)) {
            while (true) {
                int i12 = this.f74851b;
                long j12 = j11 + jM71471a;
                if (i12 < j12) {
                    if (m71471a(interfaceC15891q) == Long.MIN_VALUE) {
                        return false;
                    }
                    long jM71471a2 = m71471a(interfaceC15891q);
                    if (jM71471a2 < 0 || jM71471a2 > 2147483647L) {
                        return false;
                    }
                    if (jM71471a2 != 0) {
                        int i13 = (int) jM71471a2;
                        interfaceC15891q.mo81222g(i13);
                        this.f74851b += i13;
                    }
                } else if (i12 == j12) {
                    return true;
                }
            }
        }
        return false;
    }
}
