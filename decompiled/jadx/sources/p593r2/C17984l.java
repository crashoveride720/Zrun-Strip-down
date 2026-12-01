package p593r2;

import com.baidu.platform.comapi.UIMsg;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ShortBuffer;
import java.util.Arrays;
import p631t2.C18598a;

/* JADX INFO: renamed from: r2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C17984l {

    /* JADX INFO: renamed from: a */
    public final int f92286a;

    /* JADX INFO: renamed from: b */
    public final int f92287b;

    /* JADX INFO: renamed from: c */
    public final float f92288c;

    /* JADX INFO: renamed from: d */
    public final float f92289d;

    /* JADX INFO: renamed from: e */
    public final float f92290e;

    /* JADX INFO: renamed from: f */
    public final int f92291f;

    /* JADX INFO: renamed from: g */
    public final int f92292g;

    /* JADX INFO: renamed from: h */
    public final int f92293h;

    /* JADX INFO: renamed from: i */
    public final short[] f92294i;

    /* JADX INFO: renamed from: j */
    public short[] f92295j;

    /* JADX INFO: renamed from: k */
    public int f92296k;

    /* JADX INFO: renamed from: l */
    public short[] f92297l;

    /* JADX INFO: renamed from: m */
    public int f92298m;

    /* JADX INFO: renamed from: n */
    public short[] f92299n;

    /* JADX INFO: renamed from: o */
    public int f92300o;

    /* JADX INFO: renamed from: p */
    public int f92301p;

    /* JADX INFO: renamed from: q */
    public int f92302q;

    /* JADX INFO: renamed from: r */
    public int f92303r;

    /* JADX INFO: renamed from: s */
    public int f92304s;

    /* JADX INFO: renamed from: t */
    public int f92305t;

    /* JADX INFO: renamed from: u */
    public int f92306u;

    /* JADX INFO: renamed from: v */
    public int f92307v;

    /* JADX INFO: renamed from: w */
    public double f92308w;

    public C17984l(int i10, int i11, float f10, float f11, int i12) {
        this.f92286a = i10;
        this.f92287b = i11;
        this.f92288c = f10;
        this.f92289d = f11;
        this.f92290e = i10 / i12;
        this.f92291f = i10 / UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE;
        int i13 = i10 / 65;
        this.f92292g = i13;
        int i14 = i13 * 2;
        this.f92293h = i14;
        this.f92294i = new short[i14];
        this.f92295j = new short[i14 * i11];
        this.f92297l = new short[i14 * i11];
        this.f92299n = new short[i14 * i11];
    }

    /* JADX INFO: renamed from: b */
    public static long m87684b(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3) {
        RoundingMode roundingMode = RoundingMode.HALF_EVEN;
        BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimal2, 20, roundingMode);
        BigDecimal bigDecimalDivide2 = bigDecimal2.divide(bigDecimal3, 20, roundingMode);
        RoundingMode roundingMode2 = RoundingMode.FLOOR;
        return bigDecimalDivide.multiply(bigDecimalDivide2.subtract(bigDecimalDivide2.setScale(0, roundingMode2))).setScale(0, roundingMode2).longValueExact();
    }

    /* JADX INFO: renamed from: k */
    public static long m87685k(int i10, int i11, float f10, float f11, long j10) {
        float f12 = (i10 / i11) * f11;
        double d10 = f10 / f11;
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(f12));
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(j10);
        if (d10 > 1.0000100135803223d || d10 < 0.9999899864196777d) {
            bigDecimalValueOf = bigDecimalValueOf.divide(BigDecimal.valueOf(d10), RoundingMode.HALF_EVEN);
        }
        return f12 == 1.0f ? bigDecimalValueOf.longValueExact() : bigDecimalValueOf.divide(bigDecimal, RoundingMode.HALF_EVEN).longValueExact() - m87684b(bigDecimalValueOf, BigDecimal.valueOf(i10), bigDecimal);
    }

    /* JADX INFO: renamed from: r */
    public static void m87686r(int i10, int i11, short[] sArr, int i12, short[] sArr2, int i13, short[] sArr3, int i14) {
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
    public final void m87687a(float f10, int i10) {
        int i11;
        int i12;
        if (this.f92298m == i10) {
            return;
        }
        int i13 = this.f92286a;
        long j10 = (long) (i13 / f10);
        long j11 = i13;
        while (j10 != 0 && j11 != 0 && j10 % 2 == 0 && j11 % 2 == 0) {
            j10 /= 2;
            j11 /= 2;
        }
        m87701q(i10);
        int i14 = 0;
        while (true) {
            int i15 = this.f92300o;
            if (i14 >= i15 - 1) {
                m87706w(i15 - 1);
                return;
            }
            while (true) {
                i11 = this.f92301p;
                long j12 = ((long) (i11 + 1)) * j10;
                i12 = this.f92302q;
                if (j12 <= ((long) i12) * j11) {
                    break;
                }
                this.f92297l = m87692g(this.f92297l, this.f92298m, 1);
                int i16 = 0;
                while (true) {
                    int i17 = this.f92287b;
                    if (i16 < i17) {
                        this.f92297l[(this.f92298m * i17) + i16] = m87700p(this.f92299n, (i17 * i14) + i16, j11, j10);
                        i16++;
                    }
                }
                this.f92302q++;
                this.f92298m++;
            }
            int i18 = i11 + 1;
            this.f92301p = i18;
            if (i18 == j11) {
                this.f92301p = 0;
                C18598a.m90018g(((long) i12) == j10);
                this.f92302q = 0;
            }
            i14++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m87688c(double d10) {
        C17984l c17984l;
        double d11;
        int i10 = this.f92296k;
        if (i10 < this.f92293h) {
            return;
        }
        int iM87699o = 0;
        while (true) {
            if (this.f92303r > 0) {
                iM87699o += m87689d(iM87699o);
                c17984l = this;
                d11 = d10;
            } else {
                int iM87693h = m87693h(this.f92295j, iM87699o);
                short[] sArr = this.f92295j;
                if (d10 > 1.0d) {
                    c17984l = this;
                    d11 = d10;
                    iM87699o += iM87693h + c17984l.m87708y(sArr, iM87699o, d11, iM87693h);
                } else {
                    c17984l = this;
                    d11 = d10;
                    iM87699o += c17984l.m87699o(sArr, iM87699o, d11, iM87693h);
                }
            }
            if (c17984l.f92293h + iM87699o > i10) {
                m87707x(iM87699o);
                return;
            }
            d10 = d11;
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m87689d(int i10) {
        int iMin = Math.min(this.f92293h, this.f92303r);
        m87690e(this.f92295j, i10, iMin);
        this.f92303r -= iMin;
        return iMin;
    }

    /* JADX INFO: renamed from: e */
    public final void m87690e(short[] sArr, int i10, int i11) {
        short[] sArrM87692g = m87692g(this.f92297l, this.f92298m, i11);
        this.f92297l = sArrM87692g;
        int i12 = this.f92287b;
        System.arraycopy(sArr, i10 * i12, sArrM87692g, this.f92298m * i12, i12 * i11);
        this.f92298m += i11;
    }

    /* JADX INFO: renamed from: f */
    public final void m87691f(short[] sArr, int i10, int i11) {
        int i12 = this.f92293h / i11;
        int i13 = this.f92287b;
        int i14 = i11 * i13;
        int i15 = i10 * i13;
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                i17 += sArr[(i16 * i14) + i15 + i18];
            }
            this.f92294i[i16] = (short) (i17 / i14);
        }
    }

    /* JADX INFO: renamed from: g */
    public final short[] m87692g(short[] sArr, int i10, int i11) {
        int length = sArr.length;
        int i12 = this.f92287b;
        int i13 = length / i12;
        return i10 + i11 <= i13 ? sArr : Arrays.copyOf(sArr, (((i13 * 3) / 2) + i11) * i12);
    }

    /* JADX INFO: renamed from: h */
    public final int m87693h(short[] sArr, int i10) {
        int iM87694i;
        int i11 = this.f92286a;
        int i12 = i11 > 4000 ? i11 / 4000 : 1;
        if (this.f92287b == 1 && i12 == 1) {
            iM87694i = m87694i(sArr, i10, this.f92291f, this.f92292g);
        } else {
            m87691f(sArr, i10, i12);
            int iM87694i2 = m87694i(this.f92294i, 0, this.f92291f / i12, this.f92292g / i12);
            if (i12 != 1) {
                int i13 = iM87694i2 * i12;
                int i14 = i12 * 4;
                int i15 = i13 - i14;
                int i16 = i13 + i14;
                int i17 = this.f92291f;
                if (i15 < i17) {
                    i15 = i17;
                }
                int i18 = this.f92292g;
                if (i16 > i18) {
                    i16 = i18;
                }
                if (this.f92287b == 1) {
                    iM87694i = m87694i(sArr, i10, i15, i16);
                } else {
                    m87691f(sArr, i10, 1);
                    iM87694i = m87694i(this.f92294i, 0, i15, i16);
                }
            } else {
                iM87694i = iM87694i2;
            }
        }
        int i19 = m87702s(this.f92306u, this.f92307v) ? this.f92304s : iM87694i;
        this.f92305t = this.f92306u;
        this.f92304s = iM87694i;
        return i19;
    }

    /* JADX INFO: renamed from: i */
    public final int m87694i(short[] sArr, int i10, int i11, int i12) {
        int i13 = i10 * this.f92287b;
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
        this.f92306u = i15 / i16;
        this.f92307v = i17 / i14;
        return i16;
    }

    /* JADX INFO: renamed from: j */
    public void m87695j() {
        this.f92296k = 0;
        this.f92298m = 0;
        this.f92300o = 0;
        this.f92301p = 0;
        this.f92302q = 0;
        this.f92303r = 0;
        this.f92304s = 0;
        this.f92305t = 0;
        this.f92306u = 0;
        this.f92307v = 0;
        this.f92308w = 0.0d;
    }

    /* JADX INFO: renamed from: l */
    public void m87696l(ShortBuffer shortBuffer) {
        C18598a.m90018g(this.f92298m >= 0);
        int iMin = Math.min(shortBuffer.remaining() / this.f92287b, this.f92298m);
        shortBuffer.put(this.f92297l, 0, this.f92287b * iMin);
        int i10 = this.f92298m - iMin;
        this.f92298m = i10;
        short[] sArr = this.f92297l;
        int i11 = this.f92287b;
        System.arraycopy(sArr, iMin * i11, sArr, 0, i10 * i11);
    }

    /* JADX INFO: renamed from: m */
    public int m87697m() {
        C18598a.m90018g(this.f92298m >= 0);
        return this.f92298m * this.f92287b * 2;
    }

    /* JADX INFO: renamed from: n */
    public int m87698n() {
        return this.f92296k * this.f92287b * 2;
    }

    /* JADX INFO: renamed from: o */
    public final int m87699o(short[] sArr, int i10, double d10, int i11) {
        int i12;
        double d11 = this.f92308w;
        if (d10 < 0.5d) {
            double d12 = ((((double) i11) * d10) / (1.0d - d10)) + d11;
            int iRound = (int) Math.round(d12);
            this.f92308w = d12 - ((double) iRound);
            i12 = iRound;
        } else {
            double d13 = ((((double) i11) * ((2.0d * d10) - 1.0d)) / (1.0d - d10)) + d11;
            int iRound2 = (int) Math.round(d13);
            this.f92303r = iRound2;
            this.f92308w = d13 - ((double) iRound2);
            i12 = i11;
        }
        int i13 = i11 + i12;
        short[] sArrM87692g = m87692g(this.f92297l, this.f92298m, i13);
        this.f92297l = sArrM87692g;
        int i14 = this.f92287b;
        System.arraycopy(sArr, i10 * i14, sArrM87692g, this.f92298m * i14, i14 * i11);
        m87686r(i12, this.f92287b, this.f92297l, this.f92298m + i11, sArr, i10 + i11, sArr, i10);
        this.f92298m += i13;
        return i12;
    }

    /* JADX INFO: renamed from: p */
    public final short m87700p(short[] sArr, int i10, long j10, long j11) {
        short s10 = sArr[i10];
        short s11 = sArr[i10 + this.f92287b];
        long j12 = ((long) this.f92302q) * j10;
        int i11 = this.f92301p;
        long j13 = ((long) i11) * j11;
        long j14 = ((long) (i11 + 1)) * j11;
        long j15 = j14 - j12;
        long j16 = j14 - j13;
        return (short) (((((long) s10) * j15) + ((j16 - j15) * ((long) s11))) / j16);
    }

    /* JADX INFO: renamed from: q */
    public final void m87701q(int i10) {
        int i11 = this.f92298m - i10;
        short[] sArrM87692g = m87692g(this.f92299n, this.f92300o, i11);
        this.f92299n = sArrM87692g;
        short[] sArr = this.f92297l;
        int i12 = this.f92287b;
        System.arraycopy(sArr, i10 * i12, sArrM87692g, this.f92300o * i12, i12 * i11);
        this.f92298m = i10;
        this.f92300o += i11;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m87702s(int i10, int i11) {
        return i10 != 0 && this.f92304s != 0 && i11 <= i10 * 3 && i10 * 2 > this.f92305t * 3;
    }

    /* JADX INFO: renamed from: t */
    public final void m87703t() {
        int i10 = this.f92298m;
        float f10 = this.f92288c;
        float f11 = this.f92289d;
        double d10 = f10 / f11;
        float f12 = this.f92290e * f11;
        if (d10 > 1.0000100135803223d || d10 < 0.9999899864196777d) {
            m87688c(d10);
        } else {
            m87690e(this.f92295j, 0, this.f92296k);
            this.f92296k = 0;
        }
        if (f12 != 1.0f) {
            m87687a(f12, i10);
        }
    }

    /* JADX INFO: renamed from: u */
    public void m87704u() {
        int i10;
        int i11 = this.f92296k;
        float f10 = this.f92288c;
        float f11 = this.f92289d;
        double d10 = f10 / f11;
        double d11 = this.f92290e * f11;
        int i12 = this.f92303r;
        int i13 = this.f92298m + ((int) ((((((((double) (i11 - i12)) / d10) + ((double) i12)) + this.f92308w) + ((double) this.f92300o)) / d11) + 0.5d));
        this.f92308w = 0.0d;
        this.f92295j = m87692g(this.f92295j, i11, (this.f92293h * 2) + i11);
        int i14 = 0;
        while (true) {
            i10 = this.f92293h;
            int i15 = this.f92287b;
            if (i14 >= i10 * 2 * i15) {
                break;
            }
            this.f92295j[(i15 * i11) + i14] = 0;
            i14++;
        }
        this.f92296k += i10 * 2;
        m87703t();
        if (this.f92298m > i13) {
            this.f92298m = Math.max(i13, 0);
        }
        this.f92296k = 0;
        this.f92303r = 0;
        this.f92300o = 0;
    }

    /* JADX INFO: renamed from: v */
    public void m87705v(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i10 = this.f92287b;
        int i11 = iRemaining / i10;
        short[] sArrM87692g = m87692g(this.f92295j, this.f92296k, i11);
        this.f92295j = sArrM87692g;
        shortBuffer.get(sArrM87692g, this.f92296k * this.f92287b, ((i10 * i11) * 2) / 2);
        this.f92296k += i11;
        m87703t();
    }

    /* JADX INFO: renamed from: w */
    public final void m87706w(int i10) {
        if (i10 == 0) {
            return;
        }
        short[] sArr = this.f92299n;
        int i11 = this.f92287b;
        System.arraycopy(sArr, i10 * i11, sArr, 0, (this.f92300o - i10) * i11);
        this.f92300o -= i10;
    }

    /* JADX INFO: renamed from: x */
    public final void m87707x(int i10) {
        int i11 = this.f92296k - i10;
        short[] sArr = this.f92295j;
        int i12 = this.f92287b;
        System.arraycopy(sArr, i10 * i12, sArr, 0, i12 * i11);
        this.f92296k = i11;
    }

    /* JADX INFO: renamed from: y */
    public final int m87708y(short[] sArr, int i10, double d10, int i11) {
        int iRound;
        double d11 = this.f92308w;
        if (d10 >= 2.0d) {
            double d12 = (((double) i11) / (d10 - 1.0d)) + d11;
            iRound = (int) Math.round(d12);
            this.f92308w = d12 - ((double) iRound);
        } else {
            double d13 = ((((double) i11) * (2.0d - d10)) / (d10 - 1.0d)) + d11;
            int iRound2 = (int) Math.round(d13);
            this.f92303r = iRound2;
            this.f92308w = d13 - ((double) iRound2);
            iRound = i11;
        }
        short[] sArrM87692g = m87692g(this.f92297l, this.f92298m, iRound);
        this.f92297l = sArrM87692g;
        int i12 = iRound;
        m87686r(i12, this.f92287b, sArrM87692g, this.f92298m, sArr, i10, sArr, i10 + i11);
        this.f92298m += i12;
        return i12;
    }
}
