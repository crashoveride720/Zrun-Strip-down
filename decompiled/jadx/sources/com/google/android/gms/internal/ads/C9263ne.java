package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ne */
/* JADX INFO: loaded from: classes4.dex */
public final class C9263ne implements InterfaceC8817be {

    /* JADX INFO: renamed from: h */
    public static final byte[] f53274h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i */
    public static final byte[] f53275i = {0, 119, CommandCode.COMMAND_CON_TRANSLATOR, -1};

    /* JADX INFO: renamed from: j */
    public static final byte[] f53276j = {0, 17, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_REQ_TEMP_TEST, 68, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 102, 119, CommandCode.COMMAND_CON_TRANSLATOR, -103, CommandCode.COMMAND_TEST_GET_FLASH, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a */
    public final Paint f53277a;

    /* JADX INFO: renamed from: b */
    public final Paint f53278b;

    /* JADX INFO: renamed from: c */
    public final Canvas f53279c;

    /* JADX INFO: renamed from: d */
    public final C9003ge f53280d;

    /* JADX INFO: renamed from: e */
    public final C8965fe f53281e;

    /* JADX INFO: renamed from: f */
    public final C9225me f53282f;

    /* JADX INFO: renamed from: g */
    public Bitmap f53283g;

    public C9263ne(List list) {
        rq2 rq2Var = new rq2((byte[]) list.get(0));
        int iM55250S = rq2Var.m55250S();
        int iM55250S2 = rq2Var.m55250S();
        Paint paint = new Paint();
        this.f53277a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f53278b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f53279c = new Canvas();
        this.f53280d = new C9003ge(719, 575, 0, 719, 0, 575);
        this.f53281e = new C8965fe(0, m53401d(), m53402e(), m53403f());
        this.f53282f = new C9225me(iM55250S, iM55250S2);
    }

    /* JADX INFO: renamed from: b */
    public static C8965fe m53399b(gl2 gl2Var, int i10) {
        int[] iArr;
        int iM49766j;
        int iM49766j2;
        int iM49766j3;
        int iM49766j4;
        int i11 = 8;
        int iM49766j5 = gl2Var.m49766j(8);
        gl2Var.m49764h(8);
        int[] iArrM53401d = m53401d();
        int[] iArrM53402e = m53402e();
        int[] iArrM53403f = m53403f();
        int i12 = i10 - 2;
        while (i12 > 0) {
            int iM49766j6 = gl2Var.m49766j(i11);
            int iM49766j7 = gl2Var.m49766j(i11);
            if ((iM49766j7 & 128) != 0) {
                iArr = iArrM53401d;
            } else {
                iArr = (iM49766j7 & 64) != 0 ? iArrM53402e : iArrM53403f;
            }
            if ((iM49766j7 & 1) != 0) {
                iM49766j3 = gl2Var.m49766j(i11);
                iM49766j4 = gl2Var.m49766j(i11);
                iM49766j = gl2Var.m49766j(i11);
                iM49766j2 = gl2Var.m49766j(i11);
                i12 -= 6;
            } else {
                int iM49766j8 = gl2Var.m49766j(6) << 2;
                int iM49766j9 = gl2Var.m49766j(4) << 4;
                i12 -= 4;
                iM49766j = gl2Var.m49766j(4) << 4;
                iM49766j2 = gl2Var.m49766j(2) << 6;
                iM49766j3 = iM49766j8;
                iM49766j4 = iM49766j9;
            }
            if (iM49766j3 == 0) {
                iM49766j2 = 255;
            }
            if (iM49766j3 == 0) {
                iM49766j = 0;
            }
            if (iM49766j3 == 0) {
                iM49766j4 = 0;
            }
            int i13 = iM49766j + ErrorCode.ERR_OUTPUT_EXCEPTION;
            int i14 = i11;
            double d10 = iM49766j3;
            String str = m93.f52494a;
            double d11 = iM49766j4 + ErrorCode.ERR_OUTPUT_EXCEPTION;
            double d12 = i13;
            iArr[iM49766j6] = Math.max(0, Math.min((int) (d10 + (d12 * 1.772d)), 255)) | (Math.max(0, Math.min((int) (d10 + (1.402d * d11)), 255)) << 16) | (((byte) (255 - (iM49766j2 & 255))) << BTConstants.NOTIFY_TYPE_MEITUAN) | (Math.max(0, Math.min((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 255)) << 8);
            iM49766j5 = iM49766j5;
            i11 = i14;
        }
        return new C8965fe(iM49766j5, iArrM53401d, iArrM53402e, iArrM53403f);
    }

    /* JADX INFO: renamed from: c */
    public static C9040he m53400c(gl2 gl2Var) {
        byte[] bArr;
        int iM49766j = gl2Var.m49766j(16);
        gl2Var.m49764h(4);
        int iM49766j2 = gl2Var.m49766j(2);
        boolean zM49765i = gl2Var.m49765i();
        gl2Var.m49764h(1);
        byte[] bArr2 = m93.f52495b;
        if (iM49766j2 != 1) {
            if (iM49766j2 == 0) {
                int iM49766j3 = gl2Var.m49766j(16);
                int iM49766j4 = gl2Var.m49766j(16);
                if (iM49766j3 > 0) {
                    bArr2 = new byte[iM49766j3];
                    gl2Var.m49770n(bArr2, 0, iM49766j3);
                }
                if (iM49766j4 > 0) {
                    bArr = new byte[iM49766j4];
                    gl2Var.m49770n(bArr, 0, iM49766j4);
                }
            }
            return new C9040he(iM49766j, zM49765i, bArr2, bArr);
        }
        gl2Var.m49764h(gl2Var.m49766j(8) * 16);
        bArr = bArr2;
        return new C9040he(iM49766j, zM49765i, bArr2, bArr);
    }

    /* JADX INFO: renamed from: d */
    public static int[] m53401d() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    /* JADX INFO: renamed from: e */
    public static int[] m53402e() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i10 = 1; i10 < 16; i10++) {
            int i11 = i10 & 4;
            int i12 = i10 & 2;
            int i13 = i10 & 1;
            if (i10 < 8) {
                iArr[i10] = ((1 != i13 ? 0 : 255) << 16) | (-16777216) | ((i12 != 0 ? 255 : 0) << 8) | (i11 == 0 ? 0 : 255);
            } else {
                iArr[i10] = ((1 != i13 ? 0 : 127) << 16) | (-16777216) | ((i12 != 0 ? 127 : 0) << 8) | (i11 == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: f */
    public static int[] m53403f() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i10 = 0; i10 < 256; i10++) {
            if (i10 < 8) {
                iArr[i10] = (((i10 & 2) != 0 ? 255 : 0) << 8) | ((1 != (i10 & 1) ? 0 : 255) << 16) | 1056964608 | ((i10 & 4) == 0 ? 0 : 255);
            } else {
                int i11 = i10 & 136;
                if (i11 == 0) {
                    iArr[i10] = ((((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0)) << 8) | (((1 != (i10 & 1) ? 0 : 85) + ((i10 & 16) != 0 ? 170 : 0)) << 16) | (-16777216) | (((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i11 == 8) {
                    iArr[i10] = ((((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0)) << 8) | (((1 != (i10 & 1) ? 0 : 85) + ((i10 & 16) != 0 ? 170 : 0)) << 16) | 2130706432 | (((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i11 == 128) {
                    iArr[i10] = (((((i10 & 2) != 0 ? 43 : 0) + 127) + ((i10 & 32) != 0 ? 85 : 0)) << 8) | ((((1 != (i10 & 1) ? 0 : 43) + 127) + ((i10 & 16) != 0 ? 85 : 0)) << 16) | (-16777216) | (((i10 & 4) == 0 ? 0 : 43) + 127 + ((i10 & 64) == 0 ? 0 : 85));
                } else if (i11 == 136) {
                    iArr[i10] = ((((i10 & 2) != 0 ? 43 : 0) + ((i10 & 32) != 0 ? 85 : 0)) << 8) | (((1 != (i10 & 1) ? 0 : 43) + ((i10 & 16) != 0 ? 85 : 0)) << 16) | (-16777216) | (((i10 & 4) == 0 ? 0 : 43) + ((i10 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:122:0x0201 A[LOOP:3: B:89:0x0163->B:122:0x0201, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x01fa A[SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public static void m53404g(byte[] bArr, int[] iArr, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        char c10;
        int iM49766j;
        int iM49766j2;
        int iM49766j3;
        int i13;
        int iM49766j4;
        int iM49766j5;
        int i14;
        int i15;
        int iM49766j6;
        int i16;
        Paint paint2 = paint;
        gl2 gl2Var = new gl2(bArr, bArr.length);
        int i17 = i11;
        int i18 = i12;
        byte[] bArrM53405h = null;
        byte[] bArrM53405h2 = null;
        byte[] bArrM53405h3 = null;
        while (gl2Var.m49759c() != 0) {
            int iM49766j7 = gl2Var.m49766j(8);
            if (iM49766j7 != 240) {
                int i19 = 4;
                int i20 = 1;
                int i21 = 2;
                switch (iM49766j7) {
                    case 16:
                        int i22 = 1;
                        if (i10 == 3) {
                            if (bArrM53405h == null) {
                                bArr3 = f53275i;
                                bArr2 = bArr3;
                            } else {
                                bArr2 = bArrM53405h;
                            }
                        } else if (i10 != 2) {
                            bArr2 = null;
                        } else if (bArrM53405h3 == null) {
                            bArr3 = f53274h;
                            bArr2 = bArr3;
                        } else {
                            bArr2 = bArrM53405h3;
                        }
                        int i23 = 0;
                        while (true) {
                            int iM49766j8 = gl2Var.m49766j(2);
                            if (iM49766j8 != 0) {
                                iM49766j2 = i22;
                                iM49766j = iM49766j8;
                            } else {
                                if (gl2Var.m49765i()) {
                                    iM49766j3 = gl2Var.m49766j(3) + 3;
                                    iM49766j = gl2Var.m49766j(2);
                                } else {
                                    if (gl2Var.m49765i()) {
                                        iM49766j2 = i22;
                                        iM49766j = 0;
                                    } else {
                                        int iM49766j9 = gl2Var.m49766j(2);
                                        if (iM49766j9 == 0) {
                                            c10 = 4;
                                            i23 = i22;
                                            iM49766j = 0;
                                            iM49766j2 = 0;
                                        } else if (iM49766j9 == i22) {
                                            c10 = 4;
                                            i23 = i23;
                                            iM49766j2 = 2;
                                            iM49766j = 0;
                                        } else if (iM49766j9 == 2) {
                                            c10 = 4;
                                            i23 = i23;
                                            iM49766j2 = gl2Var.m49766j(4) + 12;
                                            iM49766j = gl2Var.m49766j(2);
                                        } else if (iM49766j9 != 3) {
                                            iM49766j = 0;
                                            iM49766j2 = 0;
                                        } else {
                                            iM49766j3 = gl2Var.m49766j(8) + 29;
                                            iM49766j = gl2Var.m49766j(2);
                                        }
                                        if (iM49766j2 == 0 && paint2 != null) {
                                            int i24 = i18 + 1;
                                            float f10 = i18;
                                            if (bArr2 != 0) {
                                                iM49766j = bArr2[iM49766j];
                                            }
                                            paint2.setColor(iArr[iM49766j]);
                                            canvas.drawRect(i17, f10, i17 + iM49766j2, i24, paint2);
                                        }
                                        i17 += iM49766j2;
                                        if (i23 != 0) {
                                            gl2Var.m49769m();
                                        } else {
                                            paint2 = paint;
                                            i23 = i23;
                                            i22 = 1;
                                        }
                                    }
                                    c10 = 4;
                                    if (iM49766j2 == 0) {
                                    }
                                    i17 += iM49766j2;
                                    if (i23 != 0) {
                                        gl2Var.m49769m();
                                    } else {
                                        paint2 = paint;
                                        i23 = i23;
                                        i22 = 1;
                                    }
                                }
                                iM49766j2 = iM49766j3;
                            }
                            c10 = 4;
                            if (iM49766j2 == 0) {
                            }
                            i17 += iM49766j2;
                            if (i23 != 0) {
                                gl2Var.m49769m();
                            } else {
                                paint2 = paint;
                                i23 = i23;
                                i22 = 1;
                            }
                            break;
                        }
                        break;
                    case 17:
                        byte[] bArr4 = i10 == 3 ? bArrM53405h2 == null ? f53276j : bArrM53405h2 : null;
                        boolean z10 = false;
                        while (true) {
                            int iM49766j10 = gl2Var.m49766j(i19);
                            if (iM49766j10 != 0) {
                                i13 = 1;
                                z10 = z10;
                            } else if (gl2Var.m49765i()) {
                                if (gl2Var.m49765i()) {
                                    int iM49766j11 = gl2Var.m49766j(i21);
                                    if (iM49766j11 == 0) {
                                        i13 = 1;
                                    } else if (iM49766j11 == 1) {
                                        i13 = i21;
                                    } else if (iM49766j11 == i21) {
                                        iM49766j4 = gl2Var.m49766j(i19) + 9;
                                        iM49766j5 = gl2Var.m49766j(i19);
                                    } else if (iM49766j11 != 3) {
                                        z10 = z10;
                                        iM49766j10 = 0;
                                        i13 = 0;
                                    } else {
                                        iM49766j4 = gl2Var.m49766j(8) + 25;
                                        iM49766j5 = gl2Var.m49766j(i19);
                                    }
                                    iM49766j10 = 0;
                                } else {
                                    iM49766j4 = gl2Var.m49766j(i21) + i19;
                                    iM49766j5 = gl2Var.m49766j(i19);
                                }
                                i13 = iM49766j4;
                                z10 = z10;
                                iM49766j10 = iM49766j5;
                            } else {
                                int iM49766j12 = gl2Var.m49766j(3);
                                if (iM49766j12 != 0) {
                                    i13 = iM49766j12 + 2;
                                    iM49766j10 = 0;
                                } else {
                                    z10 = true;
                                    iM49766j10 = 0;
                                    i13 = 0;
                                }
                            }
                            if (i13 == 0 || paint2 == null) {
                                i14 = i21;
                            } else {
                                int i25 = i18 + 1;
                                float f11 = i18;
                                if (bArr4 != 0) {
                                    iM49766j10 = bArr4[iM49766j10];
                                }
                                paint2.setColor(iArr[iM49766j10]);
                                i14 = 2;
                                canvas.drawRect(i17, f11, i17 + i13, i25, paint2);
                            }
                            i17 += i13;
                            if (z10) {
                                gl2Var.m49769m();
                                continue;
                            } else {
                                i21 = i14;
                                z10 = z10;
                                i19 = 4;
                            }
                            break;
                        }
                        break;
                    case 18:
                        int i26 = i17;
                        int i27 = 0;
                        while (true) {
                            int iM49766j13 = gl2Var.m49766j(8);
                            if (iM49766j13 != 0) {
                                i15 = i27;
                                iM49766j6 = i20;
                            } else if (gl2Var.m49765i()) {
                                i15 = i27;
                                iM49766j6 = gl2Var.m49766j(7);
                                iM49766j13 = gl2Var.m49766j(8);
                            } else {
                                int iM49766j14 = gl2Var.m49766j(7);
                                if (iM49766j14 != 0) {
                                    i15 = i27;
                                    iM49766j6 = iM49766j14;
                                    iM49766j13 = 0;
                                } else {
                                    i15 = i20;
                                    iM49766j13 = 0;
                                    iM49766j6 = 0;
                                }
                            }
                            if (iM49766j6 == 0 || paint2 == null) {
                                i16 = i20;
                            } else {
                                paint2.setColor(iArr[iM49766j13]);
                                i16 = i20;
                                canvas.drawRect(i26, i18, i26 + iM49766j6, i18 + 1, paint2);
                            }
                            i26 += iM49766j6;
                            if (i15 != 0) {
                                i17 = i26;
                                continue;
                            } else {
                                i20 = i16;
                                i27 = i15;
                            }
                            break;
                        }
                        break;
                    default:
                        switch (iM49766j7) {
                            case 32:
                                bArrM53405h3 = m53405h(4, 4, gl2Var);
                                break;
                            case 33:
                                bArrM53405h = m53405h(4, 8, gl2Var);
                                break;
                            case 34:
                                bArrM53405h2 = m53405h(16, 8, gl2Var);
                                break;
                            default:
                                continue;
                        }
                        break;
                }
            } else {
                i18 += 2;
                i17 = i11;
            }
            paint2 = paint;
        }
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m53405h(int i10, int i11, gl2 gl2Var) {
        byte[] bArr = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr[i12] = (byte) gl2Var.m49766j(i11);
        }
        return bArr;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8817be
    /* JADX INFO: renamed from: a */
    public final void mo46929a(byte[] bArr, int i10, int i11, C8779ae c8779ae, ev1 ev1Var) {
        boolean z10;
        C9448sd c9448sd;
        Canvas canvas;
        char c10;
        char c11;
        char c12;
        int i12;
        Canvas canvas2;
        int i13;
        C9150ke c9150ke;
        int iM49766j;
        int iM49766j2;
        int iM49766j3;
        int iM49766j4;
        int i14;
        int iM49766j5;
        gl2 gl2Var = new gl2(bArr, i10 + i11);
        gl2Var.m49762f(i10);
        while (true) {
            z10 = true;
            if (gl2Var.m49759c() >= 48 && gl2Var.m49766j(8) == 15) {
                C9225me c9225me = this.f53282f;
                int iM49766j6 = gl2Var.m49766j(8);
                int iM49766j7 = gl2Var.m49766j(16);
                int iM49766j8 = gl2Var.m49766j(16);
                int iM49761e = gl2Var.m49761e() + iM49766j8;
                if (iM49766j8 * 8 > gl2Var.m49759c()) {
                    t82.m56035c("DvbParser", "Data field length exceeds limit");
                    gl2Var.m49764h(gl2Var.m49759c());
                } else {
                    switch (iM49766j6) {
                        case 16:
                            if (iM49766j7 == c9225me.f52572a) {
                                C9078ie c9078ie = c9225me.f52580i;
                                int iM49766j9 = gl2Var.m49766j(8);
                                int iM49766j10 = gl2Var.m49766j(4);
                                int iM49766j11 = gl2Var.m49766j(2);
                                gl2Var.m49764h(2);
                                SparseArray sparseArray = new SparseArray();
                                for (int i15 = iM49766j8 - 2; i15 > 0; i15 -= 6) {
                                    int iM49766j12 = gl2Var.m49766j(8);
                                    gl2Var.m49764h(8);
                                    sparseArray.put(iM49766j12, new C9113je(gl2Var.m49766j(16), gl2Var.m49766j(16)));
                                }
                                C9078ie c9078ie2 = new C9078ie(iM49766j9, iM49766j10, iM49766j11, sparseArray);
                                if (c9078ie2.f49846b != 0) {
                                    c9225me.f52580i = c9078ie2;
                                    c9225me.f52574c.clear();
                                    c9225me.f52575d.clear();
                                    c9225me.f52576e.clear();
                                } else if (c9078ie != null) {
                                    if (c9078ie.f49845a != c9078ie2.f49845a) {
                                        c9225me.f52580i = c9078ie2;
                                    }
                                }
                            }
                            break;
                        case 17:
                            C9078ie c9078ie3 = c9225me.f52580i;
                            if (iM49766j7 == c9225me.f52572a && c9078ie3 != null) {
                                int iM49766j13 = gl2Var.m49766j(8);
                                gl2Var.m49764h(4);
                                boolean zM49765i = gl2Var.m49765i();
                                gl2Var.m49764h(3);
                                int iM49766j14 = gl2Var.m49766j(16);
                                int iM49766j15 = gl2Var.m49766j(16);
                                int iM49766j16 = gl2Var.m49766j(3);
                                int iM49766j17 = gl2Var.m49766j(3);
                                gl2Var.m49764h(2);
                                int iM49766j18 = gl2Var.m49766j(8);
                                int iM49766j19 = gl2Var.m49766j(8);
                                int iM49766j20 = gl2Var.m49766j(4);
                                int iM49766j21 = gl2Var.m49766j(2);
                                gl2Var.m49764h(2);
                                int i16 = iM49766j8 - 10;
                                SparseArray sparseArray2 = new SparseArray();
                                while (i16 > 0) {
                                    int iM49766j22 = gl2Var.m49766j(16);
                                    int iM49766j23 = gl2Var.m49766j(2);
                                    int iM49766j24 = gl2Var.m49766j(2);
                                    int iM49766j25 = gl2Var.m49766j(12);
                                    gl2Var.m49764h(4);
                                    int iM49766j26 = gl2Var.m49766j(12);
                                    int i17 = i16 - 6;
                                    if (iM49766j23 == 1) {
                                        i16 -= 8;
                                        iM49766j = gl2Var.m49766j(8);
                                        iM49766j2 = gl2Var.m49766j(8);
                                    } else if (iM49766j23 == 2) {
                                        iM49766j23 = 2;
                                        i16 -= 8;
                                        iM49766j = gl2Var.m49766j(8);
                                        iM49766j2 = gl2Var.m49766j(8);
                                    } else {
                                        i16 = i17;
                                        iM49766j = 0;
                                        iM49766j2 = 0;
                                    }
                                    sparseArray2.put(iM49766j22, new C9188le(iM49766j23, iM49766j24, iM49766j25, iM49766j26, iM49766j, iM49766j2));
                                }
                                C9150ke c9150ke2 = new C9150ke(iM49766j13, zM49765i, iM49766j14, iM49766j15, iM49766j16, iM49766j17, iM49766j18, iM49766j19, iM49766j20, iM49766j21, sparseArray2);
                                if (c9078ie3.f49846b == 0 && (c9150ke = (C9150ke) c9225me.f52574c.get(c9150ke2.f51333a)) != null) {
                                    int i18 = 0;
                                    while (true) {
                                        SparseArray sparseArray3 = c9150ke.f51342j;
                                        if (i18 < sparseArray3.size()) {
                                            c9150ke2.f51342j.put(sparseArray3.keyAt(i18), (C9188le) sparseArray3.valueAt(i18));
                                            i18++;
                                        }
                                    }
                                }
                                c9225me.f52574c.put(c9150ke2.f51333a, c9150ke2);
                            }
                            break;
                        case 18:
                            if (iM49766j7 == c9225me.f52572a) {
                                C8965fe c8965feM53399b = m53399b(gl2Var, iM49766j8);
                                c9225me.f52575d.put(c8965feM53399b.f47497a, c8965feM53399b);
                            } else if (iM49766j7 == c9225me.f52573b) {
                                C8965fe c8965feM53399b2 = m53399b(gl2Var, iM49766j8);
                                c9225me.f52577f.put(c8965feM53399b2.f47497a, c8965feM53399b2);
                            }
                            break;
                        case 19:
                            if (iM49766j7 == c9225me.f52572a) {
                                C9040he c9040heM53400c = m53400c(gl2Var);
                                c9225me.f52576e.put(c9040heM53400c.f49220a, c9040heM53400c);
                            } else if (iM49766j7 == c9225me.f52573b) {
                                C9040he c9040heM53400c2 = m53400c(gl2Var);
                                c9225me.f52578g.put(c9040heM53400c2.f49220a, c9040heM53400c2);
                            }
                            break;
                        case 20:
                            if (iM49766j7 == c9225me.f52572a) {
                                gl2Var.m49764h(4);
                                boolean zM49765i2 = gl2Var.m49765i();
                                gl2Var.m49764h(3);
                                int iM49766j27 = gl2Var.m49766j(16);
                                int iM49766j28 = gl2Var.m49766j(16);
                                if (zM49765i2) {
                                    int iM49766j29 = gl2Var.m49766j(16);
                                    iM49766j3 = gl2Var.m49766j(16);
                                    iM49766j5 = gl2Var.m49766j(16);
                                    iM49766j4 = gl2Var.m49766j(16);
                                    i14 = iM49766j29;
                                } else {
                                    iM49766j3 = iM49766j27;
                                    iM49766j4 = iM49766j28;
                                    i14 = 0;
                                    iM49766j5 = 0;
                                }
                                c9225me.f52579h = new C9003ge(iM49766j27, iM49766j28, i14, iM49766j3, iM49766j5, iM49766j4);
                            }
                            break;
                    }
                    gl2Var.m49771o(iM49761e - gl2Var.m49761e());
                }
            }
        }
        C9225me c9225me2 = this.f53282f;
        C9078ie c9078ie4 = c9225me2.f52580i;
        if (c9078ie4 == null) {
            c9448sd = new C9448sd(m94.m52735r(), -9223372036854775807L, -9223372036854775807L);
        } else {
            C9003ge c9003ge = c9225me2.f52579h;
            if (c9003ge == null) {
                c9003ge = this.f53280d;
            }
            Bitmap bitmap = this.f53283g;
            if (bitmap == null || c9003ge.f48283a + 1 != bitmap.getWidth() || c9003ge.f48284b + 1 != this.f53283g.getHeight()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(c9003ge.f48283a + 1, c9003ge.f48284b + 1, Bitmap.Config.ARGB_8888);
                this.f53283g = bitmapCreateBitmap;
                this.f53279c.setBitmap(bitmapCreateBitmap);
            }
            ArrayList arrayList = new ArrayList();
            SparseArray sparseArray4 = c9078ie4.f49847c;
            int i19 = 0;
            while (i19 < sparseArray4.size()) {
                Canvas canvas3 = this.f53279c;
                canvas3.save();
                C9113je c9113je = (C9113je) sparseArray4.valueAt(i19);
                C9150ke c9150ke3 = (C9150ke) c9225me2.f52574c.get(sparseArray4.keyAt(i19));
                int i20 = c9113je.f50737a + c9003ge.f48285c;
                int i21 = c9113je.f50738b + c9003ge.f48287e;
                int i22 = c9150ke3.f51335c;
                int i23 = i20 + i22;
                boolean z11 = z10;
                int iMin = Math.min(i23, c9003ge.f48286d);
                int i24 = c9150ke3.f51336d;
                int i25 = i21 + i24;
                canvas3.clipRect(i20, i21, iMin, Math.min(i25, c9003ge.f48288f));
                int i26 = c9150ke3.f51338f;
                C8965fe c8965fe = (C8965fe) c9225me2.f52575d.get(i26);
                if (c8965fe == null && (c8965fe = (C8965fe) c9225me2.f52577f.get(i26)) == null) {
                    c8965fe = this.f53281e;
                }
                SparseArray sparseArray5 = c9150ke3.f51342j;
                SparseArray sparseArray6 = sparseArray4;
                int i27 = i19;
                int i28 = 0;
                while (i28 < sparseArray5.size()) {
                    int iKeyAt = sparseArray5.keyAt(i28);
                    int i29 = i28;
                    C9188le c9188le = (C9188le) sparseArray5.valueAt(i28);
                    SparseArray sparseArray7 = sparseArray5;
                    C9040he c9040he = (C9040he) c9225me2.f52576e.get(iKeyAt);
                    if (c9040he == null) {
                        c9040he = (C9040he) c9225me2.f52578g.get(iKeyAt);
                    }
                    if (c9040he != null) {
                        Paint paint = c9040he.f49221b ? null : this.f53277a;
                        int i30 = c9150ke3.f51337e;
                        int i31 = c9188le.f51951a + i20;
                        int i32 = i21 + c9188le.f51952b;
                        canvas2 = canvas3;
                        int[] iArr = i30 == 3 ? c8965fe.f47500d : i30 == 2 ? c8965fe.f47499c : c8965fe.f47498b;
                        i13 = i23;
                        m53404g(c9040he.f49222c, iArr, i30, i31, i32, paint, canvas2);
                        m53404g(c9040he.f49223d, iArr, i30, i31, i32 + 1, paint, canvas2);
                    } else {
                        canvas2 = canvas3;
                        i13 = i23;
                    }
                    i20 = i20;
                    i23 = i13;
                    i28 = i29 + 1;
                    i22 = i22;
                    canvas3 = canvas2;
                    sparseArray5 = sparseArray7;
                    c9225me2 = c9225me2;
                }
                C9225me c9225me3 = c9225me2;
                Canvas canvas4 = canvas3;
                int i33 = i20;
                int i34 = i22;
                int i35 = i23;
                float f10 = i21;
                float f11 = i33;
                if (c9150ke3.f51334b) {
                    int i36 = c9150ke3.f51337e;
                    if (i36 == 3) {
                        i12 = c8965fe.f47500d[c9150ke3.f51339g];
                        c12 = 2;
                    } else {
                        c12 = 2;
                        i12 = i36 == 2 ? c8965fe.f47499c[c9150ke3.f51340h] : c8965fe.f47498b[c9150ke3.f51341i];
                    }
                    Paint paint2 = this.f53278b;
                    paint2.setColor(i12);
                    float f12 = i35;
                    c11 = c12;
                    c10 = 3;
                    canvas = canvas4;
                    canvas.drawRect(f11, f10, f12, i25, paint2);
                } else {
                    canvas = canvas4;
                    c10 = 3;
                    c11 = 2;
                }
                f71 f71Var = new f71();
                f71Var.m49073c(Bitmap.createBitmap(this.f53283g, i33, i21, i34, i24));
                float f13 = c9003ge.f48283a;
                f71Var.m49079i(f11 / f13);
                f71Var.m49080j(0);
                float f14 = c9003ge.f48284b;
                f71Var.m49076f(f10 / f14, 0);
                f71Var.m49077g(0);
                f71Var.m49083m(i34 / f13);
                f71Var.m49084n(i24 / f14);
                arrayList.add(f71Var.m49088r());
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                i19 = i27 + 1;
                z10 = z11;
                c9225me2 = c9225me3;
                sparseArray4 = sparseArray6;
            }
            c9448sd = new C9448sd(arrayList, -9223372036854775807L, -9223372036854775807L);
        }
        ev1Var.mo48188a(c9448sd);
    }
}
