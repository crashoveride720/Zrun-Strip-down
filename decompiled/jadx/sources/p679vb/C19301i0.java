package p679vb;

import com.baidu.platform.comapi.UIMsg;
import java.nio.ShortBuffer;
import java.util.Arrays;
import p456ld.C15678a;

/* JADX INFO: renamed from: vb.i0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19301i0 {

    /* JADX INFO: renamed from: a */
    public final int f97520a;

    /* JADX INFO: renamed from: b */
    public final int f97521b;

    /* JADX INFO: renamed from: c */
    public final float f97522c;

    /* JADX INFO: renamed from: d */
    public final float f97523d;

    /* JADX INFO: renamed from: e */
    public final float f97524e;

    /* JADX INFO: renamed from: f */
    public final int f97525f;

    /* JADX INFO: renamed from: g */
    public final int f97526g;

    /* JADX INFO: renamed from: h */
    public final int f97527h;

    /* JADX INFO: renamed from: i */
    public final short[] f97528i;

    /* JADX INFO: renamed from: j */
    public short[] f97529j;

    /* JADX INFO: renamed from: k */
    public int f97530k;

    /* JADX INFO: renamed from: l */
    public short[] f97531l;

    /* JADX INFO: renamed from: m */
    public int f97532m;

    /* JADX INFO: renamed from: n */
    public short[] f97533n;

    /* JADX INFO: renamed from: o */
    public int f97534o;

    /* JADX INFO: renamed from: p */
    public int f97535p;

    /* JADX INFO: renamed from: q */
    public int f97536q;

    /* JADX INFO: renamed from: r */
    public int f97537r;

    /* JADX INFO: renamed from: s */
    public int f97538s;

    /* JADX INFO: renamed from: t */
    public int f97539t;

    /* JADX INFO: renamed from: u */
    public int f97540u;

    /* JADX INFO: renamed from: v */
    public int f97541v;

    public C19301i0(int i10, int i11, float f10, float f11, int i12) {
        this.f97520a = i10;
        this.f97521b = i11;
        this.f97522c = f10;
        this.f97523d = f11;
        this.f97524e = i10 / i12;
        this.f97525f = i10 / UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE;
        int i13 = i10 / 65;
        this.f97526g = i13;
        int i14 = i13 * 2;
        this.f97527h = i14;
        this.f97528i = new short[i14];
        this.f97529j = new short[i14 * i11];
        this.f97531l = new short[i14 * i11];
        this.f97533n = new short[i14 * i11];
    }

    /* JADX INFO: renamed from: p */
    public static void m93254p(int i10, int i11, short[] sArr, int i12, short[] sArr2, int i13, short[] sArr3, int i14) {
        for (int i15 = 0; i15 < i11; i15++) {
            int i16 = (i12 * i11) + i15;
            int i17 = (i14 * i11) + i15;
            int i18 = (i13 * i11) + i15;
            for (int i19 = 0; i19 < i10; i19++) {
                sArr[i16] = (short) (((sArr2[i18] * (i10 - i19)) + (sArr3[i17] * i19)) / i10);
                i16 += i11;
                i18 += i11;
                i17 += i11;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m93255a(float f10, int i10) {
        int i11;
        int i12;
        if (this.f97532m == i10) {
            return;
        }
        int i13 = this.f97520a;
        int i14 = (int) (i13 / f10);
        while (true) {
            if (i14 <= 16384 && i13 <= 16384) {
                break;
            }
            i14 /= 2;
            i13 /= 2;
        }
        m93269o(i10);
        int i15 = 0;
        while (true) {
            int i16 = this.f97534o;
            if (i15 >= i16 - 1) {
                m93274u(i16 - 1);
                return;
            }
            while (true) {
                i11 = this.f97535p;
                int i17 = (i11 + 1) * i14;
                i12 = this.f97536q;
                if (i17 <= i12 * i13) {
                    break;
                }
                this.f97531l = m93260f(this.f97531l, this.f97532m, 1);
                int i18 = 0;
                while (true) {
                    int i19 = this.f97521b;
                    if (i18 < i19) {
                        this.f97531l[(this.f97532m * i19) + i18] = m93268n(this.f97533n, (i19 * i15) + i18, i13, i14);
                        i18++;
                    }
                }
                this.f97536q++;
                this.f97532m++;
            }
            int i20 = i11 + 1;
            this.f97535p = i20;
            if (i20 == i13) {
                this.f97535p = 0;
                C15678a.m80394f(i12 == i14);
                this.f97536q = 0;
            }
            i15++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m93256b(float f10) {
        int iM93276w;
        int i10 = this.f97530k;
        if (i10 < this.f97527h) {
            return;
        }
        int i11 = 0;
        do {
            if (this.f97537r > 0) {
                iM93276w = m93257c(i11);
            } else {
                int iM93261g = m93261g(this.f97529j, i11);
                double d10 = f10;
                short[] sArr = this.f97529j;
                iM93276w = d10 > 1.0d ? iM93261g + m93276w(sArr, i11, f10, iM93261g) : m93267m(sArr, i11, f10, iM93261g);
            }
            i11 += iM93276w;
        } while (this.f97527h + i11 <= i10);
        m93275v(i11);
    }

    /* JADX INFO: renamed from: c */
    public final int m93257c(int i10) {
        int iMin = Math.min(this.f97527h, this.f97537r);
        m93258d(this.f97529j, i10, iMin);
        this.f97537r -= iMin;
        return iMin;
    }

    /* JADX INFO: renamed from: d */
    public final void m93258d(short[] sArr, int i10, int i11) {
        short[] sArrM93260f = m93260f(this.f97531l, this.f97532m, i11);
        this.f97531l = sArrM93260f;
        int i12 = this.f97521b;
        System.arraycopy(sArr, i10 * i12, sArrM93260f, this.f97532m * i12, i12 * i11);
        this.f97532m += i11;
    }

    /* JADX INFO: renamed from: e */
    public final void m93259e(short[] sArr, int i10, int i11) {
        int i12 = this.f97527h / i11;
        int i13 = this.f97521b;
        int i14 = i11 * i13;
        int i15 = i10 * i13;
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                i17 += sArr[(i16 * i14) + i15 + i18];
            }
            this.f97528i[i16] = (short) (i17 / i14);
        }
    }

    /* JADX INFO: renamed from: f */
    public final short[] m93260f(short[] sArr, int i10, int i11) {
        int length = sArr.length;
        int i12 = this.f97521b;
        int i13 = length / i12;
        return i10 + i11 <= i13 ? sArr : Arrays.copyOf(sArr, (((i13 * 3) / 2) + i11) * i12);
    }

    /* JADX INFO: renamed from: g */
    public final int m93261g(short[] sArr, int i10) {
        int iM93262h;
        int i11 = this.f97520a;
        int i12 = i11 > 4000 ? i11 / 4000 : 1;
        if (this.f97521b == 1 && i12 == 1) {
            iM93262h = m93262h(sArr, i10, this.f97525f, this.f97526g);
        } else {
            m93259e(sArr, i10, i12);
            int iM93262h2 = m93262h(this.f97528i, 0, this.f97525f / i12, this.f97526g / i12);
            if (i12 != 1) {
                int i13 = iM93262h2 * i12;
                int i14 = i12 * 4;
                int i15 = i13 - i14;
                int i16 = i13 + i14;
                int i17 = this.f97525f;
                if (i15 < i17) {
                    i15 = i17;
                }
                int i18 = this.f97526g;
                if (i16 > i18) {
                    i16 = i18;
                }
                if (this.f97521b == 1) {
                    iM93262h = m93262h(sArr, i10, i15, i16);
                } else {
                    m93259e(sArr, i10, 1);
                    iM93262h = m93262h(this.f97528i, 0, i15, i16);
                }
            } else {
                iM93262h = iM93262h2;
            }
        }
        int i19 = m93270q(this.f97540u, this.f97541v) ? this.f97538s : iM93262h;
        this.f97539t = this.f97540u;
        this.f97538s = iM93262h;
        return i19;
    }

    /* JADX INFO: renamed from: h */
    public final int m93262h(short[] sArr, int i10, int i11, int i12) {
        int i13 = i10 * this.f97521b;
        int i14 = 255;
        int i15 = 1;
        int i16 = 0;
        int i17 = 0;
        while (i11 <= i12) {
            int iAbs = 0;
            for (int i18 = 0; i18 < i11; i18++) {
                iAbs += Math.abs(sArr[i13 + i18] - sArr[(i13 + i11) + i18]);
            }
            if (iAbs * i16 < i15 * i11) {
                i16 = i11;
                i15 = iAbs;
            }
            if (iAbs * i14 > i17 * i11) {
                i14 = i11;
                i17 = iAbs;
            }
            i11++;
        }
        this.f97540u = i15 / i16;
        this.f97541v = i17 / i14;
        return i16;
    }

    /* JADX INFO: renamed from: i */
    public void m93263i() {
        this.f97530k = 0;
        this.f97532m = 0;
        this.f97534o = 0;
        this.f97535p = 0;
        this.f97536q = 0;
        this.f97537r = 0;
        this.f97538s = 0;
        this.f97539t = 0;
        this.f97540u = 0;
        this.f97541v = 0;
    }

    /* JADX INFO: renamed from: j */
    public void m93264j(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.f97521b, this.f97532m);
        shortBuffer.put(this.f97531l, 0, this.f97521b * iMin);
        int i10 = this.f97532m - iMin;
        this.f97532m = i10;
        short[] sArr = this.f97531l;
        int i11 = this.f97521b;
        System.arraycopy(sArr, iMin * i11, sArr, 0, i10 * i11);
    }

    /* JADX INFO: renamed from: k */
    public int m93265k() {
        return this.f97532m * this.f97521b * 2;
    }

    /* JADX INFO: renamed from: l */
    public int m93266l() {
        return this.f97530k * this.f97521b * 2;
    }

    /* JADX INFO: renamed from: m */
    public final int m93267m(short[] sArr, int i10, float f10, int i11) {
        int i12;
        if (f10 < 0.5f) {
            i12 = (int) ((i11 * f10) / (1.0f - f10));
        } else {
            this.f97537r = (int) ((i11 * ((2.0f * f10) - 1.0f)) / (1.0f - f10));
            i12 = i11;
        }
        int i13 = i11 + i12;
        short[] sArrM93260f = m93260f(this.f97531l, this.f97532m, i13);
        this.f97531l = sArrM93260f;
        int i14 = this.f97521b;
        System.arraycopy(sArr, i10 * i14, sArrM93260f, this.f97532m * i14, i14 * i11);
        m93254p(i12, this.f97521b, this.f97531l, this.f97532m + i11, sArr, i10 + i11, sArr, i10);
        this.f97532m += i13;
        return i12;
    }

    /* JADX INFO: renamed from: n */
    public final short m93268n(short[] sArr, int i10, int i11, int i12) {
        short s10 = sArr[i10];
        short s11 = sArr[i10 + this.f97521b];
        int i13 = this.f97536q * i11;
        int i14 = this.f97535p;
        int i15 = i14 * i12;
        int i16 = (i14 + 1) * i12;
        int i17 = i16 - i13;
        int i18 = i16 - i15;
        return (short) (((s10 * i17) + ((i18 - i17) * s11)) / i18);
    }

    /* JADX INFO: renamed from: o */
    public final void m93269o(int i10) {
        int i11 = this.f97532m - i10;
        short[] sArrM93260f = m93260f(this.f97533n, this.f97534o, i11);
        this.f97533n = sArrM93260f;
        short[] sArr = this.f97531l;
        int i12 = this.f97521b;
        System.arraycopy(sArr, i10 * i12, sArrM93260f, this.f97534o * i12, i12 * i11);
        this.f97532m = i10;
        this.f97534o += i11;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m93270q(int i10, int i11) {
        return i10 != 0 && this.f97538s != 0 && i11 <= i10 * 3 && i10 * 2 > this.f97539t * 3;
    }

    /* JADX INFO: renamed from: r */
    public final void m93271r() {
        int i10 = this.f97532m;
        float f10 = this.f97522c;
        float f11 = this.f97523d;
        float f12 = f10 / f11;
        float f13 = this.f97524e * f11;
        double d10 = f12;
        if (d10 > 1.00001d || d10 < 0.99999d) {
            m93256b(f12);
        } else {
            m93258d(this.f97529j, 0, this.f97530k);
            this.f97530k = 0;
        }
        if (f13 != 1.0f) {
            m93255a(f13, i10);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m93272s() {
        int i10;
        int i11 = this.f97530k;
        float f10 = this.f97522c;
        float f11 = this.f97523d;
        int i12 = this.f97532m + ((int) ((((i11 / (f10 / f11)) + this.f97534o) / (this.f97524e * f11)) + 0.5f));
        this.f97529j = m93260f(this.f97529j, i11, (this.f97527h * 2) + i11);
        int i13 = 0;
        while (true) {
            i10 = this.f97527h;
            int i14 = this.f97521b;
            if (i13 >= i10 * 2 * i14) {
                break;
            }
            this.f97529j[(i14 * i11) + i13] = 0;
            i13++;
        }
        this.f97530k += i10 * 2;
        m93271r();
        if (this.f97532m > i12) {
            this.f97532m = i12;
        }
        this.f97530k = 0;
        this.f97537r = 0;
        this.f97534o = 0;
    }

    /* JADX INFO: renamed from: t */
    public void m93273t(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i10 = this.f97521b;
        int i11 = iRemaining / i10;
        short[] sArrM93260f = m93260f(this.f97529j, this.f97530k, i11);
        this.f97529j = sArrM93260f;
        shortBuffer.get(sArrM93260f, this.f97530k * this.f97521b, ((i10 * i11) * 2) / 2);
        this.f97530k += i11;
        m93271r();
    }

    /* JADX INFO: renamed from: u */
    public final void m93274u(int i10) {
        if (i10 == 0) {
            return;
        }
        short[] sArr = this.f97533n;
        int i11 = this.f97521b;
        System.arraycopy(sArr, i10 * i11, sArr, 0, (this.f97534o - i10) * i11);
        this.f97534o -= i10;
    }

    /* JADX INFO: renamed from: v */
    public final void m93275v(int i10) {
        int i11 = this.f97530k - i10;
        short[] sArr = this.f97529j;
        int i12 = this.f97521b;
        System.arraycopy(sArr, i10 * i12, sArr, 0, i12 * i11);
        this.f97530k = i11;
    }

    /* JADX INFO: renamed from: w */
    public final int m93276w(short[] sArr, int i10, float f10, int i11) {
        int i12;
        if (f10 >= 2.0f) {
            i12 = (int) (i11 / (f10 - 1.0f));
        } else {
            this.f97537r = (int) ((i11 * (2.0f - f10)) / (f10 - 1.0f));
            i12 = i11;
        }
        short[] sArrM93260f = m93260f(this.f97531l, this.f97532m, i12);
        this.f97531l = sArrM93260f;
        m93254p(i12, this.f97521b, sArrM93260f, this.f97532m, sArr, i10, sArr, i10 + i11);
        this.f97532m += i12;
        return i12;
    }
}
