package p472m3;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import p567q2.C17591x;
import p567q2.InterfaceC17566j;
import p614rp.C18221f;
import p631t2.C18643w0;

/* JADX INFO: renamed from: m3.j */
/* JADX INFO: loaded from: classes.dex */
public final class C15877j implements InterfaceC15891q {

    /* JADX INFO: renamed from: b */
    public final InterfaceC17566j f84257b;

    /* JADX INFO: renamed from: c */
    public final long f84258c;

    /* JADX INFO: renamed from: d */
    public long f84259d;

    /* JADX INFO: renamed from: f */
    public int f84261f;

    /* JADX INFO: renamed from: g */
    public int f84262g;

    /* JADX INFO: renamed from: e */
    public byte[] f84260e = new byte[65536];

    /* JADX INFO: renamed from: a */
    public final byte[] f84256a = new byte[4096];

    static {
        C17591x.m85906a("media3.extractor");
    }

    public C15877j(InterfaceC17566j interfaceC17566j, long j10, long j11) {
        this.f84257b = interfaceC17566j;
        this.f84259d = j10;
        this.f84258c = j11;
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: a */
    public int mo81217a(int i10) throws IOException {
        int iM81232s = m81232s(i10);
        if (iM81232s == 0) {
            byte[] bArr = this.f84256a;
            iM81232s = m81231r(bArr, 0, Math.min(i10, bArr.length), 0, true);
        }
        m81228o(iM81232s);
        return iM81232s;
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: b */
    public boolean mo81218b(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        if (!mo81225j(i11, z10)) {
            return false;
        }
        System.arraycopy(this.f84260e, this.f84261f - i11, bArr, i10, i11);
        return true;
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: d */
    public void mo81219d() {
        this.f84261f = 0;
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: e */
    public boolean mo81220e(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        int iM81230q = m81230q(bArr, i10, i11);
        while (iM81230q < i11 && iM81230q != -1) {
            iM81230q = m81231r(bArr, i10, i11, iM81230q, z10);
        }
        m81228o(iM81230q);
        return iM81230q != -1;
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: f */
    public long mo81221f() {
        return this.f84259d + ((long) this.f84261f);
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: g */
    public void mo81222g(int i10) throws IOException {
        mo81225j(i10, false);
    }

    @Override // p472m3.InterfaceC15891q
    public long getLength() {
        return this.f84258c;
    }

    @Override // p472m3.InterfaceC15891q
    public long getPosition() {
        return this.f84259d;
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: h */
    public int mo81223h(byte[] bArr, int i10, int i11) throws IOException {
        C15877j c15877j;
        int iMin;
        m81229p(i11);
        int i12 = this.f84262g;
        int i13 = this.f84261f;
        int i14 = i12 - i13;
        if (i14 == 0) {
            c15877j = this;
            iMin = c15877j.m81231r(this.f84260e, i13, i11, 0, true);
            if (iMin == -1) {
                return -1;
            }
            c15877j.f84262g += iMin;
        } else {
            c15877j = this;
            iMin = Math.min(i11, i14);
        }
        System.arraycopy(c15877j.f84260e, c15877j.f84261f, bArr, i10, iMin);
        c15877j.f84261f += iMin;
        return iMin;
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: i */
    public void mo81224i(int i10) throws IOException {
        mo81227m(i10, false);
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: j */
    public boolean mo81225j(int i10, boolean z10) throws IOException {
        m81229p(i10);
        int iM81231r = this.f84262g - this.f84261f;
        while (iM81231r < i10) {
            int i11 = i10;
            boolean z11 = z10;
            iM81231r = m81231r(this.f84260e, this.f84261f, i11, iM81231r, z11);
            if (iM81231r == -1) {
                return false;
            }
            this.f84262g = this.f84261f + iM81231r;
            i10 = i11;
            z10 = z11;
        }
        this.f84261f += i10;
        return true;
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: k */
    public void mo81226k(byte[] bArr, int i10, int i11) throws IOException {
        mo81218b(bArr, i10, i11, false);
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: m */
    public boolean mo81227m(int i10, boolean z10) throws IOException {
        int iM81232s = m81232s(i10);
        while (iM81232s < i10 && iM81232s != -1) {
            iM81232s = m81231r(this.f84256a, -iM81232s, Math.min(i10, this.f84256a.length + iM81232s), iM81232s, z10);
        }
        m81228o(iM81232s);
        return iM81232s != -1;
    }

    /* JADX INFO: renamed from: o */
    public final void m81228o(int i10) {
        if (i10 != -1) {
            this.f84259d += (long) i10;
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m81229p(int i10) {
        int i11 = this.f84261f + i10;
        byte[] bArr = this.f84260e;
        if (i11 > bArr.length) {
            this.f84260e = Arrays.copyOf(this.f84260e, C18643w0.m90436n(bArr.length * 2, 65536 + i11, i11 + 524288));
        }
    }

    /* JADX INFO: renamed from: q */
    public final int m81230q(byte[] bArr, int i10, int i11) {
        int i12 = this.f84262g;
        if (i12 == 0) {
            return 0;
        }
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f84260e, 0, bArr, i10, iMin);
        m81233t(iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: r */
    public final int m81231r(byte[] bArr, int i10, int i11, int i12, boolean z10) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i13 = this.f84257b.read(bArr, i10 + i12, i11 - i12);
        if (i13 != -1) {
            return i12 + i13;
        }
        if (i12 == 0 && z10) {
            return -1;
        }
        C18221f.m88573a();
        return 0;
    }

    @Override // p472m3.InterfaceC15891q, p567q2.InterfaceC17566j
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int iM81230q = m81230q(bArr, i10, i11);
        if (iM81230q == 0) {
            iM81230q = m81231r(bArr, i10, i11, 0, true);
        }
        m81228o(iM81230q);
        return iM81230q;
    }

    @Override // p472m3.InterfaceC15891q
    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        mo81220e(bArr, i10, i11, false);
    }

    /* JADX INFO: renamed from: s */
    public final int m81232s(int i10) {
        int iMin = Math.min(this.f84262g, i10);
        m81233t(iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: t */
    public final void m81233t(int i10) {
        int i11 = this.f84262g - i10;
        this.f84262g = i11;
        this.f84261f = 0;
        byte[] bArr = this.f84260e;
        byte[] bArr2 = i11 < bArr.length - 524288 ? new byte[65536 + i11] : bArr;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this.f84260e = bArr2;
    }
}
