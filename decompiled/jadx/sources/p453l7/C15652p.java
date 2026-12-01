package p453l7;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.airbnb.lottie.InterfaceC2560p0;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Collections;
import p554p7.C17413n;
import p598r7.AbstractC18014b;
import p697w7.C19677a;
import p697w7.C19679c;
import p697w7.C19680d;

/* JADX INFO: renamed from: l7.p */
/* JADX INFO: loaded from: classes.dex */
public class C15652p {

    /* JADX INFO: renamed from: a */
    public final Matrix f83697a = new Matrix();

    /* JADX INFO: renamed from: b */
    public final Matrix f83698b;

    /* JADX INFO: renamed from: c */
    public final Matrix f83699c;

    /* JADX INFO: renamed from: d */
    public final Matrix f83700d;

    /* JADX INFO: renamed from: e */
    public final float[] f83701e;

    /* JADX INFO: renamed from: f */
    public AbstractC15637a<PointF, PointF> f83702f;

    /* JADX INFO: renamed from: g */
    public AbstractC15637a<?, PointF> f83703g;

    /* JADX INFO: renamed from: h */
    public AbstractC15637a<C19680d, C19680d> f83704h;

    /* JADX INFO: renamed from: i */
    public AbstractC15637a<Float, Float> f83705i;

    /* JADX INFO: renamed from: j */
    public AbstractC15637a<Integer, Integer> f83706j;

    /* JADX INFO: renamed from: k */
    public C15640d f83707k;

    /* JADX INFO: renamed from: l */
    public C15640d f83708l;

    /* JADX INFO: renamed from: m */
    public AbstractC15637a<?, Float> f83709m;

    /* JADX INFO: renamed from: n */
    public AbstractC15637a<?, Float> f83710n;

    /* JADX INFO: renamed from: o */
    public final boolean f83711o;

