package p412jb;

import android.graphics.DashPathEffect;
import android.graphics.Paint;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import sb.AbstractC18453i;
import sb.C18446b;
import sb.C18454j;

/* JADX INFO: renamed from: jb.e */
/* JADX INFO: loaded from: classes3.dex */
public class C14810e extends AbstractC14807b {

    /* JADX INFO: renamed from: h */
    public C14811f[] f80629h;

    /* JADX INFO: renamed from: g */
    public C14811f[] f80628g = new C14811f[0];

    /* JADX INFO: renamed from: i */
    public boolean f80630i = false;

    /* JADX INFO: renamed from: j */
    public d f80631j = d.LEFT;

    /* JADX INFO: renamed from: k */
    public f f80632k = f.BOTTOM;

    /* JADX INFO: renamed from: l */
    public e f80633l = e.HORIZONTAL;

    /* JADX INFO: renamed from: m */
    public boolean f80634m = false;

    /* JADX INFO: renamed from: n */
    public b f80635n = b.LEFT_TO_RIGHT;

    /* JADX INFO: renamed from: o */
    public c f80636o = c.SQUARE;

    /* JADX INFO: renamed from: p */
    public float f80637p = 8.0f;

    /* JADX INFO: renamed from: q */
    public float f80638q = 3.0f;

    /* JADX INFO: renamed from: r */
    public DashPathEffect f80639r = null;

    /* JADX INFO: renamed from: s */
    public float f80640s = 6.0f;

    /* JADX INFO: renamed from: t */
    public float f80641t = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: u */
    public float f80642u = 5.0f;

    /* JADX INFO: renamed from: v */
    public float f80643v = 3.0f;

    /* JADX INFO: renamed from: w */
    public float f80644w = 0.95f;

    /* JADX INFO: renamed from: x */
    public float f80645x = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: y */
    public float f80646y = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: z */
    public float f80647z = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: A */
    public float f80623A = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: B */
    public boolean f80624B = false;

    /* JADX INFO: renamed from: C */
    public List<C18446b> f80625C = new ArrayList(16);

    /* JADX INFO: renamed from: D */
    public List<Boolean> f80626D = new ArrayList(16);

    /* JADX INFO: renamed from: E */
    public List<C18446b> f80627E = new ArrayList(16);

    /* JADX INFO: renamed from: jb.e$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f80648a;

        static {
            int[] iArr = new int[e.values().length];
            f80648a = iArr;
            try {
                iArr[e.VERTICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f80648a[e.HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: jb.e$b */
    public enum b {
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT
    }

    /* JADX INFO: renamed from: jb.e$c */
    public enum c {
        NONE,
        EMPTY,
        DEFAULT,
        SQUARE,
        CIRCLE,
        LINE
    }

    /* JADX INFO: renamed from: jb.e$d */
    public enum d {
        LEFT,
        CENTER,
        RIGHT
    }

    /* JADX INFO: renamed from: jb.e$e */
    public enum e {
        HORIZONTAL,
        VERTICAL
    }

    /* JADX INFO: renamed from: jb.e$f */
    public enum f {
        TOP,
        CENTER,
        BOTTOM
    }

    public C14810e() {
        this.f80618e = AbstractC18453i.m89520e(10.0f);
        this.f80615b = AbstractC18453i.m89520e(5.0f);
        this.f80616c = AbstractC18453i.m89520e(3.0f);
    }

    /* JADX INFO: renamed from: A */
    public f m76795A() {
        return this.f80632k;
    }

    /* JADX INFO: renamed from: B */
    public float m76796B() {
        return this.f80640s;
    }

    /* JADX INFO: renamed from: C */
    public float m76797C() {
        return this.f80641t;
    }

    /* JADX INFO: renamed from: D */
    public boolean m76798D() {
        return this.f80634m;
    }

    /* JADX INFO: renamed from: E */
    public boolean m76799E() {
        return this.f80630i;
    }

    /* JADX INFO: renamed from: F */
    public void m76800F(List<C14811f> list) {
        this.f80628g = (C14811f[]) list.toArray(new C14811f[list.size()]);
    }

    /* JADX INFO: renamed from: G */
    public void m76801G(c cVar) {
        this.f80636o = cVar;
    }

