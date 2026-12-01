package p357h1;

import android.view.View;
import androidx.constraintlayout.widget.C0721a;
import androidx.constraintlayout.widget.C0724d;
import com.artillery.ctc.uitls.MemoryConstants;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;
import java.util.LinkedHashMap;
import p039c1.C2086c;

/* JADX INFO: renamed from: h1.p */
/* JADX INFO: loaded from: classes.dex */
public class C14102p implements Comparable<C14102p> {

    /* JADX INFO: renamed from: t */
    public static String[] f77873t = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: a */
    public C2086c f77874a;

    /* JADX INFO: renamed from: c */
    public float f77876c;

    /* JADX INFO: renamed from: d */
    public float f77877d;

    /* JADX INFO: renamed from: e */
    public float f77878e;

    /* JADX INFO: renamed from: f */
    public float f77879f;

    /* JADX INFO: renamed from: g */
    public float f77880g;

    /* JADX INFO: renamed from: h */
    public float f77881h;

    /* JADX INFO: renamed from: k */
    public int f77884k;

    /* JADX INFO: renamed from: l */
    public int f77885l;

    /* JADX INFO: renamed from: m */
    public float f77886m;

    /* JADX INFO: renamed from: n */
    public C14099m f77887n;

    /* JADX INFO: renamed from: o */
    public LinkedHashMap<String, C0721a> f77888o;

    /* JADX INFO: renamed from: p */
    public int f77889p;

    /* JADX INFO: renamed from: q */
    public int f77890q;

    /* JADX INFO: renamed from: r */
    public double[] f77891r;

    /* JADX INFO: renamed from: s */
    public double[] f77892s;

    /* JADX INFO: renamed from: b */
    public int f77875b = 0;

    /* JADX INFO: renamed from: i */
    public float f77882i = Float.NaN;

    /* JADX INFO: renamed from: j */
    public float f77883j = Float.NaN;

