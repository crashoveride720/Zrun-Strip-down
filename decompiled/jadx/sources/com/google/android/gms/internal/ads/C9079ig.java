package com.google.android.gms.internal.ads;

import com.p259uc.crashsdk.export.LogType;
import com.qix.library.command.CommandCode;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ig */
/* JADX INFO: loaded from: classes4.dex */
public final class C9079ig implements InterfaceC9227mg {

    /* JADX INFO: renamed from: x */
    public static final byte[] f49882x = {CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, 68, CommandCode.COMMAND_REQ_TEMP_TEST};

    /* JADX INFO: renamed from: a */
    public final boolean f49883a;

    /* JADX INFO: renamed from: d */
    public final String f49886d;

    /* JADX INFO: renamed from: e */
    public final int f49887e;

    /* JADX INFO: renamed from: f */
    public final String f49888f;

    /* JADX INFO: renamed from: g */
    public String f49889g;

    /* JADX INFO: renamed from: h */
    public InterfaceC9293o7 f49890h;

    /* JADX INFO: renamed from: i */
    public InterfaceC9293o7 f49891i;

    /* JADX INFO: renamed from: j */
    public int f49892j;

    /* JADX INFO: renamed from: k */
    public int f49893k;

    /* JADX INFO: renamed from: l */
    public int f49894l;

    /* JADX INFO: renamed from: m */
    public boolean f49895m;

    /* JADX INFO: renamed from: n */
    public boolean f49896n;

    /* JADX INFO: renamed from: q */
    public int f49899q;

    /* JADX INFO: renamed from: r */
    public boolean f49900r;

    /* JADX INFO: renamed from: t */
    public int f49902t;

    /* JADX INFO: renamed from: v */
    public InterfaceC9293o7 f49904v;

    /* JADX INFO: renamed from: w */
    public long f49905w;

    /* JADX INFO: renamed from: b */
    public final gl2 f49884b = new gl2(new byte[7], 7);

    /* JADX INFO: renamed from: c */
    public final rq2 f49885c = new rq2(Arrays.copyOf(f49882x, 10));

    /* JADX INFO: renamed from: o */
    public int f49897o = -1;

    /* JADX INFO: renamed from: p */
    public int f49898p = -1;

    /* JADX INFO: renamed from: s */
    public long f49901s = -9223372036854775807L;

    /* JADX INFO: renamed from: u */
    public long f49903u = -9223372036854775807L;

