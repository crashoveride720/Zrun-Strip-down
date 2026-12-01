package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.jf */
/* JADX INFO: loaded from: classes4.dex */
public final class C9114jf {

    /* JADX INFO: renamed from: d */
    public boolean f50774d;

    /* JADX INFO: renamed from: e */
    public boolean f50775e;

    /* JADX INFO: renamed from: f */
    public int[] f50776f;

    /* JADX INFO: renamed from: g */
    public int f50777g;

    /* JADX INFO: renamed from: h */
    public int f50778h;

    /* JADX INFO: renamed from: i */
    public Rect f50779i;

    /* JADX INFO: renamed from: b */
    public long f50772b = -9223372036854775807L;

    /* JADX INFO: renamed from: c */
    public long f50773c = -9223372036854775807L;

    /* JADX INFO: renamed from: a */
    public final int[] f50771a = new int[4];

    /* JADX INFO: renamed from: j */
    public int f50780j = -1;

    /* JADX INFO: renamed from: k */
    public int f50781k = -1;

    /* JADX INFO: renamed from: g */
    public static int m51296g(int[] iArr, int i10) {
        if (i10 >= iArr.length) {
            i10 = 0;
        }
        return iArr[i10];
    }

    /* JADX INFO: renamed from: a */
    public final void m51297a(String str) {
        int i10;
        String strTrim = str.trim();
        String str2 = m93.f52494a;
        for (String str3 : strTrim.split("\\r?\\n", -1)) {
            if (str3.startsWith("palette: ")) {
                String[] strArrSplit = str3.substring(9).split(SystemInfoUtil.COMMA, -1);
                this.f50776f = new int[strArrSplit.length];
                for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                    int[] iArr = this.f50776f;
                    try {
                        i10 = Integer.parseInt(strArrSplit[i11].trim(), 16);
                    } catch (RuntimeException e10) {
                        t82.m56036d("VobsubParser", "Parsing color failed", e10);
                        i10 = 0;
                    }
                    iArr[i11] = i10;
                }
            } else if (str3.startsWith("size: ")) {
                String[] strArrSplit2 = str3.substring(6).trim().split("x", -1);
                if (strArrSplit2.length != 2) {
                    StringBuilder sb2 = new StringBuilder(str3.length() + 36);
                    sb2.append("Ignoring malformed IDX size line: '");
                    sb2.append(str3);
                    sb2.append("'");
                    t82.m56035c("VobsubParser", sb2.toString());
                } else {
                    try {
                        this.f50777g = Integer.parseInt(strArrSplit2[0]);
                        this.f50778h = Integer.parseInt(strArrSplit2[1]);
                        this.f50774d = true;
                    } catch (RuntimeException e11) {
                        t82.m56036d("VobsubParser", "Parsing IDX failed", e11);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final g81 m51298b(rq2 rq2Var) {
        Rect rect;
        if (this.f50776f == null || !this.f50774d || !this.f50775e || (rect = this.f50779i) == null || this.f50780j == -1 || this.f50781k == -1 || rect.width() < 2 || this.f50779i.height() < 2) {
            return null;
        }
        Rect rect2 = this.f50779i;
        int[] iArr = new int[rect2.width() * rect2.height()];
        gl2 gl2Var = new gl2();
        rq2Var.m55238G(this.f50780j);
        gl2Var.m49757a(rq2Var);
        m51303h(gl2Var, true, rect2, iArr);
        rq2Var.m55238G(this.f50781k);
        gl2Var.m49757a(rq2Var);
        m51303h(gl2Var, false, rect2, iArr);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888);
        f71 f71Var = new f71();
        f71Var.m49073c(bitmapCreateBitmap);
        f71Var.m49079i(rect2.left / this.f50777g);
        f71Var.m49080j(0);
        f71Var.m49076f(rect2.top / this.f50778h, 0);
        f71Var.m49077g(0);
        f71Var.m49083m(rect2.width() / this.f50777g);
        f71Var.m49084n(rect2.height() / this.f50778h);
        return f71Var.m49088r();
    }

    /* JADX INFO: renamed from: c */
    public final void m51299c() {
        this.f50772b = -9223372036854775807L;
        this.f50773c = -9223372036854775807L;
        this.f50775e = false;
        this.f50779i = null;
        this.f50780j = -1;
        this.f50781k = -1;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x0069. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:24:0x0056 for B:30:0x0069 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m51300d(rq2 rq2Var) {
        char c10;
        if (this.f50776f == null) {
            t82.m56035c("VobsubParser", "Skipping SPU (no palette)");
            return;
        }
        if (!this.f50774d) {
            t82.m56035c("VobsubParser", "Skipping SPU (no plane)");
            return;
        }
        int iM55237F = rq2Var.m55237F() - 2;
        rq2Var.m55238G(rq2Var.m55250S() + iM55237F);
        do {
            int i10 = 4;
            c10 = 0;
            if (rq2Var.m55234C() >= 4) {
                int iM55237F2 = rq2Var.m55237F();
                int iM55250S = rq2Var.m55250S() * 10000;
                int iM55250S2 = rq2Var.m55250S() + iM55237F;
                char c11 = (iM55250S2 == iM55237F2 || iM55250S2 >= rq2Var.m55235D()) ? (char) 0 : (char) 1;
                int iM55235D = c11 != 0 ? iM55250S2 : rq2Var.m55235D();
                while (true) {
                    char c12 = 1;
                    while (true) {
                        if (rq2Var.m55237F() >= iM55235D && c12 != 0) {
                            long j10 = iM55250S;
                            int iM55249R = rq2Var.m55249R();
                            if (iM55249R != 255) {
                                switch (iM55249R) {
                                    case 0:
                                        break;
                                    case 1:
                                        this.f50772b = j10;
                                        c12 = 1;
                                        i10 = 4;
                                        break;
                                    case 2:
                                        this.f50773c = j10;
                                        c12 = 1;
                                        i10 = 4;
                                        break;
                                    case 3:
                                        if (rq2Var.m55234C() < 2) {
                                            t82.m56035c("VobsubParser", "Incomplete color command");
                                            c12 = c10;
                                        } else {
                                            int iM55249R2 = rq2Var.m55249R();
                                            int iM55249R3 = rq2Var.m55249R();
                                            int[] iArr = this.f50771a;
                                            char c13 = c10;
                                            iArr[3] = m51296g(this.f50776f, iM55249R2 >> 4);
                                            iArr[2] = m51296g(this.f50776f, iM55249R2 & 15);
                                            iArr[1] = m51296g(this.f50776f, iM55249R3 >> 4);
                                            iArr[c13] = m51296g(this.f50776f, iM55249R3 & 15);
                                            this.f50775e = true;
                                            c12 = 1;
                                            c10 = c13;
                                        }
                                        i10 = 4;
                                        break;
                                    case 4:
                                        if (rq2Var.m55234C() < 2) {
                                            t82.m56035c("VobsubParser", "Incomplete alpha command");
                                        } else if (this.f50775e) {
                                            int iM55249R4 = rq2Var.m55249R();
                                            int iM55249R5 = rq2Var.m55249R();
                                            int[] iArr2 = this.f50771a;
                                            iArr2[3] = (iArr2[3] & 16777215) | (((iM55249R4 >> 4) * 17) << 24);
                                            iArr2[2] = (((iM55249R4 & 15) * 17) << 24) | (iArr2[2] & 16777215);
                                            iArr2[1] = (iArr2[1] & 16777215) | (((iM55249R5 >> 4) * 17) << 24);
                                            iArr2[c10] = (iArr2[c10] & 16777215) | (((iM55249R5 & 15) * 17) << 24);
                                            c12 = 1;
                                            i10 = 4;
                                        } else {
                                            t82.m56035c("VobsubParser", "Ignoring alpha command before color command");
                                        }
                                        c12 = c10;
                                        i10 = 4;
                                        break;
                                    case 5:
                                        if (rq2Var.m55234C() >= 6) {
                                            int iM55249R6 = rq2Var.m55249R();
                                            int iM55249R7 = rq2Var.m55249R();
                                            int i11 = iM55249R7 >> 4;
                                            int iM55249R8 = ((iM55249R7 & 15) << 8) | rq2Var.m55249R();
                                            int iM55249R9 = rq2Var.m55249R();
                                            int iM55249R10 = rq2Var.m55249R();
                                            this.f50779i = new Rect((iM55249R6 << i10) | i11, (iM55249R9 << i10) | (iM55249R10 >> 4), iM55249R8 + 1, (((iM55249R10 & 15) << 8) | rq2Var.m55249R()) + 1);
                                            c12 = 1;
                                            i10 = 4;
                                        } else {
                                            t82.m56035c("VobsubParser", "Incomplete area command");
                                        }
                                        break;
                                    case 6:
                                        if (rq2Var.m55234C() >= i10) {
                                            this.f50780j = rq2Var.m55250S();
                                            this.f50781k = rq2Var.m55250S();
                                        } else {
                                            t82.m56035c("VobsubParser", "Incomplete offsets command");
                                        }
                                        break;
                                    default:
                                        StringBuilder sb2 = new StringBuilder(String.valueOf(iM55249R).length() + 22);
                                        sb2.append("Unrecognized command: ");
                                        sb2.append(iM55249R);
                                        t82.m56035c("VobsubParser", sb2.toString());
                                        break;
                                }
                                if (rq2Var.m55237F() >= iM55235D) {
                                }
                            }
                            c12 = c10;
                        }
                    }
                }
                if (c11 != 0) {
                    rq2Var.m55238G(iM55250S2);
                }
                c10 = c11;
            }
        } while (c10 != 0);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long m51301e() {
        return this.f50772b;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long m51302f() {
        return this.f50773c;
    }

    /* JADX INFO: renamed from: h */
    public final void m51303h(gl2 gl2Var, boolean z10, Rect rect, int[] iArr) {
        int i10;
        int i11;
        int i12 = !z10 ? 1 : 0;
        int iWidth = rect.width();
        int i13 = i12 * iWidth;
        int iHeight = rect.height();
        while (true) {
            int i14 = 0;
            do {
                int i15 = 1;
                int iM49766j = 0;
                while (true) {
                    if (iM49766j >= i15 || i15 > 64) {
                        i10 = iM49766j & 3;
                        if (iM49766j >= 4) {
                            i11 = iM49766j >> 2;
                            break;
                        } else {
                            i11 = iWidth;
                            break;
                        }
                    }
                    if (gl2Var.m49759c() < 4) {
                        i10 = -1;
                        i11 = 0;
                        break;
                    } else {
                        iM49766j = (iM49766j << 4) | gl2Var.m49766j(4);
                        i15 <<= 2;
                    }
                }
                int iMin = Math.min(i11, iWidth - i14);
                if (iMin > 0) {
                    int i16 = i13 + iMin;
                    Arrays.fill(iArr, i13, i16, this.f50771a[i10]);
                    i14 += iMin;
                    i13 = i16;
                }
            } while (i14 < iWidth);
            i12 += 2;
            if (i12 >= iHeight) {
                return;
            }
            i13 = i12 * iWidth;
            gl2Var.m49769m();
        }
    }
}