    /* JADX INFO: renamed from: i */
    public void m76802i(Paint paint, C18454j c18454j) {
        float f10;
        float f11;
        float fM89520e = AbstractC18453i.m89520e(this.f80637p);
        float fM89520e2 = AbstractC18453i.m89520e(this.f80643v);
        float fM89520e3 = AbstractC18453i.m89520e(this.f80642u);
        float fM89520e4 = AbstractC18453i.m89520e(this.f80640s);
        float fM89520e5 = AbstractC18453i.m89520e(this.f80641t);
        boolean z10 = this.f80624B;
        C14811f[] c14811fArr = this.f80628g;
        int length = c14811fArr.length;
        this.f80623A = m76817x(paint);
        this.f80647z = m76816w(paint);
        int i10 = a.f80648a[this.f80633l.ordinal()];
        if (i10 == 1) {
            float fM89526k = AbstractC18453i.m89526k(paint);
            float fMax = 0.0f;
            float f12 = 0.0f;
            float fM89519d = 0.0f;
            boolean z11 = false;
            for (int i11 = 0; i11 < length; i11++) {
                C14811f c14811f = c14811fArr[i11];
                boolean z12 = c14811f.f80671b != c.NONE;
                float fM89520e6 = Float.isNaN(c14811f.f80672c) ? fM89520e : AbstractC18453i.m89520e(c14811f.f80672c);
                String str = c14811f.f80670a;
                if (!z11) {
                    fM89519d = 0.0f;
                }
                if (z12) {
                    if (z11) {
                        fM89519d += fM89520e2;
                    }
                    fM89519d += fM89520e6;
                }
                if (str != null) {
                    if (z12 && !z11) {
                        fM89519d += fM89520e3;
                    } else if (z11) {
                        fMax = Math.max(fMax, fM89519d);
                        f12 += fM89526k + fM89520e5;
                        fM89519d = 0.0f;
                        z11 = false;
                    }
                    fM89519d += AbstractC18453i.m89519d(paint, str);
                    if (i11 < length - 1) {
                        f12 += fM89526k + fM89520e5;
                    }
                } else {
                    fM89519d += fM89520e6;
                    if (i11 < length - 1) {
                        fM89519d += fM89520e2;
                    }
                    z11 = true;
                }
                fMax = Math.max(fMax, fM89519d);
            }
            this.f80645x = fMax;
            this.f80646y = f12;
        } else if (i10 == 2) {
            float fM89526k2 = AbstractC18453i.m89526k(paint);
            float fM89528m = AbstractC18453i.m89528m(paint) + fM89520e5;
            float fM89570k = c18454j.m89570k() * this.f80644w;
            this.f80626D.clear();
            this.f80625C.clear();
            this.f80627E.clear();
            int i12 = 0;
            int i13 = -1;
            float fMax2 = LlmConfig.TEMPERATURE_MIN;
            float f13 = LlmConfig.TEMPERATURE_MIN;
            float f14 = LlmConfig.TEMPERATURE_MIN;
            while (i12 < length) {
                C14811f c14811f2 = c14811fArr[i12];
                float f15 = fM89520e;
                float f16 = fM89520e2;
                boolean z13 = c14811f2.f80671b != c.NONE;
                float fM89520e7 = Float.isNaN(c14811f2.f80672c) ? f15 : AbstractC18453i.m89520e(c14811f2.f80672c);
                String str2 = c14811f2.f80670a;
                boolean z14 = z13;
                float f17 = fM89520e7;
                this.f80626D.add(Boolean.FALSE);
                float f18 = i13 == -1 ? LlmConfig.TEMPERATURE_MIN : f13 + f16;
                List<C18446b> list = this.f80625C;
                if (str2 != null) {
                    float f19 = f18;
                    list.add(AbstractC18453i.m89517b(paint, str2));
                    f13 = f19 + (z14 ? fM89520e3 + f17 : LlmConfig.TEMPERATURE_MIN) + this.f80625C.get(i12).f94071c;
                    f10 = fM89520e3;
                } else {
                    float f20 = f18;
                    f10 = fM89520e3;
                    list.add(C18446b.m89484b(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN));
                    f13 = f20 + (z14 ? f17 : LlmConfig.TEMPERATURE_MIN);
                    if (i13 == -1) {
                        i13 = i12;
                    }
                }
                if (str2 != null || i12 == length - 1) {
                    float f21 = f14;
                    float f22 = f21 == LlmConfig.TEMPERATURE_MIN ? 0.0f : fM89520e4;
                    if (!z10 || f21 == LlmConfig.TEMPERATURE_MIN || fM89570k - f21 >= f22 + f13) {
                        f11 = f21 + f22 + f13;
                    } else {
                        this.f80627E.add(C18446b.m89484b(f21, fM89526k2));
                        fMax2 = Math.max(fMax2, f21);
                        this.f80626D.set(i13 > -1 ? i13 : i12, Boolean.TRUE);
                        f11 = f13;
                    }
                    if (i12 == length - 1) {
                        this.f80627E.add(C18446b.m89484b(f11, fM89526k2));
                        fMax2 = Math.max(fMax2, f11);
                    }
                    f14 = f11;
                }
                if (str2 != null) {
                    i13 = -1;
                }
                i12++;
                fM89520e = f15;
                fM89520e2 = f16;
                fM89520e3 = f10;
            }
            this.f80645x = fMax2;
            this.f80646y = (fM89526k2 * this.f80627E.size()) + (fM89528m * (this.f80627E.size() == 0 ? 0 : this.f80627E.size() - 1));
        }
        this.f80646y += this.f80616c;
        this.f80645x += this.f80615b;
    }

