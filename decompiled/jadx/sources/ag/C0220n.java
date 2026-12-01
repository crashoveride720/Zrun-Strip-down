package ag;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p783zf.C21246a;

/* JADX INFO: renamed from: ag.n */
/* JADX INFO: loaded from: classes4.dex */
public class C0220n {

    /* JADX INFO: renamed from: a */
    @Deprecated
    public float f901a;

    /* JADX INFO: renamed from: b */
    @Deprecated
    public float f902b;

    /* JADX INFO: renamed from: c */
    @Deprecated
    public float f903c;

    /* JADX INFO: renamed from: d */
    @Deprecated
    public float f904d;

    /* JADX INFO: renamed from: e */
    @Deprecated
    public float f905e;

    /* JADX INFO: renamed from: f */
    @Deprecated
    public float f906f;

    /* JADX INFO: renamed from: g */
    public final List<f> f907g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public final List<g> f908h = new ArrayList();

    /* JADX INFO: renamed from: i */
    public boolean f909i;

    /* JADX INFO: renamed from: ag.n$a */
    public class a extends g {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ List f910c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Matrix f911d;

        public a(List list, Matrix matrix) {
            this.f910c = list;
            this.f911d = matrix;
        }

        @Override // ag.C0220n.g
        /* JADX INFO: renamed from: a */
        public void mo1101a(Matrix matrix, C21246a c21246a, int i10, Canvas canvas) {
            Iterator it = this.f910c.iterator();
            while (it.hasNext()) {
                ((g) it.next()).mo1101a(this.f911d, c21246a, i10, canvas);
            }
        }
    }

    /* JADX INFO: renamed from: ag.n$b */
    public static class b extends g {

        /* JADX INFO: renamed from: c */
        public final d f913c;

        public b(d dVar) {
            this.f913c = dVar;
        }

        @Override // ag.C0220n.g
        /* JADX INFO: renamed from: a */
        public void mo1101a(Matrix matrix, C21246a c21246a, int i10, Canvas canvas) {
            c21246a.m99063a(canvas, matrix, new RectF(this.f913c.m1113k(), this.f913c.m1117o(), this.f913c.m1114l(), this.f913c.m1112j()), i10, this.f913c.m1115m(), this.f913c.m1116n());
        }
    }

    /* JADX INFO: renamed from: ag.n$c */
    public static class c extends g {

        /* JADX INFO: renamed from: c */
        public final e f914c;

        /* JADX INFO: renamed from: d */
        public final float f915d;

        /* JADX INFO: renamed from: e */
        public final float f916e;

        public c(e eVar, float f10, float f11) {
            this.f914c = eVar;
            this.f915d = f10;
            this.f916e = f11;
        }

        @Override // ag.C0220n.g
        /* JADX INFO: renamed from: a */
        public void mo1101a(Matrix matrix, C21246a c21246a, int i10, Canvas canvas) {
            RectF rectF = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, (float) Math.hypot(this.f914c.f925c - this.f916e, this.f914c.f924b - this.f915d), LlmConfig.TEMPERATURE_MIN);
            this.f928a.set(matrix);
            this.f928a.preTranslate(this.f915d, this.f916e);
            this.f928a.preRotate(m1102c());
            c21246a.m99064b(canvas, this.f928a, rectF, i10);
        }

