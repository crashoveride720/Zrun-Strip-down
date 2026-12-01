package p450l4;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.qix.library.command.CommandCode;
import java.util.ArrayList;
import java.util.List;
import kg.AbstractC15407z;
import p405j4.C14739e;
import p405j4.InterfaceC14753s;
import p618s2.C18339a;
import p631t2.C18613h0;
import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.InterfaceC18624n;

/* JADX INFO: renamed from: l4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C15631a implements InterfaceC14753s {

    /* JADX INFO: renamed from: h */
    public static final byte[] f83589h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i */
    public static final byte[] f83590i = {0, 119, CommandCode.COMMAND_CON_TRANSLATOR, -1};

    /* JADX INFO: renamed from: j */
    public static final byte[] f83591j = {0, 17, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_REQ_TEMP_TEST, 68, CommandCode.COMMAND_GET_SOS_MAX_COUNT, 102, 119, CommandCode.COMMAND_CON_TRANSLATOR, -103, CommandCode.COMMAND_TEST_GET_FLASH, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a */
    public final Paint f83592a;

    /* JADX INFO: renamed from: b */
    public final Paint f83593b;

    /* JADX INFO: renamed from: c */
    public final Canvas f83594c;

    /* JADX INFO: renamed from: d */
    public final b f83595d;

    /* JADX INFO: renamed from: e */
    public final a f83596e;

    /* JADX INFO: renamed from: f */
    public final h f83597f;

    /* JADX INFO: renamed from: g */
    public Bitmap f83598g;

    /* JADX INFO: renamed from: l4.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f83599a;

        /* JADX INFO: renamed from: b */
        public final int[] f83600b;

        /* JADX INFO: renamed from: c */
        public final int[] f83601c;

        /* JADX INFO: renamed from: d */
        public final int[] f83602d;

        public a(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f83599a = i10;
            this.f83600b = iArr;
            this.f83601c = iArr2;
            this.f83602d = iArr3;
        }
    }

    /* JADX INFO: renamed from: l4.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f83603a;

        /* JADX INFO: renamed from: b */
        public final int f83604b;

        /* JADX INFO: renamed from: c */
        public final int f83605c;

        /* JADX INFO: renamed from: d */
        public final int f83606d;

        /* JADX INFO: renamed from: e */
        public final int f83607e;

        /* JADX INFO: renamed from: f */
        public final int f83608f;

        public b(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f83603a = i10;
            this.f83604b = i11;
            this.f83605c = i12;
            this.f83606d = i13;
            this.f83607e = i14;
            this.f83608f = i15;
        }
    }

    /* JADX INFO: renamed from: l4.a$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f83609a;

        /* JADX INFO: renamed from: b */
        public final boolean f83610b;

        /* JADX INFO: renamed from: c */
        public final byte[] f83611c;

        /* JADX INFO: renamed from: d */
        public final byte[] f83612d;

        public c(int i10, boolean z10, byte[] bArr, byte[] bArr2) {
            this.f83609a = i10;
            this.f83610b = z10;
            this.f83611c = bArr;
            this.f83612d = bArr2;
        }
    }

    /* JADX INFO: renamed from: l4.a$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final int f83613a;

        /* JADX INFO: renamed from: b */
        public final int f83614b;

        /* JADX INFO: renamed from: c */
        public final int f83615c;

        /* JADX INFO: renamed from: d */
        public final SparseArray<e> f83616d;

        public d(int i10, int i11, int i12, SparseArray<e> sparseArray) {
            this.f83613a = i10;
            this.f83614b = i11;
            this.f83615c = i12;
            this.f83616d = sparseArray;
        }
    }

    /* JADX INFO: renamed from: l4.a$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final int f83617a;

        /* JADX INFO: renamed from: b */
        public final int f83618b;

        public e(int i10, int i11) {
            this.f83617a = i10;
            this.f83618b = i11;
        }
    }

    /* JADX INFO: renamed from: l4.a$f */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final int f83619a;

        /* JADX INFO: renamed from: b */
        public final boolean f83620b;

        /* JADX INFO: renamed from: c */
        public final int f83621c;

        /* JADX INFO: renamed from: d */
        public final int f83622d;

        /* JADX INFO: renamed from: e */
        public final int f83623e;

        /* JADX INFO: renamed from: f */
        public final int f83624f;

        /* JADX INFO: renamed from: g */
        public final int f83625g;

        /* JADX INFO: renamed from: h */
        public final int f83626h;

        /* JADX INFO: renamed from: i */
        public final int f83627i;

        /* JADX INFO: renamed from: j */
        public final int f83628j;

        /* JADX INFO: renamed from: k */
        public final SparseArray<g> f83629k;

        public f(int i10, boolean z10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, SparseArray<g> sparseArray) {
            this.f83619a = i10;
            this.f83620b = z10;
            this.f83621c = i11;
            this.f83622d = i12;
            this.f83623e = i13;
            this.f83624f = i14;
            this.f83625g = i15;
            this.f83626h = i16;
            this.f83627i = i17;
            this.f83628j = i18;
            this.f83629k = sparseArray;
        }

        /* JADX INFO: renamed from: a */
        public void m80244a(f fVar) {
            SparseArray<g> sparseArray = fVar.f83629k;
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                this.f83629k.put(sparseArray.keyAt(i10), sparseArray.valueAt(i10));
            }
        }
    }

    /* JADX INFO: renamed from: l4.a$g */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public final int f83630a;

        /* JADX INFO: renamed from: b */
        public final int f83631b;

        /* JADX INFO: renamed from: c */
        public final int f83632c;

        /* JADX INFO: renamed from: d */
        public final int f83633d;

        /* JADX INFO: renamed from: e */
        public final int f83634e;

        /* JADX INFO: renamed from: f */
        public final int f83635f;

        public g(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f83630a = i10;
            this.f83631b = i11;
            this.f83632c = i12;
            this.f83633d = i13;
            this.f83634e = i14;
            this.f83635f = i15;
        }
    }

    /* JADX INFO: renamed from: l4.a$h */
    public static final class h {

        /* JADX INFO: renamed from: a */
        public final int f83636a;

        /* JADX INFO: renamed from: b */
        public final int f83637b;

        /* JADX INFO: renamed from: c */
        public final SparseArray<f> f83638c = new SparseArray<>();

        /* JADX INFO: renamed from: d */
        public final SparseArray<a> f83639d = new SparseArray<>();

        /* JADX INFO: renamed from: e */
        public final SparseArray<c> f83640e = new SparseArray<>();

        /* JADX INFO: renamed from: f */
        public final SparseArray<a> f83641f = new SparseArray<>();

        /* JADX INFO: renamed from: g */
        public final SparseArray<c> f83642g = new SparseArray<>();

        /* JADX INFO: renamed from: h */
        public b f83643h;

        /* JADX INFO: renamed from: i */
        public d f83644i;

        public h(int i10, int i11) {
            this.f83636a = i10;
            this.f83637b = i11;
        }

        /* JADX INFO: renamed from: a */
        public void m80245a() {
            this.f83638c.clear();
            this.f83639d.clear();
            this.f83640e.clear();
            this.f83641f.clear();
            this.f83642g.clear();
            this.f83643h = null;
            this.f83644i = null;
        }
    }

    public C15631a(List<byte[]> list) {
        C18615i0 c18615i0 = new C18615i0(list.get(0));
        int iM90104T = c18615i0.m90104T();
        int iM90104T2 = c18615i0.m90104T();
        Paint paint = new Paint();
        this.f83592a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f83593b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f83594c = new Canvas();
        this.f83595d = new b(719, 575, 0, 719, 0, 575);
        this.f83596e = new a(0, m80228e(), m80229f(), m80230g());
        this.f83597f = new h(iM90104T, iM90104T2);
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m80227d(int i10, int i11, C18613h0 c18613h0) {
        byte[] bArr = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr[i12] = (byte) c18613h0.m90065h(i11);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: e */
    public static int[] m80228e() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    /* JADX INFO: renamed from: f */
    public static int[] m80229f() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i10 = 1; i10 < 16; i10++) {
            if (i10 < 8) {
                iArr[i10] = m80231h(255, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i10] = m80231h(255, (i10 & 1) != 0 ? 127 : 0, (i10 & 2) != 0 ? 127 : 0, (i10 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: g */
    public static int[] m80230g() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i10 = 0; i10 < 256; i10++) {
            if (i10 < 8) {
                iArr[i10] = m80231h(63, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) == 0 ? 0 : 255);
            } else {
                int i11 = i10 & 136;
                if (i11 == 0) {
                    iArr[i10] = m80231h(255, ((i10 & 1) != 0 ? 85 : 0) + ((i10 & 16) != 0 ? 170 : 0), ((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0), ((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i11 == 8) {
                    iArr[i10] = m80231h(127, ((i10 & 1) != 0 ? 85 : 0) + ((i10 & 16) != 0 ? 170 : 0), ((i10 & 2) != 0 ? 85 : 0) + ((i10 & 32) != 0 ? 170 : 0), ((i10 & 4) == 0 ? 0 : 85) + ((i10 & 64) == 0 ? 0 : 170));
                } else if (i11 == 128) {
                    iArr[i10] = m80231h(255, ((i10 & 1) != 0 ? 43 : 0) + 127 + ((i10 & 16) != 0 ? 85 : 0), ((i10 & 2) != 0 ? 43 : 0) + 127 + ((i10 & 32) != 0 ? 85 : 0), ((i10 & 4) == 0 ? 0 : 43) + 127 + ((i10 & 64) == 0 ? 0 : 85));
                } else if (i11 == 136) {
                    iArr[i10] = m80231h(255, ((i10 & 1) != 0 ? 43 : 0) + ((i10 & 16) != 0 ? 85 : 0), ((i10 & 2) != 0 ? 43 : 0) + ((i10 & 32) != 0 ? 85 : 0), ((i10 & 4) == 0 ? 0 : 43) + ((i10 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: h */
    public static int m80231h(int i10, int i11, int i12, int i13) {
        return (i10 << 24) | (i11 << 16) | (i12 << 8) | i13;
    }

    /* JADX INFO: renamed from: i */
    public static int m80232i(C18613h0 c18613h0, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        int i12;
        int iM90065h;
        int iM90065h2;
        boolean z10 = false;
        while (true) {
            int iM90065h3 = c18613h0.m90065h(2);
            if (iM90065h3 != 0) {
                z10 = z10;
                i12 = 1;
            } else {
                if (c18613h0.m90064g()) {
                    iM90065h = c18613h0.m90065h(3) + 3;
                    iM90065h2 = c18613h0.m90065h(2);
                } else {
                    if (c18613h0.m90064g()) {
                        i12 = 1;
                    } else {
                        int iM90065h4 = c18613h0.m90065h(2);
                        if (iM90065h4 == 0) {
                            z10 = true;
                        } else if (iM90065h4 == 1) {
                            i12 = 2;
                        } else if (iM90065h4 == 2) {
                            iM90065h = c18613h0.m90065h(4) + 12;
                            iM90065h2 = c18613h0.m90065h(2);
                        } else if (iM90065h4 != 3) {
                            z10 = z10;
                        } else {
                            iM90065h = c18613h0.m90065h(8) + 29;
                            iM90065h2 = c18613h0.m90065h(2);
                        }
                        iM90065h3 = 0;
                        i12 = 0;
                    }
                    iM90065h3 = 0;
                }
                z10 = z10;
                i12 = iM90065h;
                iM90065h3 = iM90065h2;
            }
            if (i12 != 0 && paint != null) {
                if (bArr != null) {
                    iM90065h3 = bArr[iM90065h3];
                }
                paint.setColor(iArr[iM90065h3]);
                canvas.drawRect(i10, i11, i10 + i12, 1 + i11, paint);
            }
            i10 += i12;
            if (z10) {
                return i10;
            }
            z10 = z10;
        }
    }

    /* JADX INFO: renamed from: j */
    public static int m80233j(C18613h0 c18613h0, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        int i12;
        int iM90065h;
        int iM90065h2;
        boolean z10 = false;
        while (true) {
            int iM90065h3 = c18613h0.m90065h(4);
            if (iM90065h3 != 0) {
                z10 = z10;
                i12 = 1;
            } else if (c18613h0.m90064g()) {
                if (c18613h0.m90064g()) {
                    int iM90065h4 = c18613h0.m90065h(2);
                    if (iM90065h4 == 0) {
                        i12 = 1;
                        iM90065h3 = 0;
                    } else if (iM90065h4 == 1) {
                        iM90065h3 = 0;
                        i12 = 2;
                        z10 = z10;
                    } else if (iM90065h4 == 2) {
                        iM90065h = c18613h0.m90065h(4) + 9;
                        iM90065h2 = c18613h0.m90065h(4);
                    } else if (iM90065h4 != 3) {
                        z10 = z10;
                        iM90065h3 = 0;
                        i12 = 0;
                    } else {
                        iM90065h = c18613h0.m90065h(8) + 25;
                        iM90065h2 = c18613h0.m90065h(4);
                    }
                } else {
                    iM90065h = c18613h0.m90065h(2) + 4;
                    iM90065h2 = c18613h0.m90065h(4);
                }
                z10 = z10;
                i12 = iM90065h;
                iM90065h3 = iM90065h2;
            } else {
                int iM90065h5 = c18613h0.m90065h(3);
                if (iM90065h5 != 0) {
                    i12 = iM90065h5 + 2;
                    iM90065h3 = 0;
                } else {
                    z10 = true;
                    iM90065h3 = 0;
                    i12 = 0;
                }
            }
            if (i12 != 0 && paint != null) {
                if (bArr != null) {
                    iM90065h3 = bArr[iM90065h3];
                }
                paint.setColor(iArr[iM90065h3]);
                canvas.drawRect(i10, i11, i10 + i12, 1 + i11, paint);
            }
            i10 += i12;
            if (z10) {
                return i10;
            }
            z10 = z10;
        }
    }

    /* JADX INFO: renamed from: k */
    public static int m80234k(C18613h0 c18613h0, int[] iArr, byte[] bArr, int i10, int i11, Paint paint, Canvas canvas) {
        boolean z10;
        int iM90065h;
        boolean z11 = false;
        while (true) {
            int iM90065h2 = c18613h0.m90065h(8);
            if (iM90065h2 != 0) {
                z10 = z11;
                iM90065h = 1;
            } else if (c18613h0.m90064g()) {
                z10 = z11;
                iM90065h = c18613h0.m90065h(7);
                iM90065h2 = c18613h0.m90065h(8);
            } else {
                int iM90065h3 = c18613h0.m90065h(7);
                if (iM90065h3 != 0) {
                    z10 = z11;
                    iM90065h = iM90065h3;
                    iM90065h2 = 0;
                } else {
                    z10 = true;
                    iM90065h2 = 0;
                    iM90065h = 0;
                }
            }
            if (iM90065h != 0 && paint != null) {
                if (bArr != null) {
                    iM90065h2 = bArr[iM90065h2];
                }
                paint.setColor(iArr[iM90065h2]);
                canvas.drawRect(i10, i11, i10 + iM90065h, 1 + i11, paint);
            }
            i10 += iM90065h;
            if (z10) {
                return i10;
            }
            z11 = z10;
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m80235l(byte[] bArr, int[] iArr, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        int[] iArr2;
        Paint paint2;
        Canvas canvas2;
        byte[] bArr2;
        byte[] bArr3;
        C18613h0 c18613h0 = new C18613h0(bArr);
        byte[] bArrM80227d = null;
        byte[] bArrM80227d2 = null;
        int iM80232i = i11;
        int i13 = i12;
        byte[] bArrM80227d3 = null;
        while (c18613h0.m90059b() != 0) {
            int iM90065h = c18613h0.m90065h(8);
            if (iM90065h != 240) {
                switch (iM90065h) {
                    case 16:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        if (i10 != 3) {
                            if (i10 == 2) {
                                bArr3 = bArrM80227d2 == null ? f83589h : bArrM80227d2;
                            } else {
                                bArr2 = null;
                            }
                            iM80232i = m80232i(c18613h0, iArr2, bArr2, iM80232i, i13, paint2, canvas2);
                            c18613h0.m90060c();
                        } else {
                            bArr3 = bArrM80227d3 == null ? f83590i : bArrM80227d3;
                        }
                        bArr2 = bArr3;
                        iM80232i = m80232i(c18613h0, iArr2, bArr2, iM80232i, i13, paint2, canvas2);
                        c18613h0.m90060c();
                        break;
                    case 17:
                        iArr2 = iArr;
                        Paint paint3 = paint;
                        canvas2 = canvas;
                        paint2 = paint3;
                        iM80232i = m80233j(c18613h0, iArr2, i10 == 3 ? bArrM80227d == null ? f83591j : bArrM80227d : null, iM80232i, i13, paint2, canvas2);
                        c18613h0.m90060c();
                        break;
                    case 18:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        iM80232i = m80234k(c18613h0, iArr2, null, iM80232i, i13, paint2, canvas2);
                        break;
                    default:
                        switch (iM90065h) {
                            case 32:
                                bArrM80227d2 = m80227d(4, 4, c18613h0);
                                break;
                            case 33:
                                bArrM80227d3 = m80227d(4, 8, c18613h0);
                                break;
                            case 34:
                                bArrM80227d = m80227d(16, 8, c18613h0);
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
                iM80232i = i11;
            }
            iArr = iArr2;
            paint = paint2;
            canvas = canvas2;
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m80236m(c cVar, a aVar, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i10 == 3) {
            iArr = aVar.f83602d;
        } else {
            iArr = i10 == 2 ? aVar.f83601c : aVar.f83600b;
        }
        int[] iArr2 = iArr;
        m80235l(cVar.f83611c, iArr2, i10, i11, i12, paint, canvas);
        m80235l(cVar.f83612d, iArr2, i10, i11, i12 + 1, paint, canvas);
    }

    /* JADX INFO: renamed from: o */
    public static a m80237o(C18613h0 c18613h0, int i10) {
        int[] iArr;
        int iM90065h;
        int i11;
        int iM90065h2;
        int iM90065h3;
        int iM90065h4;
        int i12 = 8;
        int iM90065h5 = c18613h0.m90065h(8);
        c18613h0.m90075r(8);
        int i13 = 2;
        int i14 = i10 - 2;
        int[] iArrM80228e = m80228e();
        int[] iArrM80229f = m80229f();
        int[] iArrM80230g = m80230g();
        while (i14 > 0) {
            int iM90065h6 = c18613h0.m90065h(i12);
            int iM90065h7 = c18613h0.m90065h(i12);
            if ((iM90065h7 & 128) != 0) {
                iArr = iArrM80228e;
            } else {
                iArr = (iM90065h7 & 64) != 0 ? iArrM80229f : iArrM80230g;
            }
            if ((iM90065h7 & 1) != 0) {
                iM90065h3 = c18613h0.m90065h(i12);
                iM90065h4 = c18613h0.m90065h(i12);
                iM90065h = c18613h0.m90065h(i12);
                iM90065h2 = c18613h0.m90065h(i12);
                i11 = i14 - 6;
            } else {
                int iM90065h8 = c18613h0.m90065h(6) << i13;
                int iM90065h9 = c18613h0.m90065h(4) << 4;
                iM90065h = c18613h0.m90065h(4) << 4;
                i11 = i14 - 4;
                iM90065h2 = c18613h0.m90065h(i13) << 6;
                iM90065h3 = iM90065h8;
                iM90065h4 = iM90065h9;
            }
            if (iM90065h3 == 0) {
                iM90065h2 = 255;
                iM90065h4 = 0;
                iM90065h = 0;
            }
            double d10 = iM90065h3;
            double d11 = iM90065h4 + ErrorCode.ERR_OUTPUT_EXCEPTION;
            double d12 = iM90065h + ErrorCode.ERR_OUTPUT_EXCEPTION;
            iArr[iM90065h6] = m80231h((byte) (255 - (iM90065h2 & 255)), C18643w0.m90436n((int) (d10 + (1.402d * d11)), 0, 255), C18643w0.m90436n((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255), C18643w0.m90436n((int) (d10 + (d12 * 1.772d)), 0, 255));
            i14 = i11;
            iM90065h5 = iM90065h5;
            i12 = 8;
            i13 = 2;
        }
        return new a(iM90065h5, iArrM80228e, iArrM80229f, iArrM80230g);
    }

    /* JADX INFO: renamed from: p */
    public static b m80238p(C18613h0 c18613h0) {
        int i10;
        int i11;
        int i12;
        int iM90065h;
        c18613h0.m90075r(4);
        boolean zM90064g = c18613h0.m90064g();
        c18613h0.m90075r(3);
        int iM90065h2 = c18613h0.m90065h(16);
        int iM90065h3 = c18613h0.m90065h(16);
        if (zM90064g) {
            int iM90065h4 = c18613h0.m90065h(16);
            int iM90065h5 = c18613h0.m90065h(16);
            int iM90065h6 = c18613h0.m90065h(16);
            iM90065h = c18613h0.m90065h(16);
            i12 = iM90065h5;
            i11 = iM90065h6;
            i10 = iM90065h4;
        } else {
            i10 = 0;
            i11 = 0;
            i12 = iM90065h2;
            iM90065h = iM90065h3;
        }
        return new b(iM90065h2, iM90065h3, i10, i12, i11, iM90065h);
    }

    /* JADX INFO: renamed from: q */
    public static c m80239q(C18613h0 c18613h0) {
        byte[] bArr;
        int iM90065h = c18613h0.m90065h(16);
        c18613h0.m90075r(4);
        int iM90065h2 = c18613h0.m90065h(2);
        boolean zM90064g = c18613h0.m90064g();
        c18613h0.m90075r(1);
        byte[] bArr2 = C18643w0.f94552f;
        if (iM90065h2 != 1) {
            if (iM90065h2 == 0) {
                int iM90065h3 = c18613h0.m90065h(16);
                int iM90065h4 = c18613h0.m90065h(16);
                if (iM90065h3 > 0) {
                    bArr2 = new byte[iM90065h3];
                    c18613h0.m90068k(bArr2, 0, iM90065h3);
                }
                if (iM90065h4 > 0) {
                    bArr = new byte[iM90065h4];
                    c18613h0.m90068k(bArr, 0, iM90065h4);
                }
            }
            return new c(iM90065h, zM90064g, bArr2, bArr);
        }
        c18613h0.m90075r(c18613h0.m90065h(8) * 16);
        bArr = bArr2;
        return new c(iM90065h, zM90064g, bArr2, bArr);
    }

    /* JADX INFO: renamed from: r */
    public static d m80240r(C18613h0 c18613h0, int i10) {
        int iM90065h = c18613h0.m90065h(8);
        int iM90065h2 = c18613h0.m90065h(4);
        int iM90065h3 = c18613h0.m90065h(2);
        c18613h0.m90075r(2);
        int i11 = i10 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i11 > 0) {
            int iM90065h4 = c18613h0.m90065h(8);
            c18613h0.m90075r(8);
            i11 -= 6;
            sparseArray.put(iM90065h4, new e(c18613h0.m90065h(16), c18613h0.m90065h(16)));
        }
        return new d(iM90065h, iM90065h2, iM90065h3, sparseArray);
    }

    /* JADX INFO: renamed from: s */
    public static f m80241s(C18613h0 c18613h0, int i10) {
        int i11;
        int iM90065h;
        int iM90065h2;
        char c10;
        int iM90065h3 = c18613h0.m90065h(8);
        int i12 = 4;
        c18613h0.m90075r(4);
        boolean zM90064g = c18613h0.m90064g();
        c18613h0.m90075r(3);
        int i13 = 16;
        int iM90065h4 = c18613h0.m90065h(16);
        int iM90065h5 = c18613h0.m90065h(16);
        int iM90065h6 = c18613h0.m90065h(3);
        int iM90065h7 = c18613h0.m90065h(3);
        int i14 = 2;
        c18613h0.m90075r(2);
        int iM90065h8 = c18613h0.m90065h(8);
        int iM90065h9 = c18613h0.m90065h(8);
        int iM90065h10 = c18613h0.m90065h(4);
        int iM90065h11 = c18613h0.m90065h(2);
        c18613h0.m90075r(2);
        int i15 = i10 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i15 > 0) {
            int iM90065h12 = c18613h0.m90065h(i13);
            int iM90065h13 = c18613h0.m90065h(i14);
            int iM90065h14 = c18613h0.m90065h(i14);
            int iM90065h15 = c18613h0.m90065h(12);
            c18613h0.m90075r(i12);
            int iM90065h16 = c18613h0.m90065h(12);
            int i16 = i15 - 6;
            if (iM90065h13 != 1) {
                i11 = 2;
                if (iM90065h13 != 2) {
                    iM90065h2 = 0;
                    iM90065h = 0;
                    i15 = i16;
                    c10 = '\b';
                }
                sparseArray.put(iM90065h12, new g(iM90065h13, iM90065h14, iM90065h15, iM90065h16, iM90065h2, iM90065h));
                i13 = 16;
                i14 = i11;
                i12 = 4;
            } else {
                i11 = 2;
            }
            c10 = '\b';
            i15 -= 8;
            iM90065h2 = c18613h0.m90065h(8);
            iM90065h = c18613h0.m90065h(8);
            sparseArray.put(iM90065h12, new g(iM90065h13, iM90065h14, iM90065h15, iM90065h16, iM90065h2, iM90065h));
            i13 = 16;
            i14 = i11;
            i12 = 4;
        }
        return new f(iM90065h3, zM90064g, iM90065h4, iM90065h5, iM90065h6, iM90065h7, iM90065h8, iM90065h9, iM90065h10, iM90065h11, sparseArray);
    }

    /* JADX INFO: renamed from: t */
    public static void m80242t(C18613h0 c18613h0, h hVar) {
        f fVar;
        int iM90065h = c18613h0.m90065h(8);
        int iM90065h2 = c18613h0.m90065h(16);
        int iM90065h3 = c18613h0.m90065h(16);
        int iM90061d = c18613h0.m90061d() + iM90065h3;
        if (iM90065h3 * 8 > c18613h0.m90059b()) {
            C18642w.m90344i("DvbParser", "Data field length exceeds limit");
            c18613h0.m90075r(c18613h0.m90059b());
            return;
        }
        switch (iM90065h) {
            case 16:
                if (iM90065h2 == hVar.f83636a) {
                    d dVar = hVar.f83644i;
                    d dVarM80240r = m80240r(c18613h0, iM90065h3);
                    if (dVarM80240r.f83615c != 0) {
                        hVar.f83644i = dVarM80240r;
                        hVar.f83638c.clear();
                        hVar.f83639d.clear();
                        hVar.f83640e.clear();
                    } else if (dVar != null && dVar.f83614b != dVarM80240r.f83614b) {
                        hVar.f83644i = dVarM80240r;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.f83644i;
                if (iM90065h2 == hVar.f83636a && dVar2 != null) {
                    f fVarM80241s = m80241s(c18613h0, iM90065h3);
                    if (dVar2.f83615c == 0 && (fVar = hVar.f83638c.get(fVarM80241s.f83619a)) != null) {
                        fVarM80241s.m80244a(fVar);
                    }
                    hVar.f83638c.put(fVarM80241s.f83619a, fVarM80241s);
                }
                break;
            case 18:
                if (iM90065h2 == hVar.f83636a) {
                    a aVarM80237o = m80237o(c18613h0, iM90065h3);
                    hVar.f83639d.put(aVarM80237o.f83599a, aVarM80237o);
                } else if (iM90065h2 == hVar.f83637b) {
                    a aVarM80237o2 = m80237o(c18613h0, iM90065h3);
                    hVar.f83641f.put(aVarM80237o2.f83599a, aVarM80237o2);
                }
                break;
            case 19:
                if (iM90065h2 == hVar.f83636a) {
                    c cVarM80239q = m80239q(c18613h0);
                    hVar.f83640e.put(cVarM80239q.f83609a, cVarM80239q);
                } else if (iM90065h2 == hVar.f83637b) {
                    c cVarM80239q2 = m80239q(c18613h0);
                    hVar.f83642g.put(cVarM80239q2.f83609a, cVarM80239q2);
                }
                break;
            case 20:
                if (iM90065h2 == hVar.f83636a) {
                    hVar.f83643h = m80238p(c18613h0);
                }
                break;
        }
        c18613h0.m90076s(iM90061d - c18613h0.m90061d());
    }

    @Override // p405j4.InterfaceC14753s
    /* JADX INFO: renamed from: a */
    public void mo76491a(byte[] bArr, int i10, int i11, InterfaceC14753s.b bVar, InterfaceC18624n<C14739e> interfaceC18624n) {
        C18613h0 c18613h0 = new C18613h0(bArr, i11 + i10);
        c18613h0.m90073p(i10);
        interfaceC18624n.accept(m80243n(c18613h0));
    }

    @Override // p405j4.InterfaceC14753s
    /* JADX INFO: renamed from: c */
    public int mo76493c() {
        return 2;
    }

    /* JADX INFO: renamed from: n */
    public final C14739e m80243n(C18613h0 c18613h0) {
        int i10;
        while (c18613h0.m90059b() >= 48 && c18613h0.m90065h(8) == 15) {
            m80242t(c18613h0, this.f83597f);
        }
        h hVar = this.f83597f;
        d dVar = hVar.f83644i;
        if (dVar == null) {
            return new C14739e(AbstractC15407z.m79719C(), -9223372036854775807L, -9223372036854775807L);
        }
        b bVar = hVar.f83643h;
        if (bVar == null) {
            bVar = this.f83595d;
        }
        Bitmap bitmap = this.f83598g;
        if (bitmap == null || bVar.f83603a + 1 != bitmap.getWidth() || bVar.f83604b + 1 != this.f83598g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar.f83603a + 1, bVar.f83604b + 1, Bitmap.Config.ARGB_8888);
            this.f83598g = bitmapCreateBitmap;
            this.f83594c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray = dVar.f83616d;
        int i11 = 0;
        while (i11 < sparseArray.size()) {
            this.f83594c.save();
            e eVarValueAt = sparseArray.valueAt(i11);
            f fVar = this.f83597f.f83638c.get(sparseArray.keyAt(i11));
            int i12 = eVarValueAt.f83617a + bVar.f83605c;
            int i13 = eVarValueAt.f83618b + bVar.f83607e;
            this.f83594c.clipRect(i12, i13, Math.min(fVar.f83621c + i12, bVar.f83606d), Math.min(fVar.f83622d + i13, bVar.f83608f));
            a aVar = this.f83597f.f83639d.get(fVar.f83625g);
            if (aVar == null && (aVar = this.f83597f.f83641f.get(fVar.f83625g)) == null) {
                aVar = this.f83596e;
            }
            a aVar2 = aVar;
            SparseArray<g> sparseArray2 = fVar.f83629k;
            int i14 = 0;
            while (i14 < sparseArray2.size()) {
                int iKeyAt = sparseArray2.keyAt(i14);
                g gVarValueAt = sparseArray2.valueAt(i14);
                c cVar = this.f83597f.f83640e.get(iKeyAt);
                if (cVar == null) {
                    cVar = this.f83597f.f83642g.get(iKeyAt);
                }
                if (cVar != null) {
                    m80236m(cVar, aVar2, fVar.f83624f, gVarValueAt.f83632c + i12, gVarValueAt.f83633d + i13, cVar.f83610b ? null : this.f83592a, this.f83594c);
                }
                i14++;
                sparseArray = sparseArray;
            }
            SparseArray<e> sparseArray3 = sparseArray;
            if (fVar.f83620b) {
                int i15 = fVar.f83624f;
                if (i15 == 3) {
                    i10 = aVar2.f83602d[fVar.f83626h];
                } else {
                    i10 = i15 == 2 ? aVar2.f83601c[fVar.f83627i] : aVar2.f83600b[fVar.f83628j];
                }
                this.f83593b.setColor(i10);
                this.f83594c.drawRect(i12, i13, fVar.f83621c + i12, fVar.f83622d + i13, this.f83593b);
            }
            arrayList.add(new C18339a.b().m89010f(Bitmap.createBitmap(this.f83598g, i12, i13, fVar.f83621c, fVar.f83622d)).m89015k(i12 / bVar.f83603a).m89016l(0).m89012h(i13 / bVar.f83604b, 0).m89013i(0).m89018n(fVar.f83621c / bVar.f83603a).m89011g(fVar.f83622d / bVar.f83604b).m89005a());
            this.f83594c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f83594c.restore();
            i11++;
            sparseArray = sparseArray3;
        }
        return new C14739e(arrayList, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // p405j4.InterfaceC14753s
    public void reset() {
        this.f83597f.m80245a();
    }
}
