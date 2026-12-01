package bd;

import android.graphics.Bitmap;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p755yc.AbstractC20612e;
import p755yc.C20609b;
import p755yc.C20615h;
import p755yc.InterfaceC20613f;

/* JADX INFO: renamed from: bd.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C1584a extends AbstractC20612e {

    /* JADX INFO: renamed from: o */
    public final C15681b0 f7243o;

    /* JADX INFO: renamed from: p */
    public final C15681b0 f7244p;

    /* JADX INFO: renamed from: q */
    public final a f7245q;

    /* JADX INFO: renamed from: r */
    public Inflater f7246r;

    /* JADX INFO: renamed from: bd.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C15681b0 f7247a = new C15681b0();

        /* JADX INFO: renamed from: b */
        public final int[] f7248b = new int[256];

        /* JADX INFO: renamed from: c */
        public boolean f7249c;

        /* JADX INFO: renamed from: d */
        public int f7250d;

        /* JADX INFO: renamed from: e */
        public int f7251e;

        /* JADX INFO: renamed from: f */
        public int f7252f;

        /* JADX INFO: renamed from: g */
        public int f7253g;

        /* JADX INFO: renamed from: h */
        public int f7254h;

        /* JADX INFO: renamed from: i */
        public int f7255i;

        /* JADX INFO: renamed from: d */
        public C20609b m8268d() {
            int iM80422D;
            if (this.f7250d == 0 || this.f7251e == 0 || this.f7254h == 0 || this.f7255i == 0 || this.f7247a.m80441f() == 0 || this.f7247a.m80440e() != this.f7247a.m80441f() || !this.f7249c) {
                return null;
            }
            this.f7247a.m80434P(0);
            int i10 = this.f7254h * this.f7255i;
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int iM80422D2 = this.f7247a.m80422D();
                if (iM80422D2 != 0) {
                    iM80422D = i11 + 1;
                    iArr[i11] = this.f7248b[iM80422D2];
                } else {
                    int iM80422D3 = this.f7247a.m80422D();
                    if (iM80422D3 != 0) {
                        iM80422D = ((iM80422D3 & 64) == 0 ? iM80422D3 & 63 : ((iM80422D3 & 63) << 8) | this.f7247a.m80422D()) + i11;
                        Arrays.fill(iArr, i11, iM80422D, (iM80422D3 & 128) == 0 ? 0 : this.f7248b[this.f7247a.m80422D()]);
                    }
                }
                i11 = iM80422D;
            }
            return new C20609b.b().m97165f(Bitmap.createBitmap(iArr, this.f7254h, this.f7255i, Bitmap.Config.ARGB_8888)).m97170k(this.f7252f / this.f7250d).m97171l(0).m97167h(this.f7253g / this.f7251e, 0).m97168i(0).m97173n(this.f7254h / this.f7250d).m97166g(this.f7255i / this.f7251e).m97160a();
        }

        /* JADX INFO: renamed from: e */
        public final void m8269e(C15681b0 c15681b0, int i10) {
            int iM80425G;
            if (i10 < 4) {
                return;
            }
            c15681b0.m80435Q(3);
            int i11 = i10 - 4;
            if ((c15681b0.m80422D() & 128) != 0) {
                if (i11 < 7 || (iM80425G = c15681b0.m80425G()) < 4) {
                    return;
                }
                this.f7254h = c15681b0.m80428J();
                this.f7255i = c15681b0.m80428J();
                this.f7247a.m80430L(iM80425G - 4);
                i11 = i10 - 11;
            }
            int iM80440e = this.f7247a.m80440e();
            int iM80441f = this.f7247a.m80441f();
            if (iM80440e >= iM80441f || i11 <= 0) {
                return;
            }
            int iMin = Math.min(i11, iM80441f - iM80440e);
            c15681b0.m80445j(this.f7247a.m80439d(), iM80440e, iMin);
            this.f7247a.m80434P(iM80440e + iMin);
        }

        /* JADX INFO: renamed from: f */
        public final void m8270f(C15681b0 c15681b0, int i10) {
            if (i10 < 19) {
                return;
            }
            this.f7250d = c15681b0.m80428J();
            this.f7251e = c15681b0.m80428J();
            c15681b0.m80435Q(11);
            this.f7252f = c15681b0.m80428J();
            this.f7253g = c15681b0.m80428J();
        }

        /* JADX INFO: renamed from: g */
        public final void m8271g(C15681b0 c15681b0, int i10) {
            if (i10 % 5 != 2) {
                return;
            }
            c15681b0.m80435Q(2);
            Arrays.fill(this.f7248b, 0);
            int i11 = i10 / 5;
            for (int i12 = 0; i12 < i11; i12++) {
                int iM80422D = c15681b0.m80422D();
                int iM80422D2 = c15681b0.m80422D();
                int iM80422D3 = c15681b0.m80422D();
                int iM80422D4 = c15681b0.m80422D();
                int iM80422D5 = c15681b0.m80422D();
                double d10 = iM80422D2;
                double d11 = iM80422D3 + ErrorCode.ERR_OUTPUT_EXCEPTION;
                double d12 = iM80422D4 + ErrorCode.ERR_OUTPUT_EXCEPTION;
                this.f7248b[iM80422D] = (C15703m0.m80646p((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255) << 8) | (iM80422D5 << 24) | (C15703m0.m80646p((int) ((1.402d * d11) + d10), 0, 255) << 16) | C15703m0.m80646p((int) (d10 + (d12 * 1.772d)), 0, 255);
            }
            this.f7249c = true;
        }

        /* JADX INFO: renamed from: h */
        public void m8272h() {
            this.f7250d = 0;
            this.f7251e = 0;
            this.f7252f = 0;
            this.f7253g = 0;
            this.f7254h = 0;
            this.f7255i = 0;
            this.f7247a.m80430L(0);
            this.f7249c = false;
        }
    }

    public C1584a() {
        super("PgsDecoder");
        this.f7243o = new C15681b0();
        this.f7244p = new C15681b0();
        this.f7245q = new a();
    }

    /* JADX INFO: renamed from: C */
    public static C20609b m8263C(C15681b0 c15681b0, a aVar) {
        int iM80441f = c15681b0.m80441f();
        int iM80422D = c15681b0.m80422D();
        int iM80428J = c15681b0.m80428J();
        int iM80440e = c15681b0.m80440e() + iM80428J;
        C20609b c20609bM8268d = null;
        if (iM80440e > iM80441f) {
            c15681b0.m80434P(iM80441f);
            return null;
        }
        if (iM80422D != 128) {
            switch (iM80422D) {
                case 20:
                    aVar.m8271g(c15681b0, iM80428J);
                    break;
                case 21:
                    aVar.m8269e(c15681b0, iM80428J);
                    break;
                case 22:
                    aVar.m8270f(c15681b0, iM80428J);
                    break;
            }
        } else {
            c20609bM8268d = aVar.m8268d();
            aVar.m8272h();
        }
        c15681b0.m80434P(iM80440e);
        return c20609bM8268d;
    }

    /* JADX INFO: renamed from: B */
    public final void m8264B(C15681b0 c15681b0) {
        if (c15681b0.m80436a() <= 0 || c15681b0.m80443h() != 120) {
            return;
        }
        if (this.f7246r == null) {
            this.f7246r = new Inflater();
        }
        if (C15703m0.m80639l0(c15681b0, this.f7244p, this.f7246r)) {
            c15681b0.m80432N(this.f7244p.m80439d(), this.f7244p.m80441f());
        }
    }

    @Override // p755yc.AbstractC20612e
    /* JADX INFO: renamed from: z */
    public InterfaceC20613f mo820z(byte[] bArr, int i10, boolean z10) throws C20615h {
        this.f7243o.m80432N(bArr, i10);
        m8264B(this.f7243o);
        this.f7245q.m8272h();
        ArrayList arrayList = new ArrayList();
        while (this.f7243o.m80436a() >= 3) {
            C20609b c20609bM8263C = m8263C(this.f7243o, this.f7245q);
            if (c20609bM8263C != null) {
                arrayList.add(c20609bM8263C);
            }
        }
        return new C1585b(Collections.unmodifiableList(arrayList));
    }
}
