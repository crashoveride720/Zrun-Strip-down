package p614rp;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p627sp.C18532f;
import p765yn.C20792l;

/* JADX INFO: renamed from: rp.v0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C18256v0 extends C18241o {

    /* JADX INFO: renamed from: f */
    public final transient byte[][] f93406f;

    /* JADX INFO: renamed from: g */
    public final transient int[] f93407g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18256v0(byte[][] bArr, int[] iArr) {
        super(C18241o.f93359e.m88731g());
        bArr.getClass();
        iArr.getClass();
        this.f93406f = bArr;
        this.f93407g = iArr;
    }

    @Override // p614rp.C18241o
    /* JADX INFO: renamed from: A */
    public boolean mo88714A(int i10, byte[] bArr, int i11, int i12) {
        bArr.getClass();
        if (i10 < 0 || i10 > m88719F() - i12 || i11 < 0 || i11 > bArr.length - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iM89873b = C18532f.m89873b(this, i10);
        while (i10 < i13) {
            int i14 = iM89873b == 0 ? 0 : m88794N()[iM89873b - 1];
            int i15 = m88794N()[iM89873b] - i14;
            int i16 = m88794N()[m88795O().length + iM89873b];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!C18209b.m88518a(m88795O()[iM89873b], i16 + (i10 - i14), bArr, i11, iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iM89873b++;
        }
        return true;
    }

    @Override // p614rp.C18241o
    /* JADX INFO: renamed from: H */
    public C18241o mo88721H(int i10, int i11) {
        int iM88522e = C18209b.m88522e(this, i11);
        if (i10 < 0) {
            C18254u0.m88793a("beginIndex=", i10, " < 0");
            return null;
        }
        if (iM88522e > m88719F()) {
            throw new IllegalArgumentException(("endIndex=" + iM88522e + " > length(" + m88719F() + ')').toString());
        }
        int i12 = iM88522e - i10;
        if (i12 < 0) {
            C18208a1.m88517a("endIndex=", iM88522e, " < beginIndex=", i10);
            return null;
        }
        if (i10 == 0 && iM88522e == m88719F()) {
            return this;
        }
        if (i10 == iM88522e) {
            return C18241o.f93359e;
        }
        int iM89873b = C18532f.m89873b(this, i10);
        int iM89873b2 = C18532f.m89873b(this, iM88522e - 1);
        byte[][] bArr = (byte[][]) C20792l.m97626m(m88795O(), iM89873b, iM89873b2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iM89873b <= iM89873b2) {
            int i13 = iM89873b;
            int i14 = 0;
            while (true) {
                iArr[i14] = Math.min(m88794N()[i13] - i10, i12);
                int i15 = i14 + 1;
                iArr[i14 + bArr.length] = m88794N()[m88795O().length + i13];
                if (i13 == iM89873b2) {
                    break;
                }
                i13++;
                i14 = i15;
            }
        }
        int i16 = iM89873b != 0 ? m88794N()[iM89873b - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i10 - i16);
        return new C18256v0(bArr, iArr);
    }

    @Override // p614rp.C18241o
    /* JADX INFO: renamed from: J */
    public C18241o mo88722J() {
        return m88796P().mo88722J();
    }

    @Override // p614rp.C18241o
    /* JADX INFO: renamed from: K */
    public byte[] mo88723K() {
        byte[] bArr = new byte[m88719F()];
        int length = m88795O().length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int i13 = m88794N()[length + i10];
            int i14 = m88794N()[i10];
            int i15 = i14 - i11;
            C20792l.m97617d(m88795O()[i10], bArr, i12, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    @Override // p614rp.C18241o
    /* JADX INFO: renamed from: M */
    public void mo88725M(C18231j c18231j, int i10, int i11) {
        c18231j.getClass();
        int i12 = i10 + i11;
        int iM89873b = C18532f.m89873b(this, i10);
        while (i10 < i12) {
            int i13 = iM89873b == 0 ? 0 : m88794N()[iM89873b - 1];
            int i14 = m88794N()[iM89873b] - i13;
            int i15 = m88794N()[m88795O().length + iM89873b];
            int iMin = Math.min(i12, i14 + i13) - i10;
            int i16 = i15 + (i10 - i13);
            C18250s0 c18250s0 = new C18250s0(m88795O()[iM89873b], i16, i16 + iMin, true, false);
            C18250s0 c18250s1 = c18231j.f93333a;
            if (c18250s1 == null) {
                c18250s0.f93399g = c18250s0;
                c18250s0.f93398f = c18250s0;
                c18231j.f93333a = c18250s0;
            } else {
                c18250s1.getClass();
                C18250s0 c18250s2 = c18250s1.f93399g;
                c18250s2.getClass();
                c18250s2.m88783c(c18250s0);
            }
            i10 += iMin;
            iM89873b++;
        }
        c18231j.m88666x0(c18231j.size() + ((long) i11));
    }

    /* JADX INFO: renamed from: N */
    public final int[] m88794N() {
        return this.f93407g;
    }

    /* JADX INFO: renamed from: O */
    public final byte[][] m88795O() {
        return this.f93406f;
    }

    /* JADX INFO: renamed from: P */
    public final C18241o m88796P() {
        return new C18241o(mo88723K());
    }

    @Override // p614rp.C18241o
    /* JADX INFO: renamed from: a */
    public String mo88726a() {
        return m88796P().mo88726a();
    }

    @Override // p614rp.C18241o
    /* JADX INFO: renamed from: c */
    public C18241o mo88728c(String str) throws NoSuchAlgorithmException {
        str.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        int length = m88795O().length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = m88794N()[length + i10];
            int i13 = m88794N()[i10];
            messageDigest.update(m88795O()[i10], i12, i13 - i11);
            i10++;
            i11 = i13;
        }
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new C18241o(bArrDigest);
    }

    @Override // p614rp.C18241o
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C18241o) {
            C18241o c18241o = (C18241o) obj;
            if (c18241o.m88719F() == m88719F() && mo88743z(0, c18241o, 0, m88719F())) {
                return true;
            }
        }
        return false;
    }

    @Override // p614rp.C18241o
    public int hashCode() {
        int iM88732h = m88732h();
        if (iM88732h != 0) {
            return iM88732h;
        }
        int length = m88795O().length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int i13 = m88794N()[length + i10];
            int i14 = m88794N()[i10];
            byte[] bArr = m88795O()[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        m88715B(i11);
        return i11;
    }

    @Override // p614rp.C18241o
    /* JADX INFO: renamed from: l */
    public int mo88733l() {
        return m88794N()[m88795O().length - 1];
    }

    @Override // p614rp.C18241o
    /* JADX INFO: renamed from: n */
    public String mo88735n() {
        return m88796P().mo88735n();
    }

    @Override // p614rp.C18241o
    /* JADX INFO: renamed from: q */
    public int mo88737q(byte[] bArr, int i10) {
        bArr.getClass();
        return m88796P().mo88737q(bArr, i10);
    }

    @Override // p614rp.C18241o
    /* JADX INFO: renamed from: s */
    public byte[] mo88738s() {
        return mo88723K();
    }

    @Override // p614rp.C18241o
    /* JADX INFO: renamed from: t */
    public byte mo88739t(int i10) {
        C18209b.m88519b(m88794N()[m88795O().length - 1], i10, 1L);
        int iM89873b = C18532f.m89873b(this, i10);
        return m88795O()[iM89873b][(i10 - (iM89873b == 0 ? 0 : m88794N()[iM89873b - 1])) + m88794N()[m88795O().length + iM89873b]];
    }

    @Override // p614rp.C18241o
    public String toString() {
        return m88796P().toString();
    }

    @Override // p614rp.C18241o
    /* JADX INFO: renamed from: v */
    public int mo88741v(byte[] bArr, int i10) {
        bArr.getClass();
        return m88796P().mo88741v(bArr, i10);
    }

    @Override // p614rp.C18241o
    /* JADX INFO: renamed from: z */
    public boolean mo88743z(int i10, C18241o c18241o, int i11, int i12) {
        c18241o.getClass();
        if (i10 < 0 || i10 > m88719F() - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iM89873b = C18532f.m89873b(this, i10);
        while (i10 < i13) {
            int i14 = iM89873b == 0 ? 0 : m88794N()[iM89873b - 1];
            int i15 = m88794N()[iM89873b] - i14;
            int i16 = m88794N()[m88795O().length + iM89873b];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!c18241o.mo88714A(i11, m88795O()[iM89873b], i16 + (i10 - i14), iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iM89873b++;
        }
        return true;
    }
}
