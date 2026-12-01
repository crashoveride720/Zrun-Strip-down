package p282dc;

import java.io.IOException;
import p456ld.C15681b0;
import p754yb.InterfaceC20590i;

/* JADX INFO: renamed from: dc.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C13058f {

    /* JADX INFO: renamed from: a */
    public final C15681b0 f73667a = new C15681b0(8);

    /* JADX INFO: renamed from: b */
    public int f73668b;

    /* JADX INFO: renamed from: a */
    public final long m70322a(InterfaceC20590i interfaceC20590i) throws IOException {
        int i10 = 0;
        interfaceC20590i.mo97096k(this.f73667a.m80439d(), 0, 1);
        int i11 = this.f73667a.m80439d()[0] & 255;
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
        interfaceC20590i.mo97096k(this.f73667a.m80439d(), 1, i13);
        while (i10 < i13) {
            i10++;
            i14 = (this.f73667a.m80439d()[i10] & 255) + (i14 << 8);
        }
        this.f73668b += i13 + 1;
        return i14;
    }

    /* JADX INFO: renamed from: b */
    public boolean m70323b(InterfaceC20590i interfaceC20590i) throws IOException {
        long length = interfaceC20590i.getLength();
        long j10 = 1024;
        if (length != -1 && length <= 1024) {
            j10 = length;
        }
        int i10 = (int) j10;
        interfaceC20590i.mo97096k(this.f73667a.m80439d(), 0, 4);
        long jM80424F = this.f73667a.m80424F();
        this.f73668b = 4;
        while (jM80424F != 440786851) {
            int i11 = this.f73668b + 1;
            this.f73668b = i11;
            if (i11 == i10) {
                return false;
            }
            interfaceC20590i.mo97096k(this.f73667a.m80439d(), 0, 1);
            jM80424F = ((jM80424F << 8) & (-256)) | ((long) (this.f73667a.m80439d()[0] & 255));
        }
        long jM70322a = m70322a(interfaceC20590i);
        long j11 = this.f73668b;
        if (jM70322a != Long.MIN_VALUE && (length == -1 || j11 + jM70322a < length)) {
            while (true) {
                int i12 = this.f73668b;
                long j12 = j11 + jM70322a;
                if (i12 < j12) {
                    if (m70322a(interfaceC20590i) == Long.MIN_VALUE) {
                        return false;
                    }
                    long jM70322a2 = m70322a(interfaceC20590i);
                    if (jM70322a2 < 0 || jM70322a2 > 2147483647L) {
                        return false;
                    }
                    if (jM70322a2 != 0) {
                        int i13 = (int) jM70322a2;
                        interfaceC20590i.mo97092g(i13);
                        this.f73668b += i13;
                    }
                } else if (i12 == j12) {
                    return true;
                }
            }
        }
        return false;
    }
}