    /* JADX INFO: renamed from: j */
    public List<Boolean> m76803j() {
        return this.f80626D;
    }

    /* JADX INFO: renamed from: k */
    public List<C18446b> m76804k() {
        return this.f80625C;
    }

    /* JADX INFO: renamed from: l */
    public List<C18446b> m76805l() {
        return this.f80627E;
    }

    /* JADX INFO: renamed from: m */
    public b m76806m() {
        return this.f80635n;
    }

    /* JADX INFO: renamed from: n */
    public C14811f[] m76807n() {
        return this.f80628g;
    }

    /* JADX INFO: renamed from: o */
    public C14811f[] m76808o() {
        return this.f80629h;
    }

    /* JADX INFO: renamed from: p */
    public c m76809p() {
        return this.f80636o;
    }

    /* JADX INFO: renamed from: q */
    public DashPathEffect m76810q() {
        return this.f80639r;
    }

    /* JADX INFO: renamed from: r */
    public float m76811r() {
        return this.f80638q;
    }

    /* JADX INFO: renamed from: s */
    public float m76812s() {
        return this.f80637p;
    }

    /* JADX INFO: renamed from: t */
    public float m76813t() {
        return this.f80642u;
    }

    /* JADX INFO: renamed from: u */
    public d m76814u() {
        return this.f80631j;
    }

    /* JADX INFO: renamed from: v */
    public float m76815v() {
        return this.f80644w;
    }

    /* JADX INFO: renamed from: w */
    public float m76816w(Paint paint) {
        C14811f[] c14811fArr = this.f80628g;
        float f10 = LlmConfig.TEMPERATURE_MIN;
        for (C14811f c14811f : c14811fArr) {
            String str = c14811f.f80670a;
            if (str != null) {
                float fM89516a = AbstractC18453i.m89516a(paint, str);
                if (fM89516a > f10) {
                    f10 = fM89516a;
                }
            }
        }
        return f10;
    }

    /* JADX INFO: renamed from: x */
    public float m76817x(Paint paint) {
        float fM89520e = AbstractC18453i.m89520e(this.f80642u);
        C14811f[] c14811fArr = this.f80628g;
        float f10 = LlmConfig.TEMPERATURE_MIN;
        float f11 = 0.0f;
        for (C14811f c14811f : c14811fArr) {
            float fM89520e2 = AbstractC18453i.m89520e(Float.isNaN(c14811f.f80672c) ? this.f80637p : c14811f.f80672c);
            if (fM89520e2 > f11) {
                f11 = fM89520e2;
            }
            String str = c14811f.f80670a;
            if (str != null) {
                float fM89519d = AbstractC18453i.m89519d(paint, str);
                if (fM89519d > f10) {
                    f10 = fM89519d;
                }
            }
        }
        return f10 + f11 + fM89520e;
    }

    /* JADX INFO: renamed from: y */
    public e m76818y() {
        return this.f80633l;
    }

    /* JADX INFO: renamed from: z */
    public float m76819z() {
        return this.f80643v;
    }
}
