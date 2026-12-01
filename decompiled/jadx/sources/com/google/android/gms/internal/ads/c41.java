package com.google.android.gms.internal.ads;

import com.baidu.platform.comapi.UIMsg;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class c41 {

    /* JADX INFO: renamed from: a */
    public final int f45079a;

    /* JADX INFO: renamed from: b */
    public final int f45080b;

    /* JADX INFO: renamed from: c */
    public final float f45081c;

    /* JADX INFO: renamed from: d */
    public final float f45082d;

    /* JADX INFO: renamed from: e */
    public final float f45083e;

    /* JADX INFO: renamed from: f */
    public final int f45084f;

    /* JADX INFO: renamed from: g */
    public final int f45085g;

    /* JADX INFO: renamed from: h */
    public final int f45086h;

    /* JADX INFO: renamed from: i */
    public final a21 f45087i;

    /* JADX INFO: renamed from: j */
    public int f45088j;

    /* JADX INFO: renamed from: k */
    public int f45089k;

    /* JADX INFO: renamed from: l */
    public int f45090l;

    /* JADX INFO: renamed from: m */
    public int f45091m;

    /* JADX INFO: renamed from: n */
    public int f45092n;

    /* JADX INFO: renamed from: o */
    public int f45093o;

    /* JADX INFO: renamed from: p */
    public int f45094p;

    /* JADX INFO: renamed from: q */
    public double f45095q;

    public c41(int i10, int i11, float f10, float f11, int i12, boolean z10) {
        this.f45079a = i10;
        this.f45080b = i11;
        this.f45081c = f10;
        this.f45082d = f11;
        this.f45083e = i10 / i12;
        this.f45084f = i10 / UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE;
        int i13 = i10 / 65;
        this.f45085g = i13;
        this.f45086h = i13 + i13;
        this.f45087i = z10 ? new z01(this) : new b31(this);
    }

    /* JADX INFO: renamed from: a */
    public final int m47592a() {
        return this.f45088j * this.f45080b * this.f45087i.mo45920k();
    }

    /* JADX INFO: renamed from: b */
    public final void m47593b(ByteBuffer byteBuffer) {
        a21 a21Var = this.f45087i;
        int iRemaining = byteBuffer.remaining();
        int iMo45920k = iRemaining / (this.f45080b * a21Var.mo45920k());
        a21Var.mo45907N(iMo45920k);
        a21Var.mo45918i(byteBuffer, iRemaining);
        this.f45088j += iMo45920k;
        m47607p();
    }

    /* JADX INFO: renamed from: c */
    public final void m47594c(ByteBuffer byteBuffer) {
        g64.m49637h(this.f45089k >= 0);
        int i10 = this.f45080b;
        int iRemaining = byteBuffer.remaining();
        a21 a21Var = this.f45087i;
        int iMin = Math.min(iRemaining / (a21Var.mo45920k() * i10), this.f45089k);
        a21Var.mo45917h(byteBuffer, iMin);
        this.f45089k -= iMin;
        System.arraycopy(a21Var.mo45908N0(), iMin * i10, a21Var.mo45908N0(), 0, this.f45089k * i10);
    }

    /* JADX INFO: renamed from: d */
    public final void m47595d() {
        int i10 = this.f45088j;
        int i11 = this.f45093o;
        int i12 = this.f45089k;
        float f10 = this.f45081c;
        float f11 = this.f45082d;
        int i13 = i12 + ((int) ((((((((double) (i10 - i11)) / ((double) (f10 / f11))) + ((double) i11)) + this.f45095q) + ((double) this.f45090l)) / ((double) (this.f45083e * f11))) + 0.5d));
        this.f45095q = 0.0d;
        int i14 = this.f45086h;
        int i15 = i14 + i14;
        a21 a21Var = this.f45087i;
        a21Var.mo45907N(i10 + i15);
        a21Var.mo45922m(i10 * this.f45080b, i15);
        this.f45088j += i15;
        m47607p();
        if (this.f45089k > i13) {
            this.f45089k = Math.max(i13, 0);
        }
        this.f45088j = 0;
        this.f45093o = 0;
        this.f45090l = 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m47596e() {
        this.f45088j = 0;
        this.f45089k = 0;
        this.f45090l = 0;
        this.f45091m = 0;
        this.f45092n = 0;
        this.f45093o = 0;
        this.f45094p = 0;
        this.f45095q = 0.0d;
        this.f45087i.mo45914e();
    }

    /* JADX INFO: renamed from: f */
    public final int m47597f() {
        g64.m49637h(this.f45089k >= 0);
        return this.f45089k * this.f45080b * this.f45087i.mo45920k();
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int m47598g() {
        return this.f45080b;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int m47599h() {
        return this.f45086h;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int m47600i() {
        return this.f45088j;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int m47601j() {
        return this.f45089k;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int m47602k() {
        return this.f45090l;
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int m47603l() {
        return this.f45091m;
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int m47604m() {
        return this.f45092n;
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ int m47605n() {
        return this.f45094p;
    }

    /* JADX INFO: renamed from: o */
    public final void m47606o(int i10, int i11) {
        a21 a21Var = this.f45087i;
        a21Var.mo45909S0(i11);
        Object objMo45921l = a21Var.mo45921l();
        Object objMo45908N0 = a21Var.mo45908N0();
        int i12 = this.f45089k;
        int i13 = this.f45080b;
        System.arraycopy(objMo45921l, i10 * i13, objMo45908N0, i12 * i13, i11 * i13);
        this.f45089k += i11;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    /* JADX WARN: Code duplicated, block: B:30:0x008b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x0099  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public final void m47607p() {
        a21 a21Var;
        int i10;
        int i11;
        int iMo45910a;
        int iMo45910a2;
        int i12;
        int i13;
        int i14;
        double d10;
        int i15;
        int i16;
        float f10;
        int i17;
        int i18;
        long j10;
        long j11;
        float f11 = this.f45081c;
        float f12 = this.f45082d;
        double d11 = f11 / f12;
        int i19 = this.f45089k;
        int i20 = 0;
        int i21 = 1;
        if (d11 > 1.0000100135803223d || d11 < 0.9999899864196777d) {
            int i22 = this.f45088j;
            int i23 = this.f45086h;
            if (i22 >= i23) {
                int i24 = 0;
                while (true) {
                    int i25 = this.f45093o;
                    if (i25 > 0) {
                        int iMin = Math.min(i23, i25);
                        m47606o(i24, iMin);
                        this.f45093o -= iMin;
                        i24 += iMin;
                        f12 = f12;
                        d10 = d11;
                    } else {
                        int i26 = this.f45079a;
                        int i27 = i26 > 4000 ? i26 / 4000 : i21;
                        int i28 = this.f45080b;
                        if (i28 != i21) {
                            a21Var = this.f45087i;
                            a21Var.mo45911b(i24, i27);
                            i10 = this.f45084f;
                            i11 = this.f45085g;
                            iMo45910a = a21Var.mo45910a(i20, i10 / i27, i11 / i27);
                            if (i27 != i21) {
                                int i29 = iMo45910a * i27;
                                int i30 = i27 * 4;
                                i13 = i29 - i30;
                                if (i13 >= i10) {
                                    i10 = i13;
                                }
                                i14 = i29 + i30;
                                if (i14 <= i11) {
                                    i11 = i14;
                                }
                                if (i28 == i21) {
                                    iMo45910a2 = a21Var.mo45912c(i24, i10, i11);
                                } else {
                                    a21Var.mo45911b(i24, i21);
                                    iMo45910a2 = a21Var.mo45910a(i20, i10, i11);
                                }
                            } else {
                                iMo45910a2 = iMo45910a;
                            }
                            i12 = i28;
                        } else if (i27 == i21) {
                            iMo45910a2 = this.f45087i.mo45912c(i24, this.f45084f, this.f45085g);
                            i12 = i21;
                        } else {
                            i28 = i21;
                            a21Var = this.f45087i;
                            a21Var.mo45911b(i24, i27);
                            i10 = this.f45084f;
                            i11 = this.f45085g;
                            iMo45910a = a21Var.mo45910a(i20, i10 / i27, i11 / i27);
                            if (i27 != i21) {
                                int i210 = iMo45910a * i27;
                                int i31 = i27 * 4;
                                i13 = i210 - i31;
                                if (i13 >= i10) {
                                    i10 = i13;
                                }
                                i14 = i210 + i31;
                                if (i14 <= i11) {
                                    i11 = i14;
                                }
                                if (i28 == i21) {
                                    iMo45910a2 = a21Var.mo45912c(i24, i10, i11);
                                } else {
                                    a21Var.mo45911b(i24, i21);
                                    iMo45910a2 = a21Var.mo45910a(i20, i10, i11);
                                }
                            } else {
                                iMo45910a2 = iMo45910a;
                            }
                            i12 = i28;
                        }
                        a21 a21Var2 = this.f45087i;
                        int i32 = a21Var2.zzc() ? this.f45094p : iMo45910a2;
                        int i33 = i24 + i32;
                        a21Var2.mo45906L0();
                        this.f45094p = iMo45910a2;
                        double d12 = i32;
                        if (d11 > 1.0d) {
                            double d13 = d11 - 1.0d;
                            double d14 = this.f45095q;
                            if (d11 >= 2.0d) {
                                double d15 = (d12 / d13) + d14;
                                int iRound = (int) Math.round(d15);
                                d10 = d11;
                                this.f45095q = d15 - ((double) iRound);
                                i16 = iRound;
                            } else {
                                d10 = d11;
                                double d16 = ((d12 * (2.0d - d10)) / d13) + d14;
                                int iRound2 = (int) Math.round(d16);
                                this.f45093o = iRound2;
                                this.f45095q = d16 - ((double) iRound2);
                                i16 = i32;
                            }
                            a21Var2.mo45909S0(i16);
                            a21Var2.mo45919j(i16, i12, this.f45089k, i24, i33);
                            this.f45089k += i16;
                            i24 += i32 + i16;
                        } else {
                            d10 = d11;
                            double d17 = 1.0d - d10;
                            double d18 = this.f45095q;
                            if (d10 < 0.5d) {
                                double d19 = ((d12 * d10) / d17) + d18;
                                int iRound3 = (int) Math.round(d19);
                                this.f45095q = d19 - ((double) iRound3);
                                i15 = iRound3;
                            } else {
                                double d20 = ((d12 * ((d10 + d10) - 1.0d)) / d17) + d18;
                                int iRound4 = (int) Math.round(d20);
                                this.f45093o = iRound4;
                                this.f45095q = d20 - ((double) iRound4);
                                i15 = i32;
                            }
                            int i34 = i32 + i15;
                            a21Var2.mo45909S0(i34);
                            System.arraycopy(a21Var2.mo45921l(), i24 * i12, a21Var2.mo45908N0(), this.f45089k * i12, i32 * i12);
                            int i35 = i24;
                            a21Var2.mo45919j(i15, i12, this.f45089k + i32, i33, i35);
                            this.f45089k += i34;
                            i24 = i35 + i15;
                        }
                    }
                    if (i24 + i23 > i22) {
                        break;
                    }
                    f12 = f12;
                    i21 = i21;
                    i23 = i23;
                    d11 = d10;
                    i20 = 0;
                }
                int i36 = this.f45088j - i24;
                a21 a21Var3 = this.f45087i;
                int i37 = this.f45080b;
                System.arraycopy(a21Var3.mo45921l(), i24 * i37, a21Var3.mo45921l(), 0, i37 * i36);
                this.f45088j = i36;
            }
            f10 = this.f45083e * f12;
            if (f10 != 1.0f || this.f45089k == i19) {
            }
            int i38 = this.f45079a;
            long j12 = i38;
            long j13 = (long) (i38 / f10);
            while (j13 != 0 && j12 != 0 && j13 % 2 == 0 && j12 % 2 == 0) {
                j13 /= 2;
                j12 /= 2;
            }
            int i39 = this.f45089k - i19;
            a21 a21Var4 = this.f45087i;
            a21Var4.mo45915f(i39);
            int i40 = this.f45080b;
            System.arraycopy(a21Var4.mo45908N0(), i19 * i40, a21Var4.mo45916g(), this.f45090l * i40, i39 * i40);
            this.f45089k = i19;
            this.f45090l += i39;
            int i41 = 0;
            while (true) {
                i17 = this.f45090l - 1;
                if (i41 >= i17) {
                    break;
                }
                while (true) {
                    i18 = this.f45091m + 1;
                    j10 = i18;
                    long j14 = j10 * j13;
                    j11 = this.f45092n;
                    if (j14 <= j11 * j12) {
                        break;
                    }
                    int i42 = i21;
                    a21Var4.mo45909S0(i42);
                    a21Var4.mo45913d(i41, j12, j13);
                    this.f45092n += i42;
                    this.f45089k += i42;
                }
                int i43 = i21;
                this.f45091m = i18;
                if (j10 == j12) {
                    this.f45091m = 0;
                    g64.m49637h(j11 == j13 ? i43 : 0);
                    this.f45092n = 0;
                }
                i41++;
                i21 = i43;
            }
            if (i17 != 0) {
                System.arraycopy(a21Var4.mo45916g(), i17 * i40, a21Var4.mo45916g(), 0, (this.f45090l - i17) * i40);
                this.f45090l -= i17;
                return;
            }
            return;
        }
        m47606o(0, this.f45088j);
        this.f45088j = 0;
        f12 = f12;
        i21 = 1;
        f10 = this.f45083e * f12;
        if (f10 != 1.0f) {
        }
    }
}