    public C15652p(C17413n c17413n) {
        this.f83702f = c17413n.m85159c() == null ? null : c17413n.m85159c().mo85148a();
        this.f83703g = c17413n.m85162f() == null ? null : c17413n.m85162f().mo85148a();
        this.f83704h = c17413n.m85164h() == null ? null : c17413n.m85164h().mo85148a();
        this.f83705i = c17413n.m85163g() == null ? null : c17413n.m85163g().mo85148a();
        this.f83707k = c17413n.m85165i() == null ? null : c17413n.m85165i().mo85148a();
        this.f83711o = c17413n.m85168l();
        if (this.f83707k != null) {
            this.f83698b = new Matrix();
            this.f83699c = new Matrix();
            this.f83700d = new Matrix();
            this.f83701e = new float[9];
        } else {
            this.f83698b = null;
            this.f83699c = null;
            this.f83700d = null;
            this.f83701e = null;
        }
        this.f83708l = c17413n.m85166j() == null ? null : c17413n.m85166j().mo85148a();
        if (c17413n.m85161e() != null) {
            this.f83706j = c17413n.m85161e().mo85148a();
        }
        if (c17413n.m85167k() != null) {
            this.f83709m = c17413n.m85167k().mo85148a();
        } else {
            this.f83709m = null;
        }
        if (c17413n.m85160d() != null) {
            this.f83710n = c17413n.m85160d().mo85148a();
        } else {
            this.f83710n = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80307a(AbstractC18014b abstractC18014b) {
        abstractC18014b.m87812j(this.f83706j);
        abstractC18014b.m87812j(this.f83709m);
        abstractC18014b.m87812j(this.f83710n);
        abstractC18014b.m87812j(this.f83702f);
        abstractC18014b.m87812j(this.f83703g);
        abstractC18014b.m87812j(this.f83704h);
        abstractC18014b.m87812j(this.f83705i);
        abstractC18014b.m87812j(this.f83707k);
        abstractC18014b.m87812j(this.f83708l);
    }

    /* JADX INFO: renamed from: b */
    public void m80308b(AbstractC15637a.b bVar) {
        AbstractC15637a<Integer, Integer> abstractC15637a = this.f83706j;
        if (abstractC15637a != null) {
            abstractC15637a.m80250a(bVar);
        }
        AbstractC15637a<?, Float> abstractC15637a2 = this.f83709m;
        if (abstractC15637a2 != null) {
            abstractC15637a2.m80250a(bVar);
        }
        AbstractC15637a<?, Float> abstractC15637a3 = this.f83710n;
        if (abstractC15637a3 != null) {
            abstractC15637a3.m80250a(bVar);
        }
        AbstractC15637a<PointF, PointF> abstractC15637a4 = this.f83702f;
        if (abstractC15637a4 != null) {
            abstractC15637a4.m80250a(bVar);
        }
        AbstractC15637a<?, PointF> abstractC15637a5 = this.f83703g;
        if (abstractC15637a5 != null) {
            abstractC15637a5.m80250a(bVar);
        }
        AbstractC15637a<C19680d, C19680d> abstractC15637a6 = this.f83704h;
        if (abstractC15637a6 != null) {
            abstractC15637a6.m80250a(bVar);
        }
        AbstractC15637a<Float, Float> abstractC15637a7 = this.f83705i;
        if (abstractC15637a7 != null) {
            abstractC15637a7.m80250a(bVar);
        }
        C15640d c15640d = this.f83707k;
        if (c15640d != null) {
            c15640d.m80250a(bVar);
        }
        C15640d c15640d2 = this.f83708l;
        if (c15640d2 != null) {
            c15640d2.m80250a(bVar);
        }
    }

    /* JADX INFO: renamed from: c */
    public <T> boolean m80309c(T t10, C19679c<T> c19679c) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(LlmConfig.TEMPERATURE_MIN);
        if (t10 == InterfaceC2560p0.f12068f) {
            AbstractC15637a<PointF, PointF> abstractC15637a = this.f83702f;
            if (abstractC15637a == null) {
                this.f83702f = new C15653q(c19679c, new PointF());
                return true;
            }
            abstractC15637a.m80264o(c19679c);
            return true;
        }
        if (t10 == InterfaceC2560p0.f12069g) {
            AbstractC15637a<?, PointF> abstractC15637a2 = this.f83703g;
            if (abstractC15637a2 == null) {
                this.f83703g = new C15653q(c19679c, new PointF());
                return true;
            }
            abstractC15637a2.m80264o(c19679c);
            return true;
        }
        if (t10 == InterfaceC2560p0.f12070h) {
            AbstractC15637a<?, PointF> abstractC15637a3 = this.f83703g;
            if (abstractC15637a3 instanceof C15650n) {
                ((C15650n) abstractC15637a3).m80302t(c19679c);
                return true;
            }
        }
        if (t10 == InterfaceC2560p0.f12071i) {
            AbstractC15637a<?, PointF> abstractC15637a4 = this.f83703g;
            if (abstractC15637a4 instanceof C15650n) {
                ((C15650n) abstractC15637a4).m80303u(c19679c);
                return true;
            }
        }
        if (t10 == InterfaceC2560p0.f12077o) {
            AbstractC15637a<C19680d, C19680d> abstractC15637a5 = this.f83704h;
            if (abstractC15637a5 == null) {
                this.f83704h = new C15653q(c19679c, new C19680d());
                return true;
            }
            abstractC15637a5.m80264o(c19679c);
            return true;
        }
        if (t10 == InterfaceC2560p0.f12078p) {
            AbstractC15637a<Float, Float> abstractC15637a6 = this.f83705i;
            if (abstractC15637a6 == null) {
                this.f83705i = new C15653q(c19679c, fValueOf2);
                return true;
            }
            abstractC15637a6.m80264o(c19679c);
            return true;
        }
        if (t10 == InterfaceC2560p0.f12065c) {
            AbstractC15637a<Integer, Integer> abstractC15637a7 = this.f83706j;
            if (abstractC15637a7 == null) {
                this.f83706j = new C15653q(c19679c, 100);
                return true;
            }
            abstractC15637a7.m80264o(c19679c);
            return true;
        }
        if (t10 == InterfaceC2560p0.f12049C) {
            AbstractC15637a<?, Float> abstractC15637a8 = this.f83709m;
            if (abstractC15637a8 == null) {
                this.f83709m = new C15653q(c19679c, fValueOf);
                return true;
            }
            abstractC15637a8.m80264o(c19679c);
            return true;
        }
        if (t10 == InterfaceC2560p0.f12050D) {
            AbstractC15637a<?, Float> abstractC15637a9 = this.f83710n;
            if (abstractC15637a9 == null) {
                this.f83710n = new C15653q(c19679c, fValueOf);
                return true;
            }
            abstractC15637a9.m80264o(c19679c);
            return true;
        }
        if (t10 == InterfaceC2560p0.f12079q) {
            if (this.f83707k == null) {
                this.f83707k = new C15640d(Collections.singletonList(new C19677a(fValueOf2)));
            }
            this.f83707k.m80264o(c19679c);
            return true;
        }
        if (t10 != InterfaceC2560p0.f12080r) {
            return false;
        }
        if (this.f83708l == null) {
            this.f83708l = new C15640d(Collections.singletonList(new C19677a(fValueOf2)));
        }
        this.f83708l.m80264o(c19679c);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m80310d() {
        for (int i10 = 0; i10 < 9; i10++) {
            this.f83701e[i10] = 0.0f;
        }
    }

    /* JADX INFO: renamed from: e */
    public AbstractC15637a<?, Float> m80311e() {
        return this.f83710n;
    }

    /* JADX INFO: renamed from: f */
    public Matrix m80312f() {
        PointF pointFMo80257h;
        C19680d c19680dMo80257h;
        PointF pointFMo80257h2;
        this.f83697a.reset();
        AbstractC15637a<?, PointF> abstractC15637a = this.f83703g;
        if (abstractC15637a != null && (pointFMo80257h2 = abstractC15637a.mo80257h()) != null) {
            float f10 = pointFMo80257h2.x;
            if (f10 != LlmConfig.TEMPERATURE_MIN || pointFMo80257h2.y != LlmConfig.TEMPERATURE_MIN) {
                this.f83697a.preTranslate(f10, pointFMo80257h2.y);
            }
        }
        if (!this.f83711o) {
            AbstractC15637a<Float, Float> abstractC15637a2 = this.f83705i;
            if (abstractC15637a2 != null) {
                float fFloatValue = abstractC15637a2 instanceof C15653q ? abstractC15637a2.mo80257h().floatValue() : ((C15640d) abstractC15637a2).m80283r();
                if (fFloatValue != LlmConfig.TEMPERATURE_MIN) {
                    this.f83697a.preRotate(fFloatValue);
                }
            }
        } else if (abstractC15637a != null) {
            float fM80255f = abstractC15637a.m80255f();
            PointF pointFMo80257h3 = abstractC15637a.mo80257h();
            float f11 = pointFMo80257h3.x;
            float f12 = pointFMo80257h3.y;
            abstractC15637a.mo80263n(1.0E-4f + fM80255f);
            PointF pointFMo80257h4 = abstractC15637a.mo80257h();
            abstractC15637a.mo80263n(fM80255f);
            this.f83697a.preRotate((float) Math.toDegrees(Math.atan2(pointFMo80257h4.y - f12, pointFMo80257h4.x - f11)));
        }
        C15640d c15640d = this.f83707k;
        if (c15640d != null) {
            C15640d c15640d2 = this.f83708l;
            float fCos = c15640d2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-c15640d2.m80283r()) + 90.0f));
            C15640d c15640d3 = this.f83708l;
            float fSin = c15640d3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-c15640d3.m80283r()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(c15640d.m80283r()));
            m80310d();
            float[] fArr = this.f83701e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f13 = -fSin;
            fArr[3] = f13;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.f83698b.setValues(fArr);
            m80310d();
            float[] fArr2 = this.f83701e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f83699c.setValues(fArr2);
            m80310d();
            float[] fArr3 = this.f83701e;
            fArr3[0] = fCos;
            fArr3[1] = f13;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f83700d.setValues(fArr3);
            this.f83699c.preConcat(this.f83698b);
            this.f83700d.preConcat(this.f83699c);
            this.f83697a.preConcat(this.f83700d);
        }
        AbstractC15637a<C19680d, C19680d> abstractC15637a3 = this.f83704h;
        if (abstractC15637a3 != null && (c19680dMo80257h = abstractC15637a3.mo80257h()) != null && (c19680dMo80257h.m94155b() != 1.0f || c19680dMo80257h.m94156c() != 1.0f)) {
            this.f83697a.preScale(c19680dMo80257h.m94155b(), c19680dMo80257h.m94156c());
        }
        AbstractC15637a<PointF, PointF> abstractC15637a4 = this.f83702f;
        if (abstractC15637a4 != null && (pointFMo80257h = abstractC15637a4.mo80257h()) != null) {
            float f14 = pointFMo80257h.x;
            if (f14 != LlmConfig.TEMPERATURE_MIN || pointFMo80257h.y != LlmConfig.TEMPERATURE_MIN) {
                this.f83697a.preTranslate(-f14, -pointFMo80257h.y);
            }
        }
        return this.f83697a;
    }

    /* JADX INFO: renamed from: g */
    public Matrix m80313g(float f10) {
        AbstractC15637a<?, PointF> abstractC15637a = this.f83703g;
        PointF pointFMo80257h = abstractC15637a == null ? null : abstractC15637a.mo80257h();
        AbstractC15637a<C19680d, C19680d> abstractC15637a2 = this.f83704h;
        C19680d c19680dMo80257h = abstractC15637a2 == null ? null : abstractC15637a2.mo80257h();
        this.f83697a.reset();
        if (pointFMo80257h != null) {
            this.f83697a.preTranslate(pointFMo80257h.x * f10, pointFMo80257h.y * f10);
        }
        if (c19680dMo80257h != null) {
            double d10 = f10;
            this.f83697a.preScale((float) Math.pow(c19680dMo80257h.m94155b(), d10), (float) Math.pow(c19680dMo80257h.m94156c(), d10));
        }
        AbstractC15637a<Float, Float> abstractC15637a3 = this.f83705i;
        if (abstractC15637a3 != null) {
            float fFloatValue = abstractC15637a3.mo80257h().floatValue();
            AbstractC15637a<PointF, PointF> abstractC15637a4 = this.f83702f;
            PointF pointFMo80257h2 = abstractC15637a4 != null ? abstractC15637a4.mo80257h() : null;
            Matrix matrix = this.f83697a;
            float f11 = fFloatValue * f10;
            float f12 = LlmConfig.TEMPERATURE_MIN;
            float f13 = pointFMo80257h2 == null ? 0.0f : pointFMo80257h2.x;
            if (pointFMo80257h2 != null) {
                f12 = pointFMo80257h2.y;
            }
            matrix.preRotate(f11, f13, f12);
        }
        return this.f83697a;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC15637a<?, Integer> m80314h() {
        return this.f83706j;
    }

    /* JADX INFO: renamed from: i */
    public AbstractC15637a<?, Float> m80315i() {
        return this.f83709m;
    }

    /* JADX INFO: renamed from: j */
    public void m80316j(float f10) {
        AbstractC15637a<Integer, Integer> abstractC15637a = this.f83706j;
        if (abstractC15637a != null) {
            abstractC15637a.mo80263n(f10);
        }
        AbstractC15637a<?, Float> abstractC15637a2 = this.f83709m;
        if (abstractC15637a2 != null) {
            abstractC15637a2.mo80263n(f10);
        }
        AbstractC15637a<?, Float> abstractC15637a3 = this.f83710n;
        if (abstractC15637a3 != null) {
            abstractC15637a3.mo80263n(f10);
        }
        AbstractC15637a<PointF, PointF> abstractC15637a4 = this.f83702f;
        if (abstractC15637a4 != null) {
            abstractC15637a4.mo80263n(f10);
        }
        AbstractC15637a<?, PointF> abstractC15637a5 = this.f83703g;
        if (abstractC15637a5 != null) {
            abstractC15637a5.mo80263n(f10);
        }
        AbstractC15637a<C19680d, C19680d> abstractC15637a6 = this.f83704h;
        if (abstractC15637a6 != null) {
            abstractC15637a6.mo80263n(f10);
        }
        AbstractC15637a<Float, Float> abstractC15637a7 = this.f83705i;
        if (abstractC15637a7 != null) {
            abstractC15637a7.mo80263n(f10);
        }
        C15640d c15640d = this.f83707k;
        if (c15640d != null) {
            c15640d.mo80263n(f10);
        }
        C15640d c15640d2 = this.f83708l;
        if (c15640d2 != null) {
            c15640d2.mo80263n(f10);
        }
    }
}
