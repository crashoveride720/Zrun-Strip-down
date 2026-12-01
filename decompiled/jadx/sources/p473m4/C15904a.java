package p473m4;

import android.graphics.Bitmap;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Inflater;
import p405j4.C14739e;
import p405j4.InterfaceC14753s;
import p618s2.C18339a;
import p631t2.C18615i0;
import p631t2.C18643w0;
import p631t2.InterfaceC18624n;

/* JADX INFO: renamed from: m4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C15904a implements InterfaceC14753s {

    /* JADX INFO: renamed from: a */
    public final C18615i0 f84371a = new C18615i0();

    /* JADX INFO: renamed from: b */
    public final C18615i0 f84372b = new C18615i0();

    /* JADX INFO: renamed from: c */
    public final a f84373c = new a();

    /* JADX INFO: renamed from: d */
    public Inflater f84374d;

    /* JADX INFO: renamed from: m4.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C18615i0 f84375a = new C18615i0();

        /* JADX INFO: renamed from: b */
        public final int[] f84376b = new int[256];

        /* JADX INFO: renamed from: c */
        public boolean f84377c;

        /* JADX INFO: renamed from: d */
        public int f84378d;

        /* JADX INFO: renamed from: e */
        public int f84379e;

        /* JADX INFO: renamed from: f */
        public int f84380f;

        /* JADX INFO: renamed from: g */
        public int f84381g;

        /* JADX INFO: renamed from: h */
        public int f84382h;

        /* JADX INFO: renamed from: i */
        public int f84383i;

        /* JADX INFO: renamed from: d */
        public C18339a m81337d() {
            int i10;
            if (this.f84378d == 0 || this.f84379e == 0 || this.f84382h == 0 || this.f84383i == 0 || this.f84375a.m90121j() == 0 || this.f84375a.m90120g() != this.f84375a.m90121j() || !this.f84377c) {
                return null;
            }
            this.f84375a.m90112a0(0);
            int i11 = this.f84382h * this.f84383i;
            int[] iArr = new int[i11];
            int i12 = 0;
            while (i12 < i11) {
                int iM90096L = this.f84375a.m90096L();
                if (iM90096L != 0) {
                    i10 = i12 + 1;
                    iArr[i12] = this.f84376b[iM90096L];
                } else {
                    int iM90096L2 = this.f84375a.m90096L();
                    if (iM90096L2 != 0) {
                        int iM90096L3 = (iM90096L2 & 64) == 0 ? iM90096L2 & 63 : ((iM90096L2 & 63) << 8) | this.f84375a.m90096L();
                        int i13 = iM90096L2 & 128;
                        int[] iArr2 = this.f84376b;
                        i10 = iM90096L3 + i12;
                        Arrays.fill(iArr, i12, i10, i13 == 0 ? iArr2[0] : iArr2[this.f84375a.m90096L()]);
                    }
                }
                i12 = i10;
            }
            return new C18339a.b().m89010f(Bitmap.createBitmap(iArr, this.f84382h, this.f84383i, Bitmap.Config.ARGB_8888)).m89015k(this.f84380f / this.f84378d).m89016l(0).m89012h(this.f84381g / this.f84379e, 0).m89013i(0).m89018n(this.f84382h / this.f84378d).m89011g(this.f84383i / this.f84379e).m89005a();
        }

        /* JADX INFO: renamed from: e */
        public final void m81338e(C18615i0 c18615i0, int i10) {
            int iM90099O;
            if (i10 < 4) {
                return;
            }
            c18615i0.m90114b0(3);
            int i11 = i10 - 4;
            if ((c18615i0.m90096L() & 128) != 0) {
                if (i11 < 7 || (iM90099O = c18615i0.m90099O()) < 4) {
                    return;
                }
                this.f84382h = c18615i0.m90104T();
                this.f84383i = c18615i0.m90104T();
                this.f84375a.m90107W(iM90099O - 4);
                i11 = i10 - 11;
            }
            int iM90120g = this.f84375a.m90120g();
            int iM90121j = this.f84375a.m90121j();
            if (iM90120g >= iM90121j || i11 <= 0) {
                return;
            }
            int iMin = Math.min(i11, iM90121j - iM90120g);
            c18615i0.m90128q(this.f84375a.m90119f(), iM90120g, iMin);
            this.f84375a.m90112a0(iM90120g + iMin);
        }

        /* JADX INFO: renamed from: f */
        public final void m81339f(C18615i0 c18615i0, int i10) {
            if (i10 < 19) {
                return;
            }
            this.f84378d = c18615i0.m90104T();
            this.f84379e = c18615i0.m90104T();
            c18615i0.m90114b0(11);
            this.f84380f = c18615i0.m90104T();
            this.f84381g = c18615i0.m90104T();
        }

        /* JADX INFO: renamed from: g */
        public final void m81340g(C18615i0 c18615i0, int i10) {
            if (i10 % 5 != 2) {
                return;
            }
            c18615i0.m90114b0(2);
            Arrays.fill(this.f84376b, 0);
            int i11 = i10 / 5;
            for (int i12 = 0; i12 < i11; i12++) {
                int iM90096L = c18615i0.m90096L();
                int iM90096L2 = c18615i0.m90096L();
                int iM90096L3 = c18615i0.m90096L();
                int iM90096L4 = c18615i0.m90096L();
                int iM90096L5 = c18615i0.m90096L();
                double d10 = iM90096L2;
                double d11 = iM90096L3 + ErrorCode.ERR_OUTPUT_EXCEPTION;
                double d12 = iM90096L4 + ErrorCode.ERR_OUTPUT_EXCEPTION;
                this.f84376b[iM90096L] = (C18643w0.m90436n((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255) << 8) | (iM90096L5 << 24) | (C18643w0.m90436n((int) ((1.402d * d11) + d10), 0, 255) << 16) | C18643w0.m90436n((int) (d10 + (d12 * 1.772d)), 0, 255);
            }
            this.f84377c = true;
        }

        /* JADX INFO: renamed from: h */
        public void m81341h() {
            this.f84378d = 0;
            this.f84379e = 0;
            this.f84380f = 0;
            this.f84381g = 0;
            this.f84382h = 0;
            this.f84383i = 0;
            this.f84375a.m90107W(0);
            this.f84377c = false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static C18339a m81333d(C18615i0 c18615i0, a aVar) {
        int iM90121j = c18615i0.m90121j();
        int iM90096L = c18615i0.m90096L();
        int iM90104T = c18615i0.m90104T();
        int iM90120g = c18615i0.m90120g() + iM90104T;
        C18339a c18339aM81337d = null;
        if (iM90120g > iM90121j) {
            c18615i0.m90112a0(iM90121j);
            return null;
        }
        if (iM90096L != 128) {
            switch (iM90096L) {
                case 20:
                    aVar.m81340g(c18615i0, iM90104T);
                    break;
                case 21:
                    aVar.m81338e(c18615i0, iM90104T);
                    break;
                case 22:
                    aVar.m81339f(c18615i0, iM90104T);
                    break;
            }
        } else {
            c18339aM81337d = aVar.m81337d();
            aVar.m81341h();
        }
        c18615i0.m90112a0(iM90120g);
        return c18339aM81337d;
    }

    @Override // p405j4.InterfaceC14753s
    /* JADX INFO: renamed from: a */
    public void mo76491a(byte[] bArr, int i10, int i11, InterfaceC14753s.b bVar, InterfaceC18624n<C14739e> interfaceC18624n) {
        this.f84371a.m90109Y(bArr, i11 + i10);
        this.f84371a.m90112a0(i10);
        if (this.f84374d == null) {
            this.f84374d = new Inflater();
        }
        if (C18643w0.m90363G0(this.f84371a, this.f84372b, this.f84374d)) {
            this.f84371a.m90109Y(this.f84372b.m90119f(), this.f84372b.m90121j());
        }
        this.f84373c.m81341h();
        ArrayList arrayList = new ArrayList();
        while (this.f84371a.m90111a() >= 3) {
            C18339a c18339aM81333d = m81333d(this.f84371a, this.f84373c);
            if (c18339aM81333d != null) {
                arrayList.add(c18339aM81333d);
            }
        }
        interfaceC18624n.accept(new C14739e(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // p405j4.InterfaceC14753s
    /* JADX INFO: renamed from: c */
    public int mo76493c() {
        return 2;
    }
}
