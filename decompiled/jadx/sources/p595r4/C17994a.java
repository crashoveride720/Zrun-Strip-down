package p595r4;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.zip.Inflater;
import kg.AbstractC15407z;
import p405j4.C14739e;
import p405j4.InterfaceC14753s;
import p618s2.C18339a;
import p631t2.C18613h0;
import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.InterfaceC18624n;

/* JADX INFO: renamed from: r4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C17994a implements InterfaceC14753s {

    /* JADX INFO: renamed from: a */
    public final C18615i0 f92358a = new C18615i0();

    /* JADX INFO: renamed from: b */
    public final C18615i0 f92359b = new C18615i0();

    /* JADX INFO: renamed from: c */
    public final b f92360c;

    /* JADX INFO: renamed from: d */
    public Inflater f92361d;

    /* JADX INFO: renamed from: r4.a$b */
    public static final class b {

        /* JADX INFO: renamed from: b */
        public boolean f92363b;

        /* JADX INFO: renamed from: c */
        public boolean f92364c;

        /* JADX INFO: renamed from: d */
        public int[] f92365d;

        /* JADX INFO: renamed from: e */
        public int f92366e;

        /* JADX INFO: renamed from: f */
        public int f92367f;

        /* JADX INFO: renamed from: g */
        public Rect f92368g;

        /* JADX INFO: renamed from: a */
        public final int[] f92362a = new int[4];

        /* JADX INFO: renamed from: h */
        public int f92369h = -1;

        /* JADX INFO: renamed from: i */
        public int f92370i = -1;

        /* JADX INFO: renamed from: r4.a$b$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public int f92371a;

            /* JADX INFO: renamed from: b */
            public int f92372b;

            public a() {
            }
        }

        /* JADX INFO: renamed from: b */
        public static int m87737b(int[] iArr, int i10) {
            return (i10 < 0 || i10 >= iArr.length) ? iArr[0] : iArr[i10];
        }

        /* JADX INFO: renamed from: c */
        public static int m87738c(String str) {
            try {
                return Integer.parseInt(str, 16);
            } catch (RuntimeException unused) {
                return 0;
            }
        }

        /* JADX INFO: renamed from: k */
        public static void m87739k(C18613h0 c18613h0, int i10, a aVar) {
            int iM90065h = 0;
            for (int i11 = 1; iM90065h < i11 && i11 <= 64; i11 <<= 2) {
                if (c18613h0.m90059b() < 4) {
                    aVar.f92371a = -1;
                    aVar.f92372b = 0;
                    return;
                }
                iM90065h = (iM90065h << 4) | c18613h0.m90065h(4);
            }
            aVar.f92371a = iM90065h & 3;
            if (iM90065h >= 4) {
                i10 = iM90065h >> 2;
            }
            aVar.f92372b = i10;
        }

        /* JADX INFO: renamed from: n */
        public static int m87740n(int i10, int i11) {
            return (i10 & 16777215) | ((i11 * 17) << 24);
        }

        /* JADX INFO: renamed from: a */
        public C18339a m87741a(C18615i0 c18615i0) {
            Rect rect;
            if (this.f92365d == null || !this.f92363b || !this.f92364c || (rect = this.f92368g) == null || this.f92369h == -1 || this.f92370i == -1 || rect.width() < 2 || this.f92368g.height() < 2) {
                return null;
            }
            Rect rect2 = this.f92368g;
            int[] iArr = new int[rect2.width() * rect2.height()];
            C18613h0 c18613h0 = new C18613h0();
            c18615i0.m90112a0(this.f92369h);
            c18613h0.m90070m(c18615i0);
            m87748j(c18613h0, true, rect2, iArr);
            c18615i0.m90112a0(this.f92370i);
            c18613h0.m90070m(c18615i0);
            m87748j(c18613h0, false, rect2, iArr);
            return new C18339a.b().m89010f(Bitmap.createBitmap(iArr, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888)).m89015k(rect2.left / this.f92366e).m89016l(0).m89012h(rect2.top / this.f92367f, 0).m89013i(0).m89018n(rect2.width() / this.f92366e).m89011g(rect2.height() / this.f92367f).m89005a();
        }

        /* JADX INFO: renamed from: d */
        public final void m87742d(int[] iArr, C18615i0 c18615i0, int i10) {
            while (c18615i0.m90120g() < i10 && c18615i0.m90111a() > 0) {
                switch (c18615i0.m90096L()) {
                    case 0:
                    case 1:
                    case 2:
                        break;
                    case 3:
                        if (!m87745g(iArr, c18615i0)) {
                            return;
                        }
                        break;
                    case 4:
                        if (!m87743e(c18615i0)) {
                            return;
                        }
                        break;
                    case 5:
                        if (!m87744f(c18615i0)) {
                            return;
                        }
                        break;
                    case 6:
                        if (!m87746h(c18615i0)) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final boolean m87743e(C18615i0 c18615i0) {
            if (c18615i0.m90111a() < 2 || !this.f92364c) {
                return false;
            }
            int iM90096L = c18615i0.m90096L();
            int iM90096L2 = c18615i0.m90096L();
            int[] iArr = this.f92362a;
            iArr[3] = m87740n(iArr[3], iM90096L >> 4);
            int[] iArr2 = this.f92362a;
            iArr2[2] = m87740n(iArr2[2], iM90096L & 15);
            int[] iArr3 = this.f92362a;
            iArr3[1] = m87740n(iArr3[1], iM90096L2 >> 4);
            int[] iArr4 = this.f92362a;
            iArr4[0] = m87740n(iArr4[0], iM90096L2 & 15);
            return true;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m87744f(C18615i0 c18615i0) {
            if (c18615i0.m90111a() < 6) {
                return false;
            }
            int iM90096L = c18615i0.m90096L();
            int iM90096L2 = c18615i0.m90096L();
            int i10 = (iM90096L << 4) | (iM90096L2 >> 4);
            int iM90096L3 = ((iM90096L2 & 15) << 8) | c18615i0.m90096L();
            int iM90096L4 = c18615i0.m90096L();
            int iM90096L5 = c18615i0.m90096L();
            this.f92368g = new Rect(i10, (iM90096L4 << 4) | (iM90096L5 >> 4), iM90096L3 + 1, (c18615i0.m90096L() | ((iM90096L5 & 15) << 8)) + 1);
            return true;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m87745g(int[] iArr, C18615i0 c18615i0) {
            if (c18615i0.m90111a() < 2) {
                return false;
            }
            int iM90096L = c18615i0.m90096L();
            int iM90096L2 = c18615i0.m90096L();
            this.f92362a[3] = m87737b(iArr, iM90096L >> 4);
            this.f92362a[2] = m87737b(iArr, iM90096L & 15);
            this.f92362a[1] = m87737b(iArr, iM90096L2 >> 4);
            this.f92362a[0] = m87737b(iArr, iM90096L2 & 15);
            this.f92364c = true;
            return true;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m87746h(C18615i0 c18615i0) {
            if (c18615i0.m90111a() < 4) {
                return false;
            }
            this.f92369h = c18615i0.m90104T();
            this.f92370i = c18615i0.m90104T();
            return true;
        }

        /* JADX INFO: renamed from: i */
        public void m87747i(String str) {
            for (String str2 : C18643w0.m90404a1(str.trim(), "\\r?\\n")) {
                if (str2.startsWith("palette: ")) {
                    String[] strArrM90404a1 = C18643w0.m90404a1(str2.substring(9), SystemInfoUtil.COMMA);
                    this.f92365d = new int[strArrM90404a1.length];
                    for (int i10 = 0; i10 < strArrM90404a1.length; i10++) {
                        this.f92365d[i10] = m87738c(strArrM90404a1[i10].trim());
                    }
                } else if (str2.startsWith("size: ")) {
                    String[] strArrM90404a2 = C18643w0.m90404a1(str2.substring(6).trim(), "x");
                    if (strArrM90404a2.length == 2) {
                        try {
                            this.f92366e = Integer.parseInt(strArrM90404a2[0]);
                            this.f92367f = Integer.parseInt(strArrM90404a2[1]);
                            this.f92363b = true;
                        } catch (RuntimeException e10) {
                            C18642w.m90345j("VobsubParser", "Parsing IDX failed", e10);
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: j */
        public final void m87748j(C18613h0 c18613h0, boolean z10, Rect rect, int[] iArr) {
            int iWidth = rect.width();
            int iHeight = rect.height();
            int i10 = !z10 ? 1 : 0;
            int i11 = i10 * iWidth;
            a aVar = new a();
            while (true) {
                int i12 = 0;
                do {
                    m87739k(c18613h0, iWidth, aVar);
                    int iMin = Math.min(aVar.f92372b, iWidth - i12);
                    if (iMin > 0) {
                        int i13 = i11 + iMin;
                        Arrays.fill(iArr, i11, i13, this.f92362a[aVar.f92371a]);
                        i12 += iMin;
                        i11 = i13;
                    }
                } while (i12 < iWidth);
                i10 += 2;
                if (i10 >= iHeight) {
                    return;
                }
                i11 = i10 * iWidth;
                c18613h0.m90060c();
            }
        }

        /* JADX INFO: renamed from: l */
        public void m87749l(C18615i0 c18615i0) {
            int[] iArr = this.f92365d;
            if (iArr == null || !this.f92363b) {
                return;
            }
            c18615i0.m90114b0(c18615i0.m90104T() - 2);
            m87742d(iArr, c18615i0, c18615i0.m90104T());
        }

        /* JADX INFO: renamed from: m */
        public void m87750m() {
            this.f92364c = false;
            this.f92368g = null;
            this.f92369h = -1;
            this.f92370i = -1;
        }
    }

    public C17994a(List<byte[]> list) {
        b bVar = new b();
        this.f92360c = bVar;
        bVar.m87747i(new String(list.get(0), StandardCharsets.UTF_8));
    }

    @Override // p405j4.InterfaceC14753s
    /* JADX INFO: renamed from: a */
    public void mo76491a(byte[] bArr, int i10, int i11, InterfaceC14753s.b bVar, InterfaceC18624n<C14739e> interfaceC18624n) {
        this.f92358a.m90109Y(bArr, i11 + i10);
        this.f92358a.m90112a0(i10);
        C18339a c18339aM87736d = m87736d();
        interfaceC18624n.accept(new C14739e(c18339aM87736d != null ? AbstractC15407z.m79720D(c18339aM87736d) : AbstractC15407z.m79719C(), -9223372036854775807L, 5000000L));
    }

    @Override // p405j4.InterfaceC14753s
    /* JADX INFO: renamed from: c */
    public int mo76493c() {
        return 2;
    }

    /* JADX INFO: renamed from: d */
    public final C18339a m87736d() {
        if (this.f92361d == null) {
            this.f92361d = new Inflater();
        }
        if (C18643w0.m90363G0(this.f92358a, this.f92359b, this.f92361d)) {
            this.f92358a.m90109Y(this.f92359b.m90119f(), this.f92359b.m90121j());
        }
        this.f92360c.m87750m();
        int iM90111a = this.f92358a.m90111a();
        if (iM90111a < 2 || this.f92358a.m90104T() != iM90111a) {
            return null;
        }
        this.f92360c.m87749l(this.f92358a);
        return this.f92360c.m87741a(this.f92358a);
    }
}
