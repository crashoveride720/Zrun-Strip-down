package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class ud4 {

    /* JADX INFO: renamed from: a */
    public byte[] f57897a;

    /* JADX INFO: renamed from: b */
    public int f57898b;

    /* JADX INFO: renamed from: c */
    public int f57899c;

    /* JADX INFO: renamed from: d */
    public int f57900d;

    /* JADX INFO: renamed from: e */
    public int f57901e = 0;

    public ud4(byte[] bArr, int i10, int i11) {
        this.f57897a = bArr;
        this.f57899c = i10;
        this.f57900d = i10;
        this.f57898b = i11;
        m56538k();
    }

    /* JADX INFO: renamed from: a */
    public final void m56528a() {
        int i10 = this.f57901e + 1;
        this.f57901e = i10;
        if (i10 == 8) {
            this.f57901e = 0;
            int i11 = this.f57900d;
            this.f57900d = i11 + (true == m56537j(i11 + 1) ? 2 : 1);
        }
        m56538k();
    }

    /* JADX INFO: renamed from: b */
    public final void m56529b(int i10) {
        int i11 = this.f57900d;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        this.f57900d = i13;
        int i14 = this.f57901e + (i10 - (i12 * 8));
        this.f57901e = i14;
        if (i14 > 7) {
            this.f57900d = i13 + 1;
            this.f57901e = i14 - 8;
        }
        while (true) {
            i11++;
            if (i11 > this.f57900d) {
                m56538k();
                return;
            } else if (m56537j(i11)) {
                this.f57900d++;
                i11 += 2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m56530c() {
        int i10 = this.f57901e;
        if (i10 > 0) {
            m56529b(8 - i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m56531d(int i10) {
        int i11 = this.f57900d;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        int i14 = (this.f57901e + i10) - (i12 * 8);
        if (i14 > 7) {
            i13++;
            i14 -= 8;
        }
        while (true) {
            i11++;
            if (i11 > i13 || i13 > this.f57898b) {
                break;
            }
            if (m56537j(i11)) {
                i13++;
                i11 += 2;
            }
        }
        int i15 = this.f57898b;
        if (i13 >= i15) {
            return i13 == i15 && i14 == 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m56532e() {
        int i10 = this.f57897a[this.f57900d] & (128 >> this.f57901e);
        m56528a();
        return i10 != 0;
    }

    /* JADX INFO: renamed from: f */
    public final int m56533f(int i10) {
        int i11;
        this.f57901e += i10;
        int i12 = 0;
        while (true) {
            i11 = this.f57901e;
            int i13 = 2;
            if (i11 <= 8) {
                break;
            }
            int i14 = i11 - 8;
            this.f57901e = i14;
            byte[] bArr = this.f57897a;
            int i15 = this.f57900d;
            i12 |= (bArr[i15] & 255) << i14;
            if (true != m56537j(i15 + 1)) {
                i13 = 1;
            }
            this.f57900d = i15 + i13;
        }
        byte[] bArr2 = this.f57897a;
        int i16 = this.f57900d;
        int i17 = i12 | ((bArr2[i16] & 255) >> (8 - i11));
        int i18 = 32 - i10;
        if (i11 == 8) {
            this.f57901e = 0;
            this.f57900d = i16 + (true != m56537j(i16 + 1) ? 1 : 2);
        }
        int i19 = ((-1) >>> i18) & i17;
        m56538k();
        return i19;
    }

    /* JADX INFO: renamed from: g */
    public final int m56534g() {
        return m56536i();
    }

    /* JADX INFO: renamed from: h */
    public final int m56535h() {
        int iM56536i = m56536i();
        return (iM56536i % 2 == 0 ? -1 : 1) * ((iM56536i + 1) / 2);
    }

    /* JADX INFO: renamed from: i */
    public final int m56536i() {
        int i10 = 0;
        while (!m56532e()) {
            i10++;
        }
        return ((1 << i10) - 1) + (i10 > 0 ? m56533f(i10) : 0);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m56537j(int i10) {
        int i11 = i10 - 2;
        if (this.f57899c > i11 || i10 >= this.f57898b) {
            return false;
        }
        byte[] bArr = this.f57897a;
        return bArr[i10] == 3 && bArr[i11] == 0 && bArr[i10 + (-1)] == 0;
    }

    /* JADX INFO: renamed from: k */
    public final void m56538k() {
        int i10;
        int i11 = this.f57900d;
        boolean z10 = false;
        if (i11 >= 0 && (i11 < (i10 = this.f57898b) || (i11 == i10 && this.f57901e == 0))) {
            z10 = true;
        }
        g64.m49637h(z10);
    }
}
