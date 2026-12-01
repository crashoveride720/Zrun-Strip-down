package p454l8;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import p614rp.C18248r0;

/* JADX INFO: renamed from: l8.d */
/* JADX INFO: loaded from: classes3.dex */
public class C15657d {

    /* JADX INFO: renamed from: b */
    public ByteBuffer f83738b;

    /* JADX INFO: renamed from: c */
    public C15656c f83739c;

    /* JADX INFO: renamed from: a */
    public final byte[] f83737a = new byte[256];

    /* JADX INFO: renamed from: d */
    public int f83740d = 0;

    /* JADX INFO: renamed from: a */
    public void m80336a() {
        this.f83738b = null;
        this.f83739c = null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m80337b() {
        return this.f83739c.f83725b != 0;
    }

    /* JADX INFO: renamed from: c */
    public C15656c m80338c() {
        if (this.f83738b == null) {
            C18248r0.m88772a("You must call setData() before parseHeader()");
            return null;
        }
        if (m80337b()) {
            return this.f83739c;
        }
        m80346k();
        if (!m80337b()) {
            m80343h();
            C15656c c15656c = this.f83739c;
            if (c15656c.f83726c < 0) {
                c15656c.f83725b = 1;
            }
        }
        return this.f83739c;
    }

    /* JADX INFO: renamed from: d */
    public final int m80339d() {
        try {
            return this.f83738b.get() & 255;
        } catch (Exception unused) {
            this.f83739c.f83725b = 1;
            return 0;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m80340e() {
        this.f83739c.f83727d.f83713a = m80349n();
        this.f83739c.f83727d.f83714b = m80349n();
        this.f83739c.f83727d.f83715c = m80349n();
        this.f83739c.f83727d.f83716d = m80349n();
        int iM80339d = m80339d();
        boolean z10 = (iM80339d & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iM80339d & 7) + 1);
        C15655b c15655b = this.f83739c.f83727d;
        c15655b.f83717e = (iM80339d & 64) != 0;
        if (z10) {
            c15655b.f83723k = m80342g(iPow);
        } else {
            c15655b.f83723k = null;
        }
        this.f83739c.f83727d.f83722j = this.f83738b.position();
        m80353r();
        if (m80337b()) {
            return;
        }
        C15656c c15656c = this.f83739c;
        c15656c.f83726c++;
        c15656c.f83728e.add(c15656c.f83727d);
    }

    /* JADX INFO: renamed from: f */
    public final void m80341f() {
        int iM80339d = m80339d();
        this.f83740d = iM80339d;
        if (iM80339d <= 0) {
            return;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            try {
                int i12 = this.f83740d;
                if (i10 >= i12) {
                    return;
                }
                i11 = i12 - i10;
                this.f83738b.get(this.f83737a, i10, i11);
                i10 += i11;
            } catch (Exception e10) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i10 + " count: " + i11 + " blockSize: " + this.f83740d, e10);
                }
                this.f83739c.f83725b = 1;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final int[] m80342g(int i10) {
        byte[] bArr = new byte[i10 * 3];
        int[] iArr = null;
        try {
            this.f83738b.get(bArr);
            iArr = new int[256];
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = bArr[i12] & 255;
                int i14 = i12 + 2;
                int i15 = bArr[i12 + 1] & 255;
                i12 += 3;
                int i16 = i11 + 1;
                iArr[i11] = (i15 << 8) | (i13 << 16) | (-16777216) | (bArr[i14] & 255);
                i11 = i16;
            }
            return iArr;
        } catch (BufferUnderflowException e10) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e10);
            }
            this.f83739c.f83725b = 1;
            return iArr;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m80343h() {
        m80344i(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: i */
    public final void m80344i(int i10) {
        boolean z10 = false;
        while (!z10 && !m80337b() && this.f83739c.f83726c <= i10) {
            int iM80339d = m80339d();
            if (iM80339d == 33) {
                int iM80339d2 = m80339d();
                if (iM80339d2 == 1) {
                    m80352q();
                } else if (iM80339d2 == 249) {
                    this.f83739c.f83727d = new C15655b();
                    m80345j();
                } else if (iM80339d2 == 254) {
                    m80352q();
                } else if (iM80339d2 != 255) {
                    m80352q();
                } else {
                    m80341f();
                    StringBuilder sb2 = new StringBuilder();
                    for (int i11 = 0; i11 < 11; i11++) {
                        sb2.append((char) this.f83737a[i11]);
                    }
                    if (sb2.toString().equals("NETSCAPE2.0")) {
                        m80348m();
                    } else {
                        m80352q();
                    }
                }
            } else if (iM80339d == 44) {
                C15656c c15656c = this.f83739c;
                if (c15656c.f83727d == null) {
                    c15656c.f83727d = new C15655b();
                }
                m80340e();
            } else if (iM80339d != 59) {
                this.f83739c.f83725b = 1;
            } else {
                z10 = true;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m80345j() {
        m80339d();
        int iM80339d = m80339d();
        C15655b c15655b = this.f83739c.f83727d;
        int i10 = (iM80339d & 28) >> 2;
        c15655b.f83719g = i10;
        if (i10 == 0) {
            c15655b.f83719g = 1;
        }
        c15655b.f83718f = (iM80339d & 1) != 0;
        int iM80349n = m80349n();
        if (iM80349n < 2) {
            iM80349n = 10;
        }
        C15655b c15655b2 = this.f83739c.f83727d;
        c15655b2.f83721i = iM80349n * 10;
        c15655b2.f83720h = m80339d();
        m80339d();
    }

    /* JADX INFO: renamed from: k */
    public final void m80346k() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 6; i10++) {
            sb2.append((char) m80339d());
        }
        if (!sb2.toString().startsWith("GIF")) {
            this.f83739c.f83725b = 1;
            return;
        }
        m80347l();
        if (!this.f83739c.f83731h || m80337b()) {
            return;
        }
        C15656c c15656c = this.f83739c;
        c15656c.f83724a = m80342g(c15656c.f83732i);
        C15656c c15656c2 = this.f83739c;
        c15656c2.f83735l = c15656c2.f83724a[c15656c2.f83733j];
    }

    /* JADX INFO: renamed from: l */
    public final void m80347l() {
        this.f83739c.f83729f = m80349n();
        this.f83739c.f83730g = m80349n();
        int iM80339d = m80339d();
        C15656c c15656c = this.f83739c;
        c15656c.f83731h = (iM80339d & 128) != 0;
        c15656c.f83732i = (int) Math.pow(2.0d, (iM80339d & 7) + 1);
        this.f83739c.f83733j = m80339d();
        this.f83739c.f83734k = m80339d();
    }

    /* JADX INFO: renamed from: m */
    public final void m80348m() {
        do {
            m80341f();
            byte[] bArr = this.f83737a;
            if (bArr[0] == 1) {
                this.f83739c.f83736m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f83740d <= 0) {
                return;
            }
        } while (!m80337b());
    }

    /* JADX INFO: renamed from: n */
    public final int m80349n() {
        return this.f83738b.getShort();
    }

    /* JADX INFO: renamed from: o */
    public final void m80350o() {
        this.f83738b = null;
        Arrays.fill(this.f83737a, (byte) 0);
        this.f83739c = new C15656c();
        this.f83740d = 0;
    }

    /* JADX INFO: renamed from: p */
    public C15657d m80351p(ByteBuffer byteBuffer) {
        m80350o();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f83738b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f83738b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    /* JADX INFO: renamed from: q */
    public final void m80352q() {
        int iM80339d;
        do {
            iM80339d = m80339d();
            this.f83738b.position(Math.min(this.f83738b.position() + iM80339d, this.f83738b.limit()));
        } while (iM80339d > 0);
    }

    /* JADX INFO: renamed from: r */
    public final void m80353r() {
        m80339d();
        m80352q();
    }
}
