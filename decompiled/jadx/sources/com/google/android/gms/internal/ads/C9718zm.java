package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.zm */
/* JADX INFO: loaded from: classes4.dex */
public final class C9718zm {

    /* JADX INFO: renamed from: a */
    public int f61173a;

    /* JADX INFO: renamed from: b */
    public C9532um f61174b;

    /* JADX INFO: renamed from: c */
    public InterfaceC9085im f61175c;

    /* JADX INFO: renamed from: d */
    public C9196lm f61176d;

    public C9718zm(C9196lm c9196lm) {
        this(C9532um.f58010b, 0, new C9121jm());
        this.f61176d = c9196lm;
    }

    /* JADX INFO: renamed from: h */
    public static final void m58724h(long j10) throws C9644xm {
        long[] jArr = {141540322, 456640674, 1141397064, 993500330, 1614820873, 3337980909L, 410218731, 1716462158, 477127367};
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = jArr[2];
        long j14 = jArr[3];
        long j15 = jArr[4];
        long j16 = jArr[5];
        if (j10 % ((jArr[6] + (((((~j11) & j12) | j13) + ((j11 & j14) | j15)) - j16)) ^ (jArr[7] % 477127367)) != 0) {
            throw new C9644xm();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m58725a(long j10) throws C9644xm, C9681ym {
        long[] jArr = {2139842053, 728564241, 750932242, 1403848321, 1892818418, 4558981222L, 1919655804, 1856374729, 899334107};
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = jArr[2];
        long j14 = jArr[3];
        long j15 = jArr[4];
        long j16 = jArr[5];
        long j17 = jArr[6];
        long j18 = jArr[7];
        m58724h(j10);
        long j19 = j10 / ((j17 + (((((~j11) & j12) | j13) + ((j11 & j14) | j15)) - j16)) ^ (j18 % 899334107));
        if (j19 < 0 || j19 > this.f61174b.f58012a.length) {
            throw new C9681ym();
        }
        this.f61173a = (int) j19;
    }

    /* JADX INFO: renamed from: b */
    public final long m58726b() {
        long[] jArr = {491705403, 818579170, 1201981453, 810223590, 1243973916, 3701563257L, 554701476, 1889947178, 1780695788};
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr[2];
        long j13 = jArr[3];
        long j14 = jArr[4];
        long j15 = jArr[5];
        return ((long) this.f61173a) * ((jArr[6] + (((((~j10) & j11) | j12) + ((j10 & j13) | j14)) - j15)) ^ (jArr[7] % 1780695788));
    }

    /* JADX INFO: renamed from: c */
    public final long m58727c() throws C9681ym {
        try {
            InterfaceC9085im interfaceC9085im = this.f61175c;
            C9532um c9532um = this.f61174b;
            int i10 = this.f61173a;
            this.f61173a = i10 + 1;
            return interfaceC9085im.mo50760b(c9532um, i10);
        } catch (IndexOutOfBoundsException e10) {
            throw new C9681ym(e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m58728d() throws C9681ym {
        int i10 = ((((~413360099) & 1621678468) | 84323740) + ((413360099 & 1621644360) | 385888249)) - 1513564466;
        int i11 = 1609416931 % 1031126087;
        int i12 = ((((~978587665) & 1228171537) | 1025392332) + ((978587665 & 1075859857) | 983056096)) - (-1589113644);
        int i13 = 1723578341 % 672563970;
        int i14 = ((((~1163384280) & 546336857) | 505597090) + ((1163384280 & 546323033) | 358992768)) - 1346988633;
        int i15 = 1124734562 % 530406424;
        int i16 = ((((~217161528) & 116398273) | 202500381) + ((217161528 & 316821712) | 269928733)) - 410012058;
        int i17 = 529302443 % 418646579;
        try {
            InterfaceC9085im interfaceC9085im = this.f61175c;
            C9532um c9532um = this.f61174b;
            int i18 = this.f61173a;
            this.f61173a = i18 + 1;
            int i19 = i10 ^ i11;
            int iMo50760b = interfaceC9085im.mo50760b(c9532um, i18) & i19;
            InterfaceC9085im interfaceC9085im2 = this.f61175c;
            C9532um c9532um2 = this.f61174b;
            int i20 = this.f61173a;
            this.f61173a = i20 + 1;
            int iMo50760b2 = iMo50760b | ((interfaceC9085im2.mo50760b(c9532um2, i20) & i19) << (i12 ^ i13));
            InterfaceC9085im interfaceC9085im3 = this.f61175c;
            C9532um c9532um3 = this.f61174b;
            int i21 = this.f61173a;
            this.f61173a = i21 + 1;
            int iMo50760b3 = iMo50760b2 | ((i19 & interfaceC9085im3.mo50760b(c9532um3, i21)) << (i14 ^ i15));
            InterfaceC9085im interfaceC9085im4 = this.f61175c;
            C9532um c9532um4 = this.f61174b;
            int i22 = this.f61173a;
            this.f61173a = i22 + 1;
            return iMo50760b3 | (interfaceC9085im4.mo50760b(c9532um4, i22) << (i16 ^ i17));
        } catch (IndexOutOfBoundsException e10) {
            throw new C9681ym(e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public final long m58729e() throws C9607wm, C9681ym {
        return m58731g();
    }

    /* JADX INFO: renamed from: f */
    public final C9532um m58730f(long j10) throws C9644xm, C9681ym {
        int[] iArr = {1667674495, 1502201381, 1197125461, 478240810, 622476187, -1652496091, 840440151, 1203013321, 774318984};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15);
        m58724h(m58726b() + j10);
        int i19 = this.f61173a;
        long j11 = i19;
        C9532um c9532um = this.f61174b;
        long j12 = (j10 >> ((i17 % 774318984) ^ i18)) + j11;
        if (j12 > c9532um.f58012a.length || j12 < j11) {
            throw new C9681ym();
        }
        try {
            int i20 = (int) j12;
            C9532um c9532umMo50759a = this.f61175c.mo50759a(c9532um, i19, i20);
            this.f61173a = i20;
            return c9532umMo50759a;
        } catch (IndexOutOfBoundsException e10) {
            throw new AssertionError(C9457sm.m55742a("CEiv6BFfPnitUE+D"), e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public final long m58731g() throws C9607wm, C9681ym {
        int i10 = ((((~1246322141) & 272302173) | 1841378864) + ((1246322141 & 825937997) | 658822930)) - (-1823634633);
        int i11 = 1600766768 % 649830540;
        int i12 = ((((~680326130) & 1378702392) | 3315809) + ((680326130 & 1913472410) | 739293607)) - 2048099035;
        int i13 = 1743768897 % 152059765;
        int i14 = ((((~973294814) & 1252035530) | 51191353) + ((973294814 & 1755616710) | 889459732)) - 1494176168;
        int i15 = 1861701682 % 1196748250;
        int i16 = ((((~29116548) & 174422021) | 84710160) + ((29116548 & (-1973327347)) | (-1266641286))) - (-1891729929);
        int i17 = 2091729405 % 1207774949;
        int i18 = ((((~80201211) & 1629524354) | 38778411) + ((80201211 & 1977746312) | 382371455)) - 1921480783;
        int i19 = 1050760512 % 184320788;
        int i20 = 0;
        long j10 = 0;
        while (i20 < (i10 ^ i11)) {
            try {
                InterfaceC9085im interfaceC9085im = this.f61175c;
                C9532um c9532um = this.f61174b;
                int i21 = i10;
                int i22 = this.f61173a;
                int i23 = i11;
                this.f61173a = i22 + 1;
                byte bMo50760b = interfaceC9085im.mo50760b(c9532um, i22);
                int i24 = i14 ^ i15;
                j10 |= ((long) ((i12 ^ i13) & bMo50760b)) << i20;
                if (i20 == i24) {
                    if (bMo50760b > 1) {
                        throw new C9607wm();
                    }
                    i20 = i24;
                }
                if ((bMo50760b & (i16 ^ i17)) == 0) {
                    return (j10 >>> 1) ^ (-(1 & j10));
                }
                i20 += i18 ^ i19;
                i10 = i21;
                i11 = i23;
            } catch (IndexOutOfBoundsException e10) {
                throw new C9681ym(e10);
            }
        }
        throw new C9607wm();
    }

    public C9718zm(C9532um c9532um, int i10, InterfaceC9085im interfaceC9085im) {
        this.f61174b = c9532um;
        this.f61173a = i10;
        this.f61175c = interfaceC9085im;
    }

    public C9718zm(C9532um c9532um, int i10, InterfaceC9085im interfaceC9085im, C9196lm c9196lm) {
        this(c9532um, i10, interfaceC9085im);
        this.f61176d = c9196lm;
    }
}
