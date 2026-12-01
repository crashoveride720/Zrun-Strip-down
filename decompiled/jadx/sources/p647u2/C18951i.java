package p647u2;

import p631t2.C18598a;

/* JADX INFO: renamed from: u2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C18951i {

    /* JADX INFO: renamed from: a */
    public byte[] f96327a;

    /* JADX INFO: renamed from: b */
    public int f96328b;

    /* JADX INFO: renamed from: c */
    public int f96329c;

    /* JADX INFO: renamed from: d */
    public int f96330d;

    public C18951i(byte[] bArr, int i10, int i11) {
        m92114j(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public final void m92105a() {
        int i10;
        int i11 = this.f96329c;
        C18598a.m90018g(i11 >= 0 && (i11 < (i10 = this.f96328b) || (i11 == i10 && this.f96330d == 0)));
    }

    /* JADX INFO: renamed from: b */
    public void m92106b() {
        int i10 = this.f96330d;
        if (i10 > 0) {
            m92117m(8 - i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m92107c(int i10) {
        int i11 = this.f96329c;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        int i14 = (this.f96330d + i10) - (i12 * 8);
        if (i14 > 7) {
            i13++;
            i14 -= 8;
        }
        while (true) {
            i11++;
            if (i11 > i13 || i13 >= this.f96328b) {
                break;
            }
            if (m92115k(i11)) {
                i13++;
                i11 += 2;
            }
        }
        int i15 = this.f96328b;
        if (i13 >= i15) {
            return i13 == i15 && i14 == 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public boolean m92108d() {
        int i10 = this.f96329c;
        int i11 = this.f96330d;
        int i12 = 0;
        while (this.f96329c < this.f96328b && !m92109e()) {
            i12++;
        }
        boolean z10 = this.f96329c == this.f96328b;
        this.f96329c = i10;
        this.f96330d = i11;
        return !z10 && m92107c((i12 * 2) + 1);
    }

    /* JADX INFO: renamed from: e */
    public boolean m92109e() {
        boolean z10 = (this.f96327a[this.f96329c] & (128 >> this.f96330d)) != 0;
        m92116l();
        return z10;
    }

    /* JADX INFO: renamed from: f */
    public int m92110f(int i10) {
        int i11;
        this.f96330d += i10;
        int i12 = 0;
        while (true) {
            i11 = this.f96330d;
            int i13 = 2;
            if (i11 <= 8) {
                break;
            }
            int i14 = i11 - 8;
            this.f96330d = i14;
            byte[] bArr = this.f96327a;
            int i15 = this.f96329c;
            i12 |= (bArr[i15] & 255) << i14;
            if (!m92115k(i15 + 1)) {
                i13 = 1;
            }
            this.f96329c = i15 + i13;
        }
        byte[] bArr2 = this.f96327a;
        int i16 = this.f96329c;
        int i17 = ((-1) >>> (32 - i10)) & (i12 | ((bArr2[i16] & 255) >> (8 - i11)));
        if (i11 == 8) {
            this.f96330d = 0;
            this.f96329c = i16 + (m92115k(i16 + 1) ? 2 : 1);
        }
        m92105a();
        return i17;
    }

    /* JADX INFO: renamed from: g */
    public final int m92111g() {
        int i10 = 0;
        while (!m92109e()) {
            i10++;
        }
        return ((1 << i10) - 1) + (i10 > 0 ? m92110f(i10) : 0);
    }

    /* JADX INFO: renamed from: h */
    public int m92112h() {
        int iM92111g = m92111g();
        return (iM92111g % 2 == 0 ? -1 : 1) * ((iM92111g + 1) / 2);
    }

    /* JADX INFO: renamed from: i */
    public int m92113i() {
        return m92111g();
    }

    /* JADX INFO: renamed from: j */
    public void m92114j(byte[] bArr, int i10, int i11) {
        this.f96327a = bArr;
        this.f96329c = i10;
        this.f96328b = i11;
        this.f96330d = 0;
        m92105a();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m92115k(int i10) {
        if (2 > i10 || i10 >= this.f96328b) {
            return false;
        }
        byte[] bArr = this.f96327a;
        return bArr[i10] == 3 && bArr[i10 + (-2)] == 0 && bArr[i10 - 1] == 0;
    }

    /* JADX INFO: renamed from: l */
    public void m92116l() {
        int i10 = this.f96330d + 1;
        this.f96330d = i10;
        if (i10 == 8) {
            this.f96330d = 0;
            int i11 = this.f96329c;
            this.f96329c = i11 + (m92115k(i11 + 1) ? 2 : 1);
        }
        m92105a();
    }

    /* JADX INFO: renamed from: m */
    public void m92117m(int i10) {
        int i11 = this.f96329c;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        this.f96329c = i13;
        int i14 = this.f96330d + (i10 - (i12 * 8));
        this.f96330d = i14;
        if (i14 > 7) {
            this.f96329c = i13 + 1;
            this.f96330d = i14 - 8;
        }
        while (true) {
            i11++;
            if (i11 > this.f96329c) {
                m92105a();
                return;
            } else if (m92115k(i11)) {
                this.f96329c++;
                i11 += 2;
            }
        }
    }
}
