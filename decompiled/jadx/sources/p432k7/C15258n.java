package p432k7;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.InterfaceC2560p0;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import p453l7.AbstractC15637a;
import p453l7.C15640d;
import p509o7.C16697e;
import p572q7.C17626k;
import p572q7.C17635t;
import p598r7.AbstractC18014b;
import p676v7.C19226k;
import p697w7.C19679c;

/* JADX INFO: renamed from: k7.n */
/* JADX INFO: loaded from: classes.dex */
public class C15258n implements InterfaceC15257m, AbstractC15637a.b, InterfaceC15255k {

    /* JADX INFO: renamed from: e */
    public final String f82479e;

    /* JADX INFO: renamed from: f */
    public final C2546i0 f82480f;

    /* JADX INFO: renamed from: g */
    public final C17626k.a f82481g;

    /* JADX INFO: renamed from: h */
    public final boolean f82482h;

    /* JADX INFO: renamed from: i */
    public final boolean f82483i;

    /* JADX INFO: renamed from: j */
    public final AbstractC15637a<?, Float> f82484j;

    /* JADX INFO: renamed from: k */
    public final AbstractC15637a<?, PointF> f82485k;

    /* JADX INFO: renamed from: l */
    public final AbstractC15637a<?, Float> f82486l;

    /* JADX INFO: renamed from: m */
    public final AbstractC15637a<?, Float> f82487m;

    /* JADX INFO: renamed from: n */
    public final AbstractC15637a<?, Float> f82488n;

    /* JADX INFO: renamed from: o */
    public final AbstractC15637a<?, Float> f82489o;

    /* JADX INFO: renamed from: p */
    public final AbstractC15637a<?, Float> f82490p;

    /* JADX INFO: renamed from: r */
    public boolean f82492r;

    /* JADX INFO: renamed from: a */
    public final Path f82475a = new Path();

    /* JADX INFO: renamed from: b */
    public final Path f82476b = new Path();

    /* JADX INFO: renamed from: c */
    public final PathMeasure f82477c = new PathMeasure();

    /* JADX INFO: renamed from: d */
    public final float[] f82478d = new float[2];

    /* JADX INFO: renamed from: q */
    public final C15246b f82491q = new C15246b();

    /* JADX INFO: renamed from: k7.n$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f82493a;

        static {
            int[] iArr = new int[C17626k.a.values().length];
            f82493a = iArr;
            try {
                iArr[C17626k.a.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f82493a[C17626k.a.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C15258n(C2546i0 c2546i0, AbstractC18014b abstractC18014b, C17626k c17626k) {
        this.f82480f = c2546i0;
        this.f82479e = c17626k.m86075d();
        C17626k.a aVarM86081j = c17626k.m86081j();
        this.f82481g = aVarM86081j;
        this.f82482h = c17626k.m86082k();
        this.f82483i = c17626k.m86083l();
        C15640d c15640dMo85148a = c17626k.m86078g().mo85148a();
        this.f82484j = c15640dMo85148a;
        AbstractC15637a<PointF, PointF> abstractC15637aMo85148a = c17626k.m86079h().mo85148a();
        this.f82485k = abstractC15637aMo85148a;
        C15640d c15640dMo85148a2 = c17626k.m86080i().mo85148a();
        this.f82486l = c15640dMo85148a2;
        C15640d c15640dMo85148a3 = c17626k.m86076e().mo85148a();
        this.f82488n = c15640dMo85148a3;
        C15640d c15640dMo85148a4 = c17626k.m86077f().mo85148a();
        this.f82490p = c15640dMo85148a4;
        C17626k.a aVar = C17626k.a.STAR;
        if (aVarM86081j == aVar) {
            this.f82487m = c17626k.m86073b().mo85148a();
            this.f82489o = c17626k.m86074c().mo85148a();
        } else {
            this.f82487m = null;
            this.f82489o = null;
        }
        abstractC18014b.m87812j(c15640dMo85148a);
        abstractC18014b.m87812j(abstractC15637aMo85148a);
        abstractC18014b.m87812j(c15640dMo85148a2);
        abstractC18014b.m87812j(c15640dMo85148a3);
        abstractC18014b.m87812j(c15640dMo85148a4);
        if (aVarM86081j == aVar) {
            abstractC18014b.m87812j(this.f82487m);
            abstractC18014b.m87812j(this.f82489o);
        }
        c15640dMo85148a.m80250a(this);
        abstractC15637aMo85148a.m80250a(this);
        c15640dMo85148a2.m80250a(this);
        c15640dMo85148a3.m80250a(this);
        c15640dMo85148a4.m80250a(this);
        if (aVarM86081j == aVar) {
            this.f82487m.m80250a(this);
            this.f82489o.m80250a(this);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m78923k() {
        this.f82492r = false;
        this.f82480f.invalidateSelf();
    }

    @Override // p453l7.AbstractC15637a.b
    /* JADX INFO: renamed from: a */
    public void mo78893a() {
        m78923k();
    }