    public C14102p(int i10, int i11, C14094h c14094h, C14102p c14102p, C14102p c14102p2) {
        int i12 = AbstractC14090d.f77698f;
        this.f77884k = i12;
        this.f77885l = i12;
        this.f77886m = Float.NaN;
        this.f77887n = null;
        this.f77888o = new LinkedHashMap<>();
        this.f77889p = 0;
        this.f77891r = new double[18];
        this.f77892s = new double[18];
        if (c14102p.f77885l != AbstractC14090d.f77698f) {
            m74288s(i10, i11, c14094h, c14102p, c14102p2);
            return;
        }
        int i13 = c14094h.f77754q;
        if (i13 == 1) {
            m74287r(c14094h, c14102p, c14102p2);
            return;
        }
        if (i13 == 2) {
            m74289t(i10, i11, c14094h, c14102p, c14102p2);
        } else if (i13 != 3) {
            m74286q(c14094h, c14102p, c14102p2);
        } else {
            m74285o(c14094h, c14102p, c14102p2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m74274a(C0724d.a aVar) {
        this.f77874a = C2086c.m8976c(aVar.f3468d.f3559d);
        C0724d.c cVar = aVar.f3468d;
        this.f77884k = cVar.f3560e;
        this.f77885l = cVar.f3557b;
        this.f77882i = cVar.f3564i;
        this.f77875b = cVar.f3561f;
        this.f77890q = cVar.f3558c;
        this.f77883j = aVar.f3467c.f3574e;
        this.f77886m = aVar.f3469e.f3489D;
        for (String str : aVar.f3471g.keySet()) {
            C0721a c0721a = aVar.f3471g.get(str);
            if (c0721a != null && c0721a.m3545g()) {
                this.f77888o.put(str, c0721a);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(C14102p c14102p) {
        return Float.compare(this.f77877d, c14102p.f77877d);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m74276c(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            return Float.isNaN(f10) != Float.isNaN(f11);
        }
        return Math.abs(f10 - f11) > 1.0E-6f;
    }

    /* JADX INFO: renamed from: d */
    public void m74277d(C14102p c14102p, boolean[] zArr, String[] strArr, boolean z10) {
        boolean zM74276c = m74276c(this.f77878e, c14102p.f77878e);
        boolean zM74276c2 = m74276c(this.f77879f, c14102p.f77879f);
        zArr[0] = zArr[0] | m74276c(this.f77877d, c14102p.f77877d);
        boolean z11 = zM74276c | zM74276c2 | z10;
        zArr[1] = zArr[1] | z11;
        zArr[2] = z11 | zArr[2];
        zArr[3] = zArr[3] | m74276c(this.f77880g, c14102p.f77880g);
        zArr[4] = m74276c(this.f77881h, c14102p.f77881h) | zArr[4];
    }

    /* JADX INFO: renamed from: e */
    public void m74278e(double[] dArr, int[] iArr) {
        float[] fArr = {this.f77877d, this.f77878e, this.f77879f, this.f77880g, this.f77881h, this.f77882i};
        int i10 = 0;
        for (int i11 : iArr) {
            if (i11 < 6) {
                dArr[i10] = fArr[i11];
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m74279f(double d10, int[] iArr, double[] dArr, float[] fArr, int i10) {
        float fSin = this.f77878e;
        float fCos = this.f77879f;
        float f10 = this.f77880g;
        float f11 = this.f77881h;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f12 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                fSin = f12;
            } else if (i12 == 2) {
                fCos = f12;
            } else if (i12 == 3) {
                f10 = f12;
            } else if (i12 == 4) {
                f11 = f12;
            }
        }
        C14099m c14099m = this.f77887n;
        if (c14099m != null) {
            float[] fArr2 = new float[2];
            c14099m.m74249i(d10, fArr2, new float[2]);
            float f13 = fArr2[0];
            float f14 = fArr2[1];
            double d11 = f13;
            double d12 = fSin;
            double d13 = fCos;
            fSin = (float) ((d11 + (Math.sin(d13) * d12)) - ((double) (f10 / 2.0f)));
            fCos = (float) ((((double) f14) - (d12 * Math.cos(d13))) - ((double) (f11 / 2.0f)));
        }
        fArr[i10] = fSin + (f10 / 2.0f) + LlmConfig.TEMPERATURE_MIN;
        fArr[i10 + 1] = fCos + (f11 / 2.0f) + LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: g */
    public void m74280g(double d10, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f10;
        float fSin = this.f77878e;
        float fCos = this.f77879f;
        float f11 = this.f77880g;
        float f12 = this.f77881h;
        float f13 = LlmConfig.TEMPERATURE_MIN;
        float f14 = LlmConfig.TEMPERATURE_MIN;
        float f15 = LlmConfig.TEMPERATURE_MIN;
        float f16 = LlmConfig.TEMPERATURE_MIN;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f17 = (float) dArr[i10];
            float f18 = (float) dArr2[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                fSin = f17;
                f13 = f18;
            } else if (i11 == 2) {
                fCos = f17;
                f15 = f18;
            } else if (i11 == 3) {
                f11 = f17;
                f14 = f18;
            } else if (i11 == 4) {
                f12 = f17;
                f16 = f18;
            }
        }
        float f19 = (f14 / 2.0f) + f13;
        float fCos2 = (f16 / 2.0f) + f15;
        C14099m c14099m = this.f77887n;
        if (c14099m != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            c14099m.m74249i(d10, fArr3, fArr4);
            float f20 = fArr3[0];
            float f21 = fArr3[1];
            float f22 = fArr4[0];
            float f23 = fArr4[1];
            f10 = 2.0f;
            double d11 = fSin;
            double d12 = fCos;
            fSin = (float) ((((double) f20) + (Math.sin(d12) * d11)) - ((double) (f11 / 2.0f)));
            fCos = (float) ((((double) f21) - (Math.cos(d12) * d11)) - ((double) (f12 / 2.0f)));
            double d13 = f13;
            double dSin = ((double) f22) + (Math.sin(d12) * d13);
            double d14 = f15;
            float fCos3 = (float) (dSin + (Math.cos(d12) * d14));
            fCos2 = (float) ((((double) f23) - (d13 * Math.cos(d12))) + (Math.sin(d12) * d14));
            f19 = fCos3;
        } else {
            f10 = 2.0f;
        }
        fArr[0] = fSin + (f11 / f10) + LlmConfig.TEMPERATURE_MIN;
        fArr[1] = fCos + (f12 / f10) + LlmConfig.TEMPERATURE_MIN;
        fArr2[0] = f19;
        fArr2[1] = fCos2;
    }

    /* JADX INFO: renamed from: h */
    public int m74281h(String str, double[] dArr, int i10) {
        C0721a c0721a = this.f77888o.get(str);
        int i11 = 0;
        if (c0721a == null) {
            return 0;
        }
        if (c0721a.m3546h() == 1) {
            dArr[i10] = c0721a.m3543e();
            return 1;
        }
        int iM3546h = c0721a.m3546h();
        float[] fArr = new float[iM3546h];
        c0721a.m3544f(fArr);
        while (i11 < iM3546h) {
            dArr[i10] = fArr[i11];
            i11++;
            i10++;
        }
        return iM3546h;
    }

    /* JADX INFO: renamed from: l */
    public int m74282l(String str) {
        C0721a c0721a = this.f77888o.get(str);
        if (c0721a == null) {
            return 0;
        }
        return c0721a.m3546h();
    }

    /* JADX INFO: renamed from: m */
    public void m74283m(int[] iArr, double[] dArr, float[] fArr, int i10) {
        float f10 = this.f77878e;
        float fCos = this.f77879f;
        float f11 = this.f77880g;
        float f12 = this.f77881h;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f13 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                f10 = f13;
            } else if (i12 == 2) {
                fCos = f13;
            } else if (i12 == 3) {
                f11 = f13;
            } else if (i12 == 4) {
                f12 = f13;
            }
        }
        C14099m c14099m = this.f77887n;
        if (c14099m != null) {
            float fM74250j = c14099m.m74250j();
            float fM74251k = this.f77887n.m74251k();
            double d10 = f10;
            double d11 = fCos;
            float fSin = (float) ((((double) fM74250j) + (Math.sin(d11) * d10)) - ((double) (f11 / 2.0f)));
            fCos = (float) ((((double) fM74251k) - (d10 * Math.cos(d11))) - ((double) (f12 / 2.0f)));
            f10 = fSin;
        }
        float f14 = f11 + f10;
        float f15 = f12 + fCos;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        float f16 = f10 + LlmConfig.TEMPERATURE_MIN;
        float f17 = fCos + LlmConfig.TEMPERATURE_MIN;
        float f18 = f14 + LlmConfig.TEMPERATURE_MIN;
        float f19 = fCos + LlmConfig.TEMPERATURE_MIN;
        float f20 = f14 + LlmConfig.TEMPERATURE_MIN;
        float f21 = f15 + LlmConfig.TEMPERATURE_MIN;
        float f22 = f10 + LlmConfig.TEMPERATURE_MIN;
        float f23 = f15 + LlmConfig.TEMPERATURE_MIN;
        fArr[i10] = f16;
        fArr[i10 + 1] = f17;
        fArr[i10 + 2] = f18;
        fArr[i10 + 3] = f19;
        fArr[i10 + 4] = f20;
        fArr[i10 + 5] = f21;
        fArr[i10 + 6] = f22;
        fArr[i10 + 7] = f23;
    }

    /* JADX INFO: renamed from: n */
    public boolean m74284n(String str) {
        return this.f77888o.containsKey(str);
    }

    /* JADX INFO: renamed from: o */
    public void m74285o(C14094h c14094h, C14102p c14102p, C14102p c14102p2) {
        float f10 = c14094h.f77699a / 100.0f;
        this.f77876c = f10;
        this.f77875b = c14094h.f77747j;
        float f11 = Float.isNaN(c14094h.f77748k) ? f10 : c14094h.f77748k;
        float f12 = Float.isNaN(c14094h.f77749l) ? f10 : c14094h.f77749l;
        float f13 = c14102p2.f77880g;
        float f14 = c14102p.f77880g;
        float f15 = f13 - f14;
        float f16 = c14102p2.f77881h;
        float f17 = c14102p.f77881h;
        float f18 = f16 - f17;
        this.f77877d = this.f77876c;
        float f19 = c14102p.f77878e;
        float f20 = (f14 / 2.0f) + f19;
        float f21 = c14102p.f77879f;
        float f22 = f21 + (f17 / 2.0f);
        float f23 = f10;
        float f24 = c14102p2.f77878e + (f13 / 2.0f);
        float f25 = c14102p2.f77879f + (f16 / 2.0f);
        if (f20 > f24) {
            f20 = f24;
            f24 = f20;
        }
        if (f22 <= f25) {
            f22 = f25;
            f25 = f22;
        }
        float f26 = f24 - f20;
        float f27 = f22 - f25;
        float f28 = f15 * f11;
        float f29 = f28 / 2.0f;
        this.f77878e = (int) ((f19 + (f26 * f23)) - f29);
        float f30 = f18 * f12;
        float f31 = f30 / 2.0f;
        this.f77879f = (int) ((f21 + (f27 * f23)) - f31);
        this.f77880g = (int) (f14 + f28);
        this.f77881h = (int) (f17 + f30);
        float f32 = Float.isNaN(c14094h.f77750m) ? f23 : c14094h.f77750m;
        boolean zIsNaN = Float.isNaN(c14094h.f77753p);
        float f33 = LlmConfig.TEMPERATURE_MIN;
        float f34 = zIsNaN ? 0.0f : c14094h.f77753p;
        if (!Float.isNaN(c14094h.f77751n)) {
            f23 = c14094h.f77751n;
        }
        if (!Float.isNaN(c14094h.f77752o)) {
            f33 = c14094h.f77752o;
        }
        this.f77889p = 0;
        this.f77878e = (int) (((c14102p.f77878e + (f32 * f26)) + (f33 * f27)) - f29);
        this.f77879f = (int) (((c14102p.f77879f + (f26 * f34)) + (f27 * f23)) - f31);
        this.f77874a = C2086c.m8976c(c14094h.f77745h);
        this.f77884k = c14094h.f77746i;
    }

    /* JADX INFO: renamed from: q */
    public void m74286q(C14094h c14094h, C14102p c14102p, C14102p c14102p2) {
        float f10 = c14094h.f77699a / 100.0f;
        this.f77876c = f10;
        this.f77875b = c14094h.f77747j;
        float f11 = Float.isNaN(c14094h.f77748k) ? f10 : c14094h.f77748k;
        float f12 = Float.isNaN(c14094h.f77749l) ? f10 : c14094h.f77749l;
        float f13 = c14102p2.f77880g;
        float f14 = c14102p.f77880g;
        float f15 = c14102p2.f77881h;
        float f16 = c14102p.f77881h;
        this.f77877d = this.f77876c;
        float f17 = c14102p.f77878e;
        float f18 = c14102p.f77879f;
        float f19 = f10;
        float f20 = (c14102p2.f77878e + (f13 / 2.0f)) - ((f14 / 2.0f) + f17);
        float f21 = (c14102p2.f77879f + (f15 / 2.0f)) - (f18 + (f16 / 2.0f));
        float f22 = (f13 - f14) * f11;
        float f23 = f22 / 2.0f;
        this.f77878e = (int) ((f17 + (f20 * f19)) - f23);
        float f24 = (f15 - f16) * f12;
        float f25 = f24 / 2.0f;
        this.f77879f = (int) ((f18 + (f21 * f19)) - f25);
        this.f77880g = (int) (f14 + f22);
        this.f77881h = (int) (f16 + f24);
        float f26 = Float.isNaN(c14094h.f77750m) ? f19 : c14094h.f77750m;
        boolean zIsNaN = Float.isNaN(c14094h.f77753p);
        float f27 = LlmConfig.TEMPERATURE_MIN;
        float f28 = zIsNaN ? 0.0f : c14094h.f77753p;
        if (!Float.isNaN(c14094h.f77751n)) {
            f19 = c14094h.f77751n;
        }
        if (!Float.isNaN(c14094h.f77752o)) {
            f27 = c14094h.f77752o;
        }
        this.f77889p = 0;
        this.f77878e = (int) (((c14102p.f77878e + (f26 * f20)) + (f27 * f21)) - f23);
        this.f77879f = (int) (((c14102p.f77879f + (f20 * f28)) + (f21 * f19)) - f25);
        this.f77874a = C2086c.m8976c(c14094h.f77745h);
        this.f77884k = c14094h.f77746i;
    }

    /* JADX INFO: renamed from: r */
    public void m74287r(C14094h c14094h, C14102p c14102p, C14102p c14102p2) {
        float f10 = c14094h.f77699a / 100.0f;
        this.f77876c = f10;
        this.f77875b = c14094h.f77747j;
        float f11 = Float.isNaN(c14094h.f77748k) ? f10 : c14094h.f77748k;
        float f12 = Float.isNaN(c14094h.f77749l) ? f10 : c14094h.f77749l;
        float f13 = c14102p2.f77880g - c14102p.f77880g;
        float f14 = c14102p2.f77881h - c14102p.f77881h;
        this.f77877d = this.f77876c;
        if (!Float.isNaN(c14094h.f77750m)) {
            f10 = c14094h.f77750m;
        }
        float f15 = c14102p.f77878e;
        float f16 = c14102p.f77880g;
        float f17 = c14102p.f77879f;
        float f18 = c14102p.f77881h;
        float f19 = f10;
        float f20 = (c14102p2.f77878e + (c14102p2.f77880g / 2.0f)) - ((f16 / 2.0f) + f15);
        float f21 = (c14102p2.f77879f + (c14102p2.f77881h / 2.0f)) - ((f18 / 2.0f) + f17);
        float f22 = f20 * f19;
        float f23 = f13 * f11;
        float f24 = f23 / 2.0f;
        this.f77878e = (int) ((f15 + f22) - f24);
        float f25 = f21 * f19;
        float f26 = f14 * f12;
        float f27 = f26 / 2.0f;
        this.f77879f = (int) ((f17 + f25) - f27);
        this.f77880g = (int) (f16 + f23);
        this.f77881h = (int) (f18 + f26);
        float f28 = Float.isNaN(c14094h.f77751n) ? LlmConfig.TEMPERATURE_MIN : c14094h.f77751n;
        this.f77889p = 1;
        float f29 = (int) ((c14102p.f77878e + f22) - f24);
        float f30 = (int) ((c14102p.f77879f + f25) - f27);
        this.f77878e = f29 + ((-f21) * f28);
        this.f77879f = f30 + (f20 * f28);
        this.f77885l = this.f77885l;
        this.f77874a = C2086c.m8976c(c14094h.f77745h);
        this.f77884k = c14094h.f77746i;
    }

    /* JADX INFO: renamed from: s */
    public void m74288s(int i10, int i11, C14094h c14094h, C14102p c14102p, C14102p c14102p2) {
        float fMin;
        float f10;
        float f11 = c14094h.f77699a / 100.0f;
        this.f77876c = f11;
        this.f77875b = c14094h.f77747j;
        this.f77889p = c14094h.f77754q;
        float f12 = Float.isNaN(c14094h.f77748k) ? f11 : c14094h.f77748k;
        float f13 = Float.isNaN(c14094h.f77749l) ? f11 : c14094h.f77749l;
        float f14 = c14102p2.f77880g;
        float f15 = c14102p.f77880g;
        float f16 = c14102p2.f77881h;
        float f17 = c14102p.f77881h;
        this.f77877d = this.f77876c;
        this.f77880g = (int) (f15 + ((f14 - f15) * f12));
        this.f77881h = (int) (f17 + ((f16 - f17) * f13));
        int i12 = c14094h.f77754q;
        float f18 = c14094h.f77750m;
        if (i12 != 2) {
            float f19 = Float.isNaN(f18) ? f11 : c14094h.f77750m;
            float f20 = c14102p2.f77878e;
            float f21 = c14102p.f77878e;
            this.f77878e = (f19 * (f20 - f21)) + f21;
            if (!Float.isNaN(c14094h.f77751n)) {
                f11 = c14094h.f77751n;
            }
            float f22 = c14102p2.f77879f;
            float f23 = c14102p.f77879f;
            this.f77879f = (f11 * (f22 - f23)) + f23;
        } else {
            if (Float.isNaN(f18)) {
                float f24 = c14102p2.f77878e;
                float f25 = c14102p.f77878e;
                fMin = ((f24 - f25) * f11) + f25;
            } else {
                fMin = Math.min(f13, f12) * c14094h.f77750m;
            }
            this.f77878e = fMin;
            if (Float.isNaN(c14094h.f77751n)) {
                float f26 = c14102p2.f77879f;
                float f27 = c14102p.f77879f;
                f10 = (f11 * (f26 - f27)) + f27;
            } else {
                f10 = c14094h.f77751n;
            }
            this.f77879f = f10;
        }
        this.f77885l = c14102p.f77885l;
        this.f77874a = C2086c.m8976c(c14094h.f77745h);
        this.f77884k = c14094h.f77746i;
    }

    /* JADX INFO: renamed from: t */
    public void m74289t(int i10, int i11, C14094h c14094h, C14102p c14102p, C14102p c14102p2) {
        float f10 = c14094h.f77699a / 100.0f;
        this.f77876c = f10;
        this.f77875b = c14094h.f77747j;
        float f11 = Float.isNaN(c14094h.f77748k) ? f10 : c14094h.f77748k;
        float f12 = Float.isNaN(c14094h.f77749l) ? f10 : c14094h.f77749l;
        float f13 = c14102p2.f77880g;
        float f14 = c14102p.f77880g;
        float f15 = c14102p2.f77881h;
        float f16 = c14102p.f77881h;
        this.f77877d = this.f77876c;
        float f17 = c14102p.f77878e;
        float f18 = c14102p.f77879f;
        float f19 = c14102p2.f77878e + (f13 / 2.0f);
        float f20 = c14102p2.f77879f + (f15 / 2.0f);
        float f21 = (f13 - f14) * f11;
        this.f77878e = (int) ((f17 + ((f19 - ((f14 / 2.0f) + f17)) * f10)) - (f21 / 2.0f));
        float f22 = (f15 - f16) * f12;
        this.f77879f = (int) ((f18 + ((f20 - (f18 + (f16 / 2.0f))) * f10)) - (f22 / 2.0f));
        this.f77880g = (int) (f14 + f21);
        this.f77881h = (int) (f16 + f22);
        this.f77889p = 2;
        if (!Float.isNaN(c14094h.f77750m)) {
            this.f77878e = (int) (c14094h.f77750m * (i10 - ((int) this.f77880g)));
        }
        if (!Float.isNaN(c14094h.f77751n)) {
            this.f77879f = (int) (c14094h.f77751n * (i11 - ((int) this.f77881h)));
        }
        this.f77885l = this.f77885l;
        this.f77874a = C2086c.m8976c(c14094h.f77745h);
        this.f77884k = c14094h.f77746i;
    }

    /* JADX INFO: renamed from: u */
    public void m74290u(float f10, float f11, float f12, float f13) {
        this.f77878e = f10;
        this.f77879f = f11;
        this.f77880g = f12;
        this.f77881h = f13;
    }

    /* JADX INFO: renamed from: v */
    public void m74291v(float f10, float f11, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f16 = (float) dArr[i10];
            double d10 = dArr2[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                f12 = f16;
            } else if (i11 == 2) {
                f14 = f16;
            } else if (i11 == 3) {
                f13 = f16;
            } else if (i11 == 4) {
                f15 = f16;
            }
        }
        float f17 = f12 - ((LlmConfig.TEMPERATURE_MIN * f13) / 2.0f);
        float f18 = f14 - ((LlmConfig.TEMPERATURE_MIN * f15) / 2.0f);
        fArr[0] = (f17 * (1.0f - f10)) + (((f13 * 1.0f) + f17) * f10) + LlmConfig.TEMPERATURE_MIN;
        fArr[1] = (f18 * (1.0f - f11)) + (((f15 * 1.0f) + f18) * f11) + LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w */
    public void m74292w(float f10, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z10) {
        float f11;
        float fSin = this.f77878e;
        float fCos = this.f77879f;
        float f12 = this.f77880g;
        float f13 = this.f77881h;
        if (iArr.length != 0 && this.f77891r.length <= iArr[iArr.length - 1]) {
            int i10 = iArr[iArr.length - 1] + 1;
            this.f77891r = new double[i10];
            this.f77892s = new double[i10];
        }
        Arrays.fill(this.f77891r, Double.NaN);
        for (int i11 = 0; i11 < iArr.length; i11++) {
            double[] dArr4 = this.f77891r;
            int i12 = iArr[i11];
            dArr4[i12] = dArr[i11];
            this.f77892s[i12] = dArr2[i11];
        }
        float f14 = Float.NaN;
        int i13 = 0;
        float f15 = LlmConfig.TEMPERATURE_MIN;
        float f16 = LlmConfig.TEMPERATURE_MIN;
        float f17 = LlmConfig.TEMPERATURE_MIN;
        float f18 = LlmConfig.TEMPERATURE_MIN;
        while (true) {
            double[] dArr5 = this.f77891r;
            if (i13 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i13]) && (dArr3 == null || dArr3[i13] == 0.0d)) {
                f11 = f14;
            } else {
                double d10 = dArr3 != null ? dArr3[i13] : 0.0d;
                if (!Double.isNaN(this.f77891r[i13])) {
                    d10 = this.f77891r[i13] + d10;
                }
                f11 = f14;
                float f19 = (float) d10;
                float f20 = (float) this.f77892s[i13];
                if (i13 == 1) {
                    f14 = f11;
                    f15 = f20;
                    fSin = f19;
                } else if (i13 == 2) {
                    f14 = f11;
                    f16 = f20;
                    fCos = f19;
                } else if (i13 == 3) {
                    f14 = f11;
                    f17 = f20;
                    f12 = f19;
                } else if (i13 == 4) {
                    f14 = f11;
                    f18 = f20;
                    f13 = f19;
                } else if (i13 == 5) {
                    f14 = f19;
                }
                i13++;
            }
            f14 = f11;
            i13++;
        }
        float f21 = f14;
        C14099m c14099m = this.f77887n;
        if (c14099m != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            c14099m.m74249i(f10, fArr, fArr2);
            float f22 = fArr[0];
            float f23 = fArr[1];
            float f24 = fArr2[0];
            float f25 = fArr2[1];
            double d11 = f22;
            double d12 = fSin;
            double d13 = fCos;
            fSin = (float) ((d11 + (Math.sin(d13) * d12)) - ((double) (f12 / 2.0f)));
            fCos = (float) ((((double) f23) - (Math.cos(d13) * d12)) - ((double) (f13 / 2.0f)));
            double d14 = f24;
            double d15 = f15;
            double dSin = d14 + (Math.sin(d13) * d15);
            double dCos = Math.cos(d13) * d12;
            double d16 = f16;
            float f26 = (float) (dSin + (dCos * d16));
            float fCos2 = (float) ((((double) f25) - (d15 * Math.cos(d13))) + (Math.sin(d13) * d12 * d16));
            if (dArr2.length >= 2) {
                dArr2[0] = f26;
                dArr2[1] = fCos2;
            }
            if (!Float.isNaN(f21)) {
                view.setRotation((float) (((double) f21) + Math.toDegrees(Math.atan2(fCos2, f26))));
            }
        } else if (!Float.isNaN(f21)) {
            view.setRotation(f21 + ((float) Math.toDegrees(Math.atan2(f16 + (f18 / 2.0f), f15 + (f17 / 2.0f)))) + LlmConfig.TEMPERATURE_MIN);
        }
        if (view instanceof InterfaceC14089c) {
            ((InterfaceC14089c) view).m74081a(fSin, fCos, f12 + fSin, f13 + fCos);
            return;
        }
        float f27 = fSin + 0.5f;
        int i14 = (int) f27;
        float f28 = fCos + 0.5f;
        int i15 = (int) f28;
        int i16 = (int) (f27 + f12);
        int i17 = (int) (f28 + f13);
        int i18 = i16 - i14;
        int i19 = i17 - i15;
        if (i18 != view.getMeasuredWidth() || i19 != view.getMeasuredHeight() || z10) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i18, MemoryConstants.f12967GB), View.MeasureSpec.makeMeasureSpec(i19, MemoryConstants.f12967GB));
        }
        view.layout(i14, i15, i16, i17);
    }

    /* JADX INFO: renamed from: x */
    public void m74293x(C14099m c14099m, C14102p c14102p) {
        double d10 = ((this.f77878e + (this.f77880g / 2.0f)) - c14102p.f77878e) - (c14102p.f77880g / 2.0f);
        double d11 = ((this.f77879f + (this.f77881h / 2.0f)) - c14102p.f77879f) - (c14102p.f77881h / 2.0f);
        this.f77887n = c14099m;
        this.f77878e = (float) Math.hypot(d11, d10);
        if (Float.isNaN(this.f77886m)) {
            this.f77879f = (float) (Math.atan2(d11, d10) + 1.5707963267948966d);
        } else {
            this.f77879f = (float) Math.toRadians(this.f77886m);
        }
    }

    public C14102p() {
        int i10 = AbstractC14090d.f77698f;
        this.f77884k = i10;
        this.f77885l = i10;
        this.f77886m = Float.NaN;
        this.f77887n = null;
        this.f77888o = new LinkedHashMap<>();
        this.f77889p = 0;
        this.f77891r = new double[18];
        this.f77892s = new double[18];
    }
}