        /* JADX INFO: renamed from: c */
        public float m1102c() {
            return (float) Math.toDegrees(Math.atan((this.f914c.f925c - this.f916e) / (this.f914c.f924b - this.f915d)));
        }
    }

    /* JADX INFO: renamed from: ag.n$d */
    public static class d extends f {

        /* JADX INFO: renamed from: h */
        public static final RectF f917h = new RectF();

        /* JADX INFO: renamed from: b */
        @Deprecated
        public float f918b;

        /* JADX INFO: renamed from: c */
        @Deprecated
        public float f919c;

        /* JADX INFO: renamed from: d */
        @Deprecated
        public float f920d;

        /* JADX INFO: renamed from: e */
        @Deprecated
        public float f921e;

        /* JADX INFO: renamed from: f */
        @Deprecated
        public float f922f;

        /* JADX INFO: renamed from: g */
        @Deprecated
        public float f923g;

        public d(float f10, float f11, float f12, float f13) {
            m1119q(f10);
            m1123u(f11);
            m1120r(f12);
            m1118p(f13);
        }

        @Override // ag.C0220n.f
        /* JADX INFO: renamed from: a */
        public void mo1111a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f926a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f917h;
            rectF.set(m1113k(), m1117o(), m1114l(), m1112j());
            path.arcTo(rectF, m1115m(), m1116n(), false);
            path.transform(matrix);
        }

        /* JADX INFO: renamed from: j */
        public final float m1112j() {
            return this.f921e;
        }

        /* JADX INFO: renamed from: k */
        public final float m1113k() {
            return this.f918b;
        }

        /* JADX INFO: renamed from: l */
        public final float m1114l() {
            return this.f920d;
        }

        /* JADX INFO: renamed from: m */
        public final float m1115m() {
            return this.f922f;
        }

        /* JADX INFO: renamed from: n */
        public final float m1116n() {
            return this.f923g;
        }

        /* JADX INFO: renamed from: o */
        public final float m1117o() {
            return this.f919c;
        }

        /* JADX INFO: renamed from: p */
        public final void m1118p(float f10) {
            this.f921e = f10;
        }

        /* JADX INFO: renamed from: q */
        public final void m1119q(float f10) {
            this.f918b = f10;
        }

        /* JADX INFO: renamed from: r */
        public final void m1120r(float f10) {
            this.f920d = f10;
        }

        /* JADX INFO: renamed from: s */
        public final void m1121s(float f10) {
            this.f922f = f10;
        }

        /* JADX INFO: renamed from: t */
        public final void m1122t(float f10) {
            this.f923g = f10;
        }

        /* JADX INFO: renamed from: u */
        public final void m1123u(float f10) {
            this.f919c = f10;
        }
    }

    /* JADX INFO: renamed from: ag.n$e */
    public static class e extends f {

        /* JADX INFO: renamed from: b */
        public float f924b;

        /* JADX INFO: renamed from: c */
        public float f925c;

        @Override // ag.C0220n.f
        /* JADX INFO: renamed from: a */
        public void mo1111a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f926a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f924b, this.f925c);
            path.transform(matrix);
        }
    }

    /* JADX INFO: renamed from: ag.n$f */
    public static abstract class f {

        /* JADX INFO: renamed from: a */
        public final Matrix f926a = new Matrix();

        /* JADX INFO: renamed from: a */
        public abstract void mo1111a(Matrix matrix, Path path);
    }

    /* JADX INFO: renamed from: ag.n$g */
    public static abstract class g {

        /* JADX INFO: renamed from: b */
        public static final Matrix f927b = new Matrix();

        /* JADX INFO: renamed from: a */
        public final Matrix f928a = new Matrix();

        /* JADX INFO: renamed from: a */
        public abstract void mo1101a(Matrix matrix, C21246a c21246a, int i10, Canvas canvas);

        /* JADX INFO: renamed from: b */
        public final void m1128b(C21246a c21246a, int i10, Canvas canvas) {
            mo1101a(f927b, c21246a, i10, canvas);
        }
    }

    public C0220n() {
        m1093n(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: a */
    public void m1080a(float f10, float f11, float f12, float f13, float f14, float f15) {
        d dVar = new d(f10, f11, f12, f13);
        dVar.m1121s(f14);
        dVar.m1122t(f15);
        this.f907g.add(dVar);
        b bVar = new b(dVar);
        float f16 = f14 + f15;
        boolean z10 = f15 < LlmConfig.TEMPERATURE_MIN;
        if (z10) {
            f14 = (f14 + 180.0f) % 360.0f;
        }
        m1082c(bVar, f14, z10 ? (180.0f + f16) % 360.0f : f16);
        double d10 = f16;
        m1097r(((f10 + f12) * 0.5f) + (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))));
        m1098s(((f11 + f13) * 0.5f) + (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))));
    }

    /* JADX INFO: renamed from: b */
    public final void m1081b(float f10) {
        if (m1086g() == f10) {
            return;
        }
        float fM1086g = ((f10 - m1086g()) + 360.0f) % 360.0f;
        if (fM1086g > 180.0f) {
            return;
        }
        d dVar = new d(m1088i(), m1089j(), m1088i(), m1089j());
        dVar.m1121s(m1086g());
        dVar.m1122t(fM1086g);
        this.f908h.add(new b(dVar));
        m1095p(f10);
    }

    /* JADX INFO: renamed from: c */
    public final void m1082c(g gVar, float f10, float f11) {
        m1081b(f10);
        this.f908h.add(gVar);
        m1095p(f11);
    }

    /* JADX INFO: renamed from: d */
    public void m1083d(Matrix matrix, Path path) {
        int size = this.f907g.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f907g.get(i10).mo1111a(matrix, path);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m1084e() {
        return this.f909i;
    }

    /* JADX INFO: renamed from: f */
    public g m1085f(Matrix matrix) {
        m1081b(m1087h());
        return new a(new ArrayList(this.f908h), new Matrix(matrix));
    }

    /* JADX INFO: renamed from: g */
    public final float m1086g() {
        return this.f905e;
    }

    /* JADX INFO: renamed from: h */
    public final float m1087h() {
        return this.f906f;
    }

    /* JADX INFO: renamed from: i */
    public float m1088i() {
        return this.f903c;
    }

    /* JADX INFO: renamed from: j */
    public float m1089j() {
        return this.f904d;
    }

    /* JADX INFO: renamed from: k */
    public float m1090k() {
        return this.f901a;
    }

    /* JADX INFO: renamed from: l */
    public float m1091l() {
        return this.f902b;
    }

    /* JADX INFO: renamed from: m */
    public void m1092m(float f10, float f11) {
        e eVar = new e();
        eVar.f924b = f10;
        eVar.f925c = f11;
        this.f907g.add(eVar);
        c cVar = new c(eVar, m1088i(), m1089j());
        m1082c(cVar, cVar.m1102c() + 270.0f, cVar.m1102c() + 270.0f);
        m1097r(f10);
        m1098s(f11);
    }

    /* JADX INFO: renamed from: n */
    public void m1093n(float f10, float f11) {
        m1094o(f10, f11, 270.0f, LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: o */
    public void m1094o(float f10, float f11, float f12, float f13) {
        m1099t(f10);
        m1100u(f11);
        m1097r(f10);
        m1098s(f11);
        m1095p(f12);
        m1096q((f12 + f13) % 360.0f);
        this.f907g.clear();
        this.f908h.clear();
        this.f909i = false;
    }

    /* JADX INFO: renamed from: p */
    public final void m1095p(float f10) {
        this.f905e = f10;
    }

    /* JADX INFO: renamed from: q */
    public final void m1096q(float f10) {
        this.f906f = f10;
    }

    /* JADX INFO: renamed from: r */
    public final void m1097r(float f10) {
        this.f903c = f10;
    }

    /* JADX INFO: renamed from: s */
    public final void m1098s(float f10) {
        this.f904d = f10;
    }

    /* JADX INFO: renamed from: t */
    public final void m1099t(float f10) {
        this.f901a = f10;
    }

    /* JADX INFO: renamed from: u */
    public final void m1100u(float f10) {
        this.f902b = f10;
    }
}