    @Override // p432k7.InterfaceC15247c
    /* JADX INFO: renamed from: b */
    public void mo78894b(List<InterfaceC15247c> list, List<InterfaceC15247c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            InterfaceC15247c interfaceC15247c = list.get(i10);
            if (interfaceC15247c instanceof C15265u) {
                C15265u c15265u = (C15265u) interfaceC15247c;
                if (c15265u.m78938k() == C17635t.a.SIMULTANEOUSLY) {
                    this.f82491q.m78903a(c15265u);
                    c15265u.m78934c(this);
                }
            }
        }
    }

    @Override // p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: c */
    public void mo78895c(C16697e c16697e, int i10, List<C16697e> list, C16697e c16697e2) {
        C19226k.m92839k(c16697e, i10, list, c16697e2, this);
    }

    @Override // p432k7.InterfaceC15247c
    public String getName() {
        return this.f82479e;
    }

    @Override // p432k7.InterfaceC15257m
    public Path getPath() {
        boolean z10 = this.f82492r;
        Path path = this.f82475a;
        if (z10) {
            return path;
        }
        path.reset();
        if (this.f82482h) {
            this.f82492r = true;
            return this.f82475a;
        }
        int i10 = a.f82493a[this.f82481g.ordinal()];
        if (i10 == 1) {
            m78925j();
        } else if (i10 == 2) {
            m78924h();
        }
        this.f82475a.close();
        this.f82491q.m78904b(this.f82475a);
        this.f82492r = true;
        return this.f82475a;
    }

    /* JADX INFO: renamed from: h */
    public final void m78924h() {
        double d10;
        float f10;
        float f11;
        float f12;
        int iFloor = (int) Math.floor(this.f82484j.mo80257h().floatValue());
        AbstractC15637a<?, Float> abstractC15637a = this.f82486l;
        double radians = Math.toRadians((abstractC15637a == null ? 0.0d : abstractC15637a.mo80257h().floatValue()) - 90.0d);
        double d11 = iFloor;
        float fFloatValue = this.f82490p.mo80257h().floatValue() / 100.0f;
        float fFloatValue2 = this.f82488n.mo80257h().floatValue();
        double d12 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d12);
        float fSin = (float) (Math.sin(radians) * d12);
        this.f82475a.moveTo(fCos, fSin);
        double d13 = (float) (6.283185307179586d / d11);
        double dCeil = Math.ceil(d11);
        double d14 = radians + d13;
        int i10 = 0;
        while (true) {
            double d15 = i10;
            if (d15 >= dCeil) {
                PointF pointFMo80257h = this.f82485k.mo80257h();
                this.f82475a.offset(pointFMo80257h.x, pointFMo80257h.y);
                this.f82475a.close();
                return;
            }
            float fCos2 = (float) (d12 * Math.cos(d14));
            float fSin2 = (float) (Math.sin(d14) * d12);
            if (fFloatValue != LlmConfig.TEMPERATURE_MIN) {
                d10 = dCeil;
                f10 = fFloatValue;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f13 = fFloatValue2 * f10 * 0.25f;
                float f14 = f13 * fCos3;
                float f15 = f13 * fSin3;
                float fCos4 = ((float) Math.cos(dAtan3)) * f13;
                float fSin4 = f13 * ((float) Math.sin(dAtan3));
                if (d15 == d10 - 1.0d) {
                    this.f82476b.reset();
                    this.f82476b.moveTo(fCos, fSin);
                    float f16 = fCos - f14;
                    float f17 = fSin - f15;
                    float f18 = fCos2 + fCos4;
                    float f19 = fSin2 + fSin4;
                    f11 = fCos2;
                    f12 = fSin2;
                    this.f82476b.cubicTo(f16, f17, f18, f19, f11, f12);
                    this.f82477c.setPath(this.f82476b, false);
                    PathMeasure pathMeasure = this.f82477c;
                    pathMeasure.getPosTan(pathMeasure.getLength() * 0.9999f, this.f82478d, null);
                    Path path = this.f82475a;
                    float[] fArr = this.f82478d;
                    path.cubicTo(f16, f17, f18, f19, fArr[0], fArr[1]);
                } else {
                    f11 = fCos2;
                    f12 = fSin2;
                    this.f82475a.cubicTo(fCos - f14, fSin - f15, f11 + fCos4, f12 + fSin4, f11, f12);
                }
                fCos = f11;
                fSin = f12;
            } else {
                fCos = fCos2;
                fSin = fSin2;
                d10 = dCeil;
                f10 = fFloatValue;
                if (d15 != d10 - 1.0d) {
                    this.f82475a.lineTo(fCos, fSin);
                }
                i10++;
                dCeil = d10;
                fFloatValue = f10;
            }
            d14 += d13;
            i10++;
            dCeil = d10;
            fFloatValue = f10;
        }
    }

    @Override // p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: i */
    public <T> void mo78899i(T t10, C19679c<T> c19679c) {
        AbstractC15637a<?, Float> abstractC15637a;
        AbstractC15637a<?, Float> abstractC15637a2;
        if (t10 == InterfaceC2560p0.f12085w) {
            this.f82484j.m80264o(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12086x) {
            this.f82486l.m80264o(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12076n) {
            this.f82485k.m80264o(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12087y && (abstractC15637a2 = this.f82487m) != null) {
            abstractC15637a2.m80264o(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12088z) {
            this.f82488n.m80264o(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12047A && (abstractC15637a = this.f82489o) != null) {
            abstractC15637a.m80264o(c19679c);
        } else if (t10 == InterfaceC2560p0.f12048B) {
            this.f82490p.m80264o(c19679c);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m78925j() {
        float f10;
        float f11;
        float fCos;
        float fSin;
        float f12;
        double d10;
        float f13;
        float f14;
        float f15;
        float fFloatValue = this.f82484j.mo80257h().floatValue();
        AbstractC15637a<?, Float> abstractC15637a = this.f82486l;
        double radians = Math.toRadians((abstractC15637a == null ? 0.0d : abstractC15637a.mo80257h().floatValue()) - 90.0d);
        double d11 = fFloatValue;
        float f16 = (float) (6.283185307179586d / d11);
        if (this.f82483i) {
            f16 *= -1.0f;
        }
        float f17 = f16 / 2.0f;
        float f18 = fFloatValue - ((int) fFloatValue);
        if (f18 != LlmConfig.TEMPERATURE_MIN) {
            radians += (double) ((1.0f - f18) * f17);
        }
        float fFloatValue2 = this.f82488n.mo80257h().floatValue();
        float fFloatValue3 = this.f82487m.mo80257h().floatValue();
        AbstractC15637a<?, Float> abstractC15637a2 = this.f82489o;
        float fFloatValue4 = abstractC15637a2 != null ? abstractC15637a2.mo80257h().floatValue() / 100.0f : 0.0f;
        AbstractC15637a<?, Float> abstractC15637a3 = this.f82490p;
        float fFloatValue5 = abstractC15637a3 != null ? abstractC15637a3.mo80257h().floatValue() / 100.0f : 0.0f;
        if (f18 != LlmConfig.TEMPERATURE_MIN) {
            f13 = ((fFloatValue2 - fFloatValue3) * f18) + fFloatValue3;
            f11 = 0.0f;
            double d12 = f13;
            f10 = 2.0f;
            float fCos2 = (float) (d12 * Math.cos(radians));
            fSin = (float) (d12 * Math.sin(radians));
            this.f82475a.moveTo(fCos2, fSin);
            d10 = radians + ((double) ((f16 * f18) / 2.0f));
            fCos = fCos2;
            f12 = f17;
        } else {
            f10 = 2.0f;
            f11 = 0.0f;
            double d13 = fFloatValue2;
            fCos = (float) (Math.cos(radians) * d13);
            fSin = (float) (d13 * Math.sin(radians));
            this.f82475a.moveTo(fCos, fSin);
            f12 = f17;
            d10 = radians + ((double) f12);
            f13 = 0.0f;
        }
        double dCeil = Math.ceil(d11) * 2.0d;
        int i10 = 0;
        boolean z10 = false;
        double d14 = d10;
        float f19 = fSin;
        float f20 = fCos;
        double d15 = d14;
        while (true) {
            double d16 = i10;
            if (d16 >= dCeil) {
                PointF pointFMo80257h = this.f82485k.mo80257h();
                this.f82475a.offset(pointFMo80257h.x, pointFMo80257h.y);
                this.f82475a.close();
                return;
            }
            float f21 = z10 ? fFloatValue2 : fFloatValue3;
            float f22 = (f13 == f11 || d16 != dCeil - 2.0d) ? f12 : (f16 * f18) / f10;
            double d17 = (f13 == f11 || d16 != dCeil - 1.0d) ? f21 : f13;
            float fCos3 = (float) (d17 * Math.cos(d15));
            float f23 = f16;
            float fSin2 = (float) (d17 * Math.sin(d15));
            if (fFloatValue4 == f11 && fFloatValue5 == f11) {
                this.f82475a.lineTo(fCos3, fSin2);
                f15 = fCos3;
                f14 = fSin2;
            } else {
                double dAtan2 = (float) (Math.atan2(f19, f20) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                float f24 = f20;
                float f25 = f19;
                f14 = fSin2;
                double dAtan3 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan3);
                float fSin4 = (float) Math.sin(dAtan3);
                float f26 = z10 ? fFloatValue4 : fFloatValue5;
                float f27 = z10 ? fFloatValue5 : fFloatValue4;
                float f28 = (z10 ? fFloatValue3 : fFloatValue2) * f26 * 0.47829f;
                float f29 = fCos4 * f28;
                float f30 = f28 * fSin3;
                float f31 = (z10 ? fFloatValue2 : fFloatValue3) * f27 * 0.47829f;
                float f32 = fCos5 * f31;
                float f33 = f31 * fSin4;
                if (f18 != LlmConfig.TEMPERATURE_MIN) {
                    if (i10 == 0) {
                        f29 *= f18;
                        f30 *= f18;
                    } else if (d16 == dCeil - 1.0d) {
                        f32 *= f18;
                        f33 *= f18;
                    }
                }
                f15 = fCos3;
                this.f82475a.cubicTo(f24 - f29, f25 - f30, fCos3 + f32, f14 + f33, f15, f14);
            }
            d15 += (double) f22;
            z10 = !z10;
            i10++;
            f12 = f12;
            f20 = f15;
            f19 = f14;
            f16 = f23;
        }
    }
}