    public C9079ig(boolean z10, String str, int i10, String str2) {
        this.f49883a = z10;
        this.f49886d = str;
        this.f49887e = i10;
        this.f49888f = str2;
        m50728g();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m50724d(int i10) {
        return (i10 & 65526) == 65520;
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m50725j(rq2 rq2Var, byte[] bArr, int i10) {
        if (rq2Var.m55234C() < i10) {
            return false;
        }
        rq2Var.m55243L(bArr, 0, i10);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:71:0x0206  */
    /* JADX WARN: Code duplicated, block: B:73:0x0214  */
    /* JADX WARN: Code duplicated, block: B:75:0x021f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0223  */
    /* JADX WARN: Code duplicated, block: B:79:0x0227  */
    /* JADX WARN: Code duplicated, block: B:84:0x023a  */
    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: a */
    public final void mo46235a(rq2 rq2Var) throws C8896dj {
        int i10;
        boolean z10;
        int i11;
        int iM49766j;
        byte[] bArrM55239H;
        int iM55235D;
        int i12;
        byte b10;
        int i13;
        int i14;
        int i15;
        byte b11;
        this.f49890h.getClass();
        String str = m93.f52494a;
        while (rq2Var.m55234C() > 0) {
            int i16 = this.f49892j;
            char c10 = 7;
            int i17 = 3;
            int i18 = 2;
            if (i16 == 0) {
                byte[] bArrM55239H2 = rq2Var.m55239H();
                int iM55237F = rq2Var.m55237F();
                int iM55235D2 = rq2Var.m55235D();
                while (true) {
                    if (iM55237F < iM55235D2) {
                        int i19 = iM55237F + 1;
                        byte b12 = bArrM55239H2[iM55237F];
                        int i20 = b12 & 255;
                        int i21 = i17;
                        if (this.f49894l == 512 && m50724d((((byte) i20) & 255) | 65280)) {
                            if (!this.f49896n) {
                                int i22 = iM55237F - 1;
                                rq2Var.m55238G(iM55237F);
                                gl2 gl2Var = this.f49884b;
                                if (m50725j(rq2Var, gl2Var.f48403a, 1)) {
                                    gl2Var.m49762f(4);
                                    int iM49766j2 = gl2Var.m49766j(1);
                                    int i23 = this.f49897o;
                                    if (i23 != -1 && iM49766j2 != i23) {
                                        c10 = 7;
                                    } else if (this.f49898p == -1) {
                                        if (m50725j(rq2Var, gl2Var.f48403a, 4)) {
                                            gl2Var.m49762f(14);
                                            iM49766j = gl2Var.m49766j(13);
                                            c10 = 7;
                                            if (iM49766j >= 7) {
                                                bArrM55239H = rq2Var.m55239H();
                                                iM55235D = rq2Var.m55235D();
                                                i12 = i22 + iM49766j;
                                                if (i12 >= iM55235D) {
                                                    b10 = bArrM55239H[i12];
                                                    if (b10 == -1) {
                                                        i15 = i12 + 1;
                                                        if (i15 != iM55235D) {
                                                            b11 = bArrM55239H[i15];
                                                            if (m50724d((b11 & 255) | 65280) || ((b11 & 8) >> 3) != iM49766j2) {
                                                            }
                                                        }
                                                    } else if (b10 == 73 || ((i13 = i12 + 1) != iM55235D && (bArrM55239H[i13] != 68 || ((i14 = i12 + 2) != iM55235D && bArrM55239H[i14] != 51)))) {
                                                    }
                                                }
                                            }
                                        }
                                    } else if (m50725j(rq2Var, gl2Var.f48403a, 1)) {
                                        gl2Var.m49762f(i18);
                                        if (gl2Var.m49766j(4) == this.f49898p) {
                                            rq2Var.m55238G(iM55237F + 1);
                                            if (m50725j(rq2Var, gl2Var.f48403a, 4)) {
                                                gl2Var.m49762f(14);
                                                iM49766j = gl2Var.m49766j(13);
                                                c10 = 7;
                                                if (iM49766j >= 7) {
                                                    bArrM55239H = rq2Var.m55239H();
                                                    iM55235D = rq2Var.m55235D();
                                                    i12 = i22 + iM49766j;
                                                    if (i12 >= iM55235D) {
                                                        b10 = bArrM55239H[i12];
                                                        if (b10 == -1) {
                                                            i15 = i12 + 1;
                                                            if (i15 != iM55235D) {
                                                                b11 = bArrM55239H[i15];
                                                                if (m50724d((b11 & 255) | 65280)) {
                                                                }
                                                            }
                                                        } else if (b10 == 73) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            c10 = 7;
                                        }
                                    }
                                } else {
                                    c10 = 7;
                                }
                            }
                            this.f49899q = (b12 & 8) >> 3;
                            this.f49895m = 1 == ((b12 & 1) ^ 1);
                            if (this.f49896n) {
                                m50730i();
                            } else {
                                this.f49892j = 1;
                                this.f49893k = 0;
                            }
                            rq2Var.m55238G(i19);
                        } else {
                            c10 = c10;
                        }
                        int i24 = this.f49894l;
                        int i25 = i24 | i20;
                        if (i25 == 329) {
                            i10 = 2;
                            z10 = false;
                            i11 = LogType.UNEXP_OTHER;
                        } else if (i25 == 511) {
                            i10 = 2;
                            z10 = false;
                            i11 = 512;
                        } else if (i25 == 836) {
                            i10 = 2;
                            z10 = false;
                            i11 = 1024;
                        } else if (i25 == 1075) {
                            this.f49892j = 2;
                            this.f49893k = i21;
                            this.f49902t = 0;
                            this.f49885c.m55238G(0);
                            rq2Var.m55238G(i19);
                        } else if (i24 != 256) {
                            this.f49894l = 256;
                            i17 = i21;
                            i18 = 2;
                        } else {
                            i21 = i21;
                            i10 = 2;
                            z10 = false;
                            iM55237F = i19;
                            i17 = i21;
                            i18 = i10;
                        }
                        this.f49894l = i11;
                        iM55237F = i19;
                        i17 = i21;
                        i18 = i10;
                    } else {
                        rq2Var.m55238G(iM55237F);
                    }
                }
            } else if (i16 != 1) {
                if (i16 == 2) {
                    rq2 rq2Var2 = this.f49885c;
                    if (m50727f(rq2Var, rq2Var2.m55239H(), 10)) {
                        this.f49891i.mo49521a(rq2Var2, 10);
                        rq2Var2.m55238G(6);
                        m50729h(this.f49891i, 0L, 10, rq2Var2.m55263g() + 10);
                    }
                } else if (i16 != 3) {
                    int iMin = Math.min(rq2Var.m55234C(), this.f49902t - this.f49893k);
                    this.f49904v.mo49521a(rq2Var, iMin);
                    int i26 = this.f49893k + iMin;
                    this.f49893k = i26;
                    if (i26 == this.f49902t) {
                        g64.m49637h(this.f49903u != -9223372036854775807L);
                        this.f49904v.mo47479e(this.f49903u, 1, this.f49902t, 0, null);
                        this.f49903u += this.f49905w;
                        m50728g();
                    }
                } else {
                    int i27 = true != this.f49895m ? 5 : 7;
                    gl2 gl2Var2 = this.f49884b;
                    if (m50727f(rq2Var, gl2Var2.f48403a, i27)) {
                        gl2Var2.m49762f(0);
                        if (this.f49900r) {
                            gl2Var2.m49764h(10);
                        } else {
                            int iM49766j3 = gl2Var2.m49766j(2) + 1;
                            if (iM49766j3 != 2) {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(iM49766j3).length() + 50);
                                sb2.append("Detected audio object type: ");
                                sb2.append(iM49766j3);
                                sb2.append(", but assuming AAC LC.");
                                t82.m56035c("AdtsReader", sb2.toString());
                            }
                            gl2Var2.m49764h(5);
                            int iM49766j4 = gl2Var2.m49766j(3);
                            int i28 = this.f49898p;
                            byte[] bArr = {(byte) (((i28 >> 1) & 7) | 16), (byte) (((iM49766j4 << 3) & UMErrorCode.E_UM_BE_NOT_MAINPROCESS) | ((i28 << 7) & 128))};
                            C9626x4 c9626x4M58121a = C9663y4.m58121a(bArr);
                            gt5 gt5Var = new gt5();
                            gt5Var.m49949A(this.f49889g);
                            gt5Var.m50020t0(this.f49888f);
                            gt5Var.m50022u0("audio/mp4a-latm");
                            gt5Var.m50014q0(c9626x4M58121a.f59520c);
                            gt5Var.m49995h(c9626x4M58121a.f59519b);
                            gt5Var.m49999j(c9626x4M58121a.f59518a);
                            gt5Var.m50028x0(Collections.singletonList(bArr));
                            gt5Var.m50002k0(this.f49886d);
                            gt5Var.m50006m0(this.f49887e);
                            lv5 lv5VarM50013q = gt5Var.m50013q();
                            this.f49901s = 1024000000 / ((long) lv5VarM50013q.f52258K);
                            this.f49890h.mo47478b(lv5VarM50013q);
                            this.f49900r = true;
                        }
                        gl2Var2.m49764h(4);
                        int iM49766j5 = gl2Var2.m49766j(13);
                        int i29 = iM49766j5 - 7;
                        if (this.f49895m) {
                            i29 = iM49766j5 - 9;
                        }
                        m50729h(this.f49890h, this.f49901s, 0, i29);
                    }
                }
            } else if (rq2Var.m55234C() != 0) {
                gl2 gl2Var3 = this.f49884b;
                gl2Var3.f48403a[0] = rq2Var.m55239H()[rq2Var.m55237F()];
                gl2Var3.m49762f(2);
                int iM49766j6 = gl2Var3.m49766j(4);
                int i30 = this.f49898p;
                if (i30 == -1 || iM49766j6 == i30) {
                    if (!this.f49896n) {
                        this.f49896n = true;
                        this.f49897o = this.f49899q;
                        this.f49898p = iM49766j6;
                    }
                    m50730i();
                } else {
                    m50726e();
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: b */
    public final void mo46236b(long j10, int i10) {
        this.f49903u = j10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: c */
    public final void mo46237c(InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
        c8857ci.m47787a();
        this.f49889g = c8857ci.m47789c();
        InterfaceC9293o7 interfaceC9293o7Mo46052y = interfaceC8919e6.mo46052y(c8857ci.m47788b(), 1);
        this.f49890h = interfaceC9293o7Mo46052y;
        this.f49904v = interfaceC9293o7Mo46052y;
        if (!this.f49883a) {
            this.f49891i = new C9664y5();
            return;
        }
        c8857ci.m47787a();
        InterfaceC9293o7 interfaceC9293o7Mo46052y2 = interfaceC8919e6.mo46052y(c8857ci.m47788b(), 5);
        this.f49891i = interfaceC9293o7Mo46052y2;
        gt5 gt5Var = new gt5();
        gt5Var.m49949A(c8857ci.m47789c());
        gt5Var.m50020t0(this.f49888f);
        gt5Var.m50022u0("application/id3");
        interfaceC9293o7Mo46052y2.mo47478b(gt5Var.m50013q());
    }

    /* JADX INFO: renamed from: e */
    public final void m50726e() {
        this.f49896n = false;
        m50728g();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m50727f(rq2 rq2Var, byte[] bArr, int i10) {
        int iMin = Math.min(rq2Var.m55234C(), i10 - this.f49893k);
        rq2Var.m55243L(bArr, this.f49893k, iMin);
        int i11 = this.f49893k + iMin;
        this.f49893k = i11;
        return i11 == i10;
    }

    /* JADX INFO: renamed from: g */
    public final void m50728g() {
        this.f49892j = 0;
        this.f49893k = 0;
        this.f49894l = 256;
    }

    /* JADX INFO: renamed from: h */
    public final void m50729h(InterfaceC9293o7 interfaceC9293o7, long j10, int i10, int i11) {
        this.f49892j = 4;
        this.f49893k = i10;
        this.f49904v = interfaceC9293o7;
        this.f49905w = j10;
        this.f49902t = i11;
    }

    /* JADX INFO: renamed from: i */
    public final void m50730i() {
        this.f49892j = 3;
        this.f49893k = 0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: k */
    public final void mo46238k() {
        this.f49903u = -9223372036854775807L;
        m50726e();
    }
}
