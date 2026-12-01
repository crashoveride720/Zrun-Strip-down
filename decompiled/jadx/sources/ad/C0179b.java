package ad;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.qix.library.command.CommandCode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p456ld.C15679a0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p755yc.C20609b;

/* JADX INFO: renamed from: ad.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C0179b {

    /* JADX INFO: renamed from: h */
    public static final byte[] f698h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i */
    public static final byte[] f699i = {0, 119, CommandCode.COMMAND_CON_TRANSLATOR, -1};

    /* JADX INFO: renamed from: j */
    public static final byte[] f700j = {0, 17, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_REQ_TEMP_TEST, 68, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 102, 119, CommandCode.COMMAND_CON_TRANSLATOR, -103, CommandCode.COMMAND_TEST_GET_FLASH, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a */
    public final Paint f701a;

    /* JADX INFO: renamed from: b */
    public final Paint f702b;

    /* JADX INFO: renamed from: c */
    public final Canvas f703c;

    /* JADX INFO: renamed from: d */
    public final b f704d;

    /* JADX INFO: renamed from: e */
    public final a f705e;

    /* JADX INFO: renamed from: f */
    public final h f706f;

    /* JADX INFO: renamed from: g */
    public Bitmap f707g;

    /* JADX INFO: renamed from: ad.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f708a;

        /* JADX INFO: renamed from: b */
        public final int[] f709b;

        /* JADX INFO: renamed from: c */
        public final int[] f710c;

        /* JADX INFO: renamed from: d */
        public final int[] f711d;

        public a(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f708a = i10;
            this.f709b = iArr;
            this.f710c = iArr2;
            this.f711d = iArr3;
        }
    }

    /* JADX INFO: renamed from: ad.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f712a;

        /* JADX INFO: renamed from: b */
        public final int f713b;

        /* JADX INFO: renamed from: c */
        public final int f714c;

        /* JADX INFO: renamed from: d */
        public final int f715d;

        /* JADX INFO: renamed from: e */
        public final int f716e;

        /* JADX INFO: renamed from: f */
        public final int f717f;

        public b(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f712a = i10;
            this.f713b = i11;
            this.f714c = i12;
            this.f715d = i13;
            this.f716e = i14;
            this.f717f = i15;
        }
    }

    /* JADX INFO: renamed from: ad.b$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f718a;

        /* JADX INFO: renamed from: b */
        public final boolean f719b;

        /* JADX INFO: renamed from: c */
        public final byte[] f720c;

        /* JADX INFO: renamed from: d */
        public final byte[] f721d;

        public c(int i10, boolean z10, byte[] bArr, byte[] bArr2) {
            this.f718a = i10;
            this.f719b = z10;
            this.f720c = bArr;
            this.f721d = bArr2;
        }
    }

    /* JADX INFO: renamed from: ad.b$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final int f722a;

        /* JADX INFO: renamed from: b */
        public final int f723b;

        /* JADX INFO: renamed from: c */
        public final int f724c;

        /* JADX INFO: renamed from: d */
        public final SparseArray<e> f725d;

        public d(int i10, int i11, int i12, SparseArray<e> sparseArray) {
            this.f722a = i10;
            this.f723b = i11;
            this.f724c = i12;
            this.f725d = sparseArray;
        }
    }

    /* JADX INFO: renamed from: ad.b$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final int f726a;

        /* JADX INFO: renamed from: b */
        public final int f727b;

        public e(int i10, int i11) {
            this.f726a = i10;
            this.f727b = i11;
        }
    }

    /* JADX INFO: renamed from: ad.b$f */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final int f728a;

        /* JADX INFO: renamed from: b */
        public final boolean f729b;

        /* JADX INFO: renamed from: c */
        public final int f730c;

        /* JADX INFO: renamed from: d */
        public final int f731d;

        /* JADX INFO: renamed from: e */
        public final int f732e;

        /* JADX INFO: renamed from: f */
        public final int f733f;

        /* JADX INFO: renamed from: g */
        public final int f734g;

        /* JADX INFO: renamed from: h */
        public final int f735h;

        /* JADX INFO: renamed from: i */
        public final int f736i;

        /* JADX INFO: renamed from: j */
        public final int f737j;

        /* JADX INFO: renamed from: k */
        public final SparseArray<g> f738k;

        public f(int i10, boolean z10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, SparseArray<g> sparseArray) {
            this.f728a = i10;
            this.f729b = z10;
            this.f730c = i11;
            this.f731d = i12;
            this.f732e = i13;
            this.f733f = i14;
            this.f734g = i15;
            this.f735h = i16;
            this.f736i = i17;
            this.f737j = i18;
            this.f738k = sparseArray;
        }

        /* JADX INFO: renamed from: a */
        public void m839a(f fVar) {
            SparseArray<g> sparseArray = fVar.f738k;
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                this.f738k.put(sparseArray.keyAt(i10), sparseArray.valueAt(i10));
            }
        }
    }

    /* JADX INFO: renamed from: ad.b$g */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public final int f739a;

        /* JADX INFO: renamed from: b */
        public final int f740b;

        /* JADX INFO: renamed from: c */
        public final int f741c;

        /* JADX INFO: renamed from: d */
        public final int f742d;

        /* JADX INFO: renamed from: e */
        public final int f743e;

        /* JADX INFO: renamed from: f */
        public final int f744f;

        public g(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f739a = i10;
            this.f740b = i11;
            this.f741c = i12;
            this.f742d = i13;
            this.f743e = i14;
            this.f744f = i15;
        }
    }

    /* JADX INFO: renamed from: ad.b$h */
    public static final class h {

        /* JADX INFO: renamed from: a */
        public final int f745a;

        /* JADX INFO: renamed from: b */
        public final int f746b;

        /* JADX INFO: renamed from: c */
        public final SparseArray<f> f747c = new SparseArray<>();

        /* JADX INFO: renamed from: d */
        public final SparseArray<a> f748d = new SparseArray<>();

        /* JADX INFO: renamed from: e */
        public final SparseArray<c> f749e = new SparseArray<>();

        /* JADX INFO: renamed from: f */
        public final SparseArray<a> f750f = new SparseArray<>();

        /* JADX INFO: renamed from: g */
        public final SparseArray<c> f751g = new SparseArray<>();

        /* JADX INFO: renamed from: h */
        public b f752h;

        /* JADX INFO: renamed from: i */
        public d f753i;

        public h(int i10, int i11) {
            this.f745a = i10;
            this.f746b = i11;
        }

        /* JADX INFO: renamed from: a */
        public void m840a() {
            this.f747c.clear();
            this.f748d.clear();
            this.f749e.clear();
            this.f750f.clear();
            this.f751g.clear();
            this.f752h = null;
            this.f753i = null;
        }
    }

    public C0179b(int i10, int i11) {
        Paint paint = new Paint();
        this.f701a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f702b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f703c = new Canvas();
        this.f704d = new b(719, 575, 0, 719, 0, 575);
        this.f705e = new a(0, m822c(), m823d(), m824e());
        this.f706f = new h(i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m821a(int i10, int i11, C15679a0 c15679a0) {
        byte[] bArr = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr[i12] = (byte) c15679a0.m80405h(i11);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public static int[] m822c() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    /* JADX INFO: renamed from: d */
    public static int[] m823d() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i10 = 1; i10 < 16; i10++) {
            if (i10 < 8) {
                iArr[i10] = m825f(255, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i10] = m825f(255, (i10 & 1) != 0 ? 127 : 0, (i10 & 2) != 0 ? 127 : 0, (i10 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: e */
    public static int[] m824e() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i10 = 0; i10 < 256; i10++) {
            if (i10 < 8) {
                iArr[i10] = m825f(63, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) == 0 ? 0 : 255);
            } else {
                int i11 = i10 & 136;
                if (i11 == 0) {
                    iArr[i10] = m825f(255, ((i10 & 1) != 0 ? 85 : 0) + ((i10 & 16) != 0 ? 170 : 0), ((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0), ((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i11 == 8) {
                    iArr[i10] = m825f(127, ((i10 & 1) != 0 ? 85 : 0) + ((i10 & 16) != 0 ? 170 : 0), ((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0), ((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i11 == 128) {
                    iArr[i10] = m825f(255, ((i10 & 1) != 0 ? 43 : 0) + 127 + ((i10 & 16) != 0 ? 85 : 0), ((i10 & 2) != 0 ? 43 : 0) + 127 + ((i10 & 32) != 0 ? 85 : 0), ((i10 & 4) == 0 ? 0 : 43) + 127 + ((i10 & 64) == 0 ? 0 : 85));
                } else if (i11 == 136) {
                    iArr[i10] = m825f(255, ((i10 & 1) != 0 ? 43 : 0) + ((i10 & 16) != 0 ? 85 : 0), ((i10 & 2) != 0 ? 43 : 0) + ((i10 & 32) != 0 ? 85 : 0), ((i10 & 4) == 0 ? 0 : 43) + ((i10 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: f */
    public static int m825f(int i10, int i11, int i12, int i13) {
        return (i10 << 24) | (i11 << 16) | (i12 << 8) | i13;
    }

    /* JADX INFO: renamed from: g */
    public static int m826g(C15679a0 c15679a0, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        int i12;
        int iM80405h;
        int iM80405h2;
        boolean z10 = false;
        while (true) {
            int iM80405h3 = c15679a0.m80405h(2);
            if (iM80405h3 != 0) {
                z10 = z10;
                i12 = 1;
            } else {
                if (c15679a0.m80404g()) {
                    iM80405h = c15679a0.m80405h(3) + 3;
                    iM80405h2 = c15679a0.m80405h(2);
                } else {
                    if (c15679a0.m80404g()) {
                        i12 = 1;
                    } else {
                        int iM80405h4 = c15679a0.m80405h(2);
                        if (iM80405h4 == 0) {
                            z10 = true;
                        } else if (iM80405h4 == 1) {
                            i12 = 2;
                        } else if (iM80405h4 == 2) {
                            iM80405h = c15679a0.m80405h(4) + 12;
                            iM80405h2 = c15679a0.m80405h(2);
                        } else if (iM80405h4 != 3) {
                            z10 = z10;
                        } else {
                            iM80405h = c15679a0.m80405h(8) + 29;
                            iM80405h2 = c15679a0.m80405h(2);
                        }
                        iM80405h3 = 0;
                        i12 = 0;
                    }
                    iM80405h3 = 0;
                }
                z10 = z10;
                i12 = iM80405h;
                iM80405h3 = iM80405h2;
            }
            if (i12 != 0 && paint != null) {
                if (bArr != null) {
                    iM80405h3 = bArr[iM80405h3];
                }
                paint.setColor(iArr[iM80405h3]);
                canvas.drawRect(i10, i11, i10 + i12, 1 + i11, paint);
            }
            i10 += i12;
            if (z10) {
                return i10;
            }
            z10 = z10;
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m827h(C15679a0 c15679a0, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        int i12;
        int iM80405h;
        int iM80405h2;
        boolean z10 = false;
        while (true) {
            int iM80405h3 = c15679a0.m80405h(4);
            if (iM80405h3 != 0) {
                z10 = z10;
                i12 = 1;
            } else if (c15679a0.m80404g()) {
                if (c15679a0.m80404g()) {
                    int iM80405h4 = c15679a0.m80405h(2);
                    if (iM80405h4 == 0) {
                        i12 = 1;
                        iM80405h3 = 0;
                    } else if (iM80405h4 == 1) {
                        iM80405h3 = 0;
                        i12 = 2;
                        z10 = z10;
                    } else if (iM80405h4 == 2) {
                        iM80405h = c15679a0.m80405h(4) + 9;
                        iM80405h2 = c15679a0.m80405h(4);
                    } else if (iM80405h4 != 3) {
                        z10 = z10;
                        iM80405h3 = 0;
                        i12 = 0;
                    } else {
                        iM80405h = c15679a0.m80405h(8) + 25;
                        iM80405h2 = c15679a0.m80405h(4);
                    }
                } else {
                    iM80405h = c15679a0.m80405h(2) + 4;
                    iM80405h2 = c15679a0.m80405h(4);
                }
                z10 = z10;
                i12 = iM80405h;
                iM80405h3 = iM80405h2;
            } else {
                int iM80405h5 = c15679a0.m80405h(3);
                if (iM80405h5 != 0) {
                    i12 = iM80405h5 + 2;
                    iM80405h3 = 0;
                } else {
                    z10 = true;
                    iM80405h3 = 0;
                    i12 = 0;
                }
            }
            if (i12 != 0 && paint != null) {
                if (bArr != null) {
                    iM80405h3 = bArr[iM80405h3];
                }
                paint.setColor(iArr[iM80405h3]);
                canvas.drawRect(i10, i11, i10 + i12, 1 + i11, paint);
            }
            i10 += i12;
            if (z10) {
                return i10;
            }
            z10 = z10;
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m828i(C15679a0 c15679a0, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        boolean z10;
        int iM80405h;
        boolean z11 = false;
        while (true) {
            int iM80405h2 = c15679a0.m80405h(8);
            if (iM80405h2 != 0) {
                z10 = z11;
                iM80405h = 1;
            } else if (c15679a0.m80404g()) {
                z10 = z11;
                iM80405h = c15679a0.m80405h(7);
                iM80405h2 = c15679a0.m80405h(8);
            } else {
                int iM80405h3 = c15679a0.m80405h(7);
                if (iM80405h3 != 0) {
                    z10 = z11;
                    iM80405h = iM80405h3;
                    iM80405h2 = 0;
                } else {
                    z10 = true;
                    iM80405h2 = 0;
                    iM80405h = 0;
                }
            }
            if (iM80405h != 0 && paint != null) {
                if (bArr != null) {
                    iM80405h2 = bArr[iM80405h2];
                }
                paint.setColor(iArr[iM80405h2]);
                canvas.drawRect(i10, i11, i10 + iM80405h, 1 + i11, paint);
            }
            i10 += iM80405h;
            if (z10) {
                return i10;
            }
            z11 = z10;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m829j(byte[] bArr, int[] iArr, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        int[] iArr2;
        Paint paint2;
        Canvas canvas2;
        byte[] bArr2;
        byte[] bArr3;
        C15679a0 c15679a0 = new C15679a0(bArr);
        byte[] bArrM821a = null;
        byte[] bArrM821a2 = null;
        int iM826g = i11;
        int i13 = i12;
        byte[] bArrM821a3 = null;
        while (c15679a0.m80399b() != 0) {
            int iM80405h = c15679a0.m80405h(8);
            if (iM80405h != 240) {
                switch (iM80405h) {
                    case 16:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        if (i10 != 3) {
                            if (i10 == 2) {
                                bArr3 = bArrM821a2 == null ? f698h : bArrM821a2;
                            } else {
                                bArr2 = null;
                            }
                            iM826g = m826g(c15679a0, iArr2, bArr2, iM826g, i13, paint2, canvas2);
                            c15679a0.m80400c();
                        } else {
                            bArr3 = bArrM821a3 == null ? f699i : bArrM821a3;
                        }
                        bArr2 = bArr3;
                        iM826g = m826g(c15679a0, iArr2, bArr2, iM826g, i13, paint2, canvas2);
                        c15679a0.m80400c();
                        break;
                    case 17:
                        iArr2 = iArr;
                        Paint paint3 = paint;
                        canvas2 = canvas;
                        paint2 = paint3;
                        iM826g = m827h(c15679a0, iArr2, i10 == 3 ? bArrM821a == null ? f700j : bArrM821a : null, iM826g, i13, paint2, canvas2);
                        c15679a0.m80400c();
                        break;
                    case 18:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        iM826g = m828i(c15679a0, iArr2, null, iM826g, i13, paint2, canvas2);
                        break;
                    default:
                        switch (iM80405h) {
                            case 32:
                                bArrM821a2 = m821a(4, 4, c15679a0);
                                break;
                            case 33:
                                bArrM821a3 = m821a(4, 8, c15679a0);
                                break;
                            case 34:
                                bArrM821a = m821a(16, 8, c15679a0);
                                break;
                        }
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        break;
                }
            } else {
                iArr2 = iArr;
                paint2 = paint;
                canvas2 = canvas;
                i13 += 2;
                iM826g = i11;
            }
            iArr = iArr2;
            paint = paint2;
            canvas = canvas2;
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m830k(c cVar, a aVar, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i10 == 3) {
            iArr = aVar.f711d;
        } else {
            iArr = i10 == 2 ? aVar.f710c : aVar.f709b;
        }
        int[] iArr2 = iArr;
        m829j(cVar.f720c, iArr2, i10, i11, i12, paint, canvas);
        m829j(cVar.f721d, iArr2, i10, i11, i12 + 1, paint, canvas);
    }

    /* JADX INFO: renamed from: l */
    public static a m831l(C15679a0 c15679a0, int i10) {
        int[] iArr;
        int iM80405h;
        int i11;
        int iM80405h2;
        int iM80405h3;
        int iM80405h4;
        int i12 = 8;
        int iM80405h5 = c15679a0.m80405h(8);
        c15679a0.m80415r(8);
        int i13 = 2;
        int i14 = i10 - 2;
        int[] iArrM822c = m822c();
        int[] iArrM823d = m823d();
        int[] iArrM824e = m824e();
        while (i14 > 0) {
            int iM80405h6 = c15679a0.m80405h(i12);
            int iM80405h7 = c15679a0.m80405h(i12);
            if ((iM80405h7 & 128) != 0) {
                iArr = iArrM822c;
            } else {
                iArr = (iM80405h7 & 64) != 0 ? iArrM823d : iArrM824e;
            }
            if ((iM80405h7 & 1) != 0) {
                iM80405h3 = c15679a0.m80405h(i12);
                iM80405h4 = c15679a0.m80405h(i12);
                iM80405h = c15679a0.m80405h(i12);
                iM80405h2 = c15679a0.m80405h(i12);
                i11 = i14 - 6;
            } else {
                int iM80405h8 = c15679a0.m80405h(6) << i13;
                int iM80405h9 = c15679a0.m80405h(4) << 4;
                iM80405h = c15679a0.m80405h(4) << 4;
                i11 = i14 - 4;
                iM80405h2 = c15679a0.m80405h(i13) << 6;
                iM80405h3 = iM80405h8;
                iM80405h4 = iM80405h9;
            }
            if (iM80405h3 == 0) {
                iM80405h2 = 255;
                iM80405h4 = 0;
                iM80405h = 0;
            }
            double d10 = iM80405h3;
            double d11 = iM80405h4 + ErrorCode.ERR_OUTPUT_EXCEPTION;
            double d12 = iM80405h + ErrorCode.ERR_OUTPUT_EXCEPTION;
            iArr[iM80405h6] = m825f((byte) (255 - (iM80405h2 & 255)), C15703m0.m80646p((int) (d10 + (1.402d * d11)), 0, 255), C15703m0.m80646p((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255), C15703m0.m80646p((int) (d10 + (d12 * 1.772d)), 0, 255));
            i14 = i11;
            iM80405h5 = iM80405h5;
            i12 = 8;
            i13 = 2;
        }
        return new a(iM80405h5, iArrM822c, iArrM823d, iArrM824e);
    }

    /* JADX INFO: renamed from: m */
    public static b m832m(C15679a0 c15679a0) {
        int i10;
        int i11;
        int i12;
        int iM80405h;
        c15679a0.m80415r(4);
        boolean zM80404g = c15679a0.m80404g();
        c15679a0.m80415r(3);
        int iM80405h2 = c15679a0.m80405h(16);
        int iM80405h3 = c15679a0.m80405h(16);
        if (zM80404g) {
            int iM80405h4 = c15679a0.m80405h(16);
            int iM80405h5 = c15679a0.m80405h(16);
            int iM80405h6 = c15679a0.m80405h(16);
            iM80405h = c15679a0.m80405h(16);
            i12 = iM80405h5;
            i11 = iM80405h6;
            i10 = iM80405h4;
        } else {
            i10 = 0;
            i11 = 0;
            i12 = iM80405h2;
            iM80405h = iM80405h3;
        }
        return new b(iM80405h2, iM80405h3, i10, i12, i11, iM80405h);
    }

    /* JADX INFO: renamed from: n */
    public static c m833n(C15679a0 c15679a0) {
        byte[] bArr;
        int iM80405h = c15679a0.m80405h(16);
        c15679a0.m80415r(4);
        int iM80405h2 = c15679a0.m80405h(2);
        boolean zM80404g = c15679a0.m80404g();
        c15679a0.m80415r(1);
        byte[] bArr2 = C15703m0.f83827f;
        if (iM80405h2 != 1) {
            if (iM80405h2 == 0) {
                int iM80405h3 = c15679a0.m80405h(16);
                int iM80405h4 = c15679a0.m80405h(16);
                if (iM80405h3 > 0) {
                    bArr2 = new byte[iM80405h3];
                    c15679a0.m80408k(bArr2, 0, iM80405h3);
                }
                if (iM80405h4 > 0) {
                    bArr = new byte[iM80405h4];
                    c15679a0.m80408k(bArr, 0, iM80405h4);
                }
            }
            return new c(iM80405h, zM80404g, bArr2, bArr);
        }
        c15679a0.m80415r(c15679a0.m80405h(8) * 16);
        bArr = bArr2;
        return new c(iM80405h, zM80404g, bArr2, bArr);
    }

    /* JADX INFO: renamed from: o */
    public static d m834o(C15679a0 c15679a0, int i10) {
        int iM80405h = c15679a0.m80405h(8);
        int iM80405h2 = c15679a0.m80405h(4);
        int iM80405h3 = c15679a0.m80405h(2);
        c15679a0.m80415r(2);
        int i11 = i10 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i11 > 0) {
            int iM80405h4 = c15679a0.m80405h(8);
            c15679a0.m80415r(8);
            i11 -= 6;
            sparseArray.put(iM80405h4, new e(c15679a0.m80405h(16), c15679a0.m80405h(16)));
        }
        return new d(iM80405h, iM80405h2, iM80405h3, sparseArray);
    }

    /* JADX INFO: renamed from: p */
    public static f m835p(C15679a0 c15679a0, int i10) {
        int i11;
        int iM80405h;
        int iM80405h2;
        char c10;
        int iM80405h3 = c15679a0.m80405h(8);
        int i12 = 4;
        c15679a0.m80415r(4);
        boolean zM80404g = c15679a0.m80404g();
        c15679a0.m80415r(3);
        int i13 = 16;
        int iM80405h4 = c15679a0.m80405h(16);
        int iM80405h5 = c15679a0.m80405h(16);
        int iM80405h6 = c15679a0.m80405h(3);
        int iM80405h7 = c15679a0.m80405h(3);
        int i14 = 2;
        c15679a0.m80415r(2);
        int iM80405h8 = c15679a0.m80405h(8);
        int iM80405h9 = c15679a0.m80405h(8);
        int iM80405h10 = c15679a0.m80405h(4);
        int iM80405h11 = c15679a0.m80405h(2);
        c15679a0.m80415r(2);
        int i15 = i10 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i15 > 0) {
            int iM80405h12 = c15679a0.m80405h(i13);
            int iM80405h13 = c15679a0.m80405h(i14);
            int iM80405h14 = c15679a0.m80405h(i14);
            int iM80405h15 = c15679a0.m80405h(12);
            c15679a0.m80415r(i12);
            int iM80405h16 = c15679a0.m80405h(12);
            int i16 = i15 - 6;
            if (iM80405h13 != 1) {
                i11 = 2;
                if (iM80405h13 != 2) {
                    iM80405h2 = 0;
                    iM80405h = 0;
                    i15 = i16;
                    c10 = '\b';
                }
                sparseArray.put(iM80405h12, new g(iM80405h13, iM80405h14, iM80405h15, iM80405h16, iM80405h2, iM80405h));
                i13 = 16;
                i14 = i11;
                i12 = 4;
            } else {
                i11 = 2;
            }
            c10 = '\b';
            i15 -= 8;
            iM80405h2 = c15679a0.m80405h(8);
            iM80405h = c15679a0.m80405h(8);
            sparseArray.put(iM80405h12, new g(iM80405h13, iM80405h14, iM80405h15, iM80405h16, iM80405h2, iM80405h));
            i13 = 16;
            i14 = i11;
            i12 = 4;
        }
        return new f(iM80405h3, zM80404g, iM80405h4, iM80405h5, iM80405h6, iM80405h7, iM80405h8, iM80405h9, iM80405h10, iM80405h11, sparseArray);
    }

    /* JADX INFO: renamed from: q */
    public static void m836q(C15679a0 c15679a0, h hVar) {
        f fVar;
        int iM80405h = c15679a0.m80405h(8);
        int iM80405h2 = c15679a0.m80405h(16);
        int iM80405h3 = c15679a0.m80405h(16);
        int iM80401d = c15679a0.m80401d() + iM80405h3;
        if (iM80405h3 * 8 > c15679a0.m80399b()) {
            C15710s.m80717i("DvbParser", "Data field length exceeds limit");
            c15679a0.m80415r(c15679a0.m80399b());
            return;
        }
        switch (iM80405h) {
            case 16:
                if (iM80405h2 == hVar.f745a) {
                    d dVar = hVar.f753i;
                    d dVarM834o = m834o(c15679a0, iM80405h3);
                    if (dVarM834o.f724c != 0) {
                        hVar.f753i = dVarM834o;
                        hVar.f747c.clear();
                        hVar.f748d.clear();
                        hVar.f749e.clear();
                    } else if (dVar != null && dVar.f723b != dVarM834o.f723b) {
                        hVar.f753i = dVarM834o;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.f753i;
                if (iM80405h2 == hVar.f745a && dVar2 != null) {
                    f fVarM835p = m835p(c15679a0, iM80405h3);
                    if (dVar2.f724c == 0 && (fVar = hVar.f747c.get(fVarM835p.f728a)) != null) {
                        fVarM835p.m839a(fVar);
                    }
                    hVar.f747c.put(fVarM835p.f728a, fVarM835p);
                }
                break;
            case 18:
                if (iM80405h2 == hVar.f745a) {
                    a aVarM831l = m831l(c15679a0, iM80405h3);
                    hVar.f748d.put(aVarM831l.f708a, aVarM831l);
                } else if (iM80405h2 == hVar.f746b) {
                    a aVarM831l2 = m831l(c15679a0, iM80405h3);
                    hVar.f750f.put(aVarM831l2.f708a, aVarM831l2);
                }
                break;
            case 19:
                if (iM80405h2 == hVar.f745a) {
                    c cVarM833n = m833n(c15679a0);
                    hVar.f749e.put(cVarM833n.f718a, cVarM833n);
                } else if (iM80405h2 == hVar.f746b) {
                    c cVarM833n2 = m833n(c15679a0);
                    hVar.f751g.put(cVarM833n2.f718a, cVarM833n2);
                }
                break;
            case 20:
                if (iM80405h2 == hVar.f745a) {
                    hVar.f752h = m832m(c15679a0);
                }
                break;
        }
        c15679a0.m80416s(iM80401d - c15679a0.m80401d());
    }

    /* JADX INFO: renamed from: b */
    public List<C20609b> m837b(byte[] bArr, int i10) {
        int i11;
        C15679a0 c15679a0 = new C15679a0(bArr, i10);
        while (c15679a0.m80399b() >= 48 && c15679a0.m80405h(8) == 15) {
            m836q(c15679a0, this.f706f);
        }
        h hVar = this.f706f;
        d dVar = hVar.f753i;
        if (dVar == null) {
            return Collections.EMPTY_LIST;
        }
        b bVar = hVar.f752h;
        if (bVar == null) {
            bVar = this.f704d;
        }
        Bitmap bitmap = this.f707g;
        if (bitmap == null || bVar.f712a + 1 != bitmap.getWidth() || bVar.f713b + 1 != this.f707g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar.f712a + 1, bVar.f713b + 1, Bitmap.Config.ARGB_8888);
            this.f707g = bitmapCreateBitmap;
            this.f703c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray = dVar.f725d;
        int i12 = 0;
        while (i12 < sparseArray.size()) {
            this.f703c.save();
            e eVarValueAt = sparseArray.valueAt(i12);
            f fVar = this.f706f.f747c.get(sparseArray.keyAt(i12));
            int i13 = eVarValueAt.f726a + bVar.f714c;
            int i14 = eVarValueAt.f727b + bVar.f716e;
            this.f703c.clipRect(i13, i14, Math.min(fVar.f730c + i13, bVar.f715d), Math.min(fVar.f731d + i14, bVar.f717f));
            a aVar = this.f706f.f748d.get(fVar.f734g);
            if (aVar == null && (aVar = this.f706f.f750f.get(fVar.f734g)) == null) {
                aVar = this.f705e;
            }
            a aVar2 = aVar;
            SparseArray<g> sparseArray2 = fVar.f738k;
            int i15 = 0;
            while (i15 < sparseArray2.size()) {
                int iKeyAt = sparseArray2.keyAt(i15);
                g gVarValueAt = sparseArray2.valueAt(i15);
                c cVar = this.f706f.f749e.get(iKeyAt);
                if (cVar == null) {
                    cVar = this.f706f.f751g.get(iKeyAt);
                }
                if (cVar != null) {
                    m830k(cVar, aVar2, fVar.f733f, gVarValueAt.f741c + i13, gVarValueAt.f742d + i14, cVar.f719b ? null : this.f701a, this.f703c);
                }
                i15++;
                sparseArray = sparseArray;
            }
            SparseArray<e> sparseArray3 = sparseArray;
            if (fVar.f729b) {
                int i16 = fVar.f733f;
                if (i16 == 3) {
                    i11 = aVar2.f711d[fVar.f735h];
                } else {
                    i11 = i16 == 2 ? aVar2.f710c[fVar.f736i] : aVar2.f709b[fVar.f737j];
                }
                this.f702b.setColor(i11);
                this.f703c.drawRect(i13, i14, fVar.f730c + i13, fVar.f731d + i14, this.f702b);
            }
            arrayList.add(new C20609b.b().m97165f(Bitmap.createBitmap(this.f707g, i13, i14, fVar.f730c, fVar.f731d)).m97170k(i13 / bVar.f712a).m97171l(0).m97167h(i14 / bVar.f713b, 0).m97168i(0).m97173n(fVar.f730c / bVar.f712a).m97166g(fVar.f731d / bVar.f713b).m97160a());
            this.f703c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f703c.restore();
            i12++;
            sparseArray = sparseArray3;
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: r */
    public void m838r() {
        this.f706f.m840a();
    }
}
