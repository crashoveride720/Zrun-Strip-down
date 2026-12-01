package ag;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: ag.m */
/* JADX INFO: loaded from: classes4.dex */
public class C0219m {

    /* JADX INFO: renamed from: a */
    public final C0220n[] f883a = new C0220n[4];

    /* JADX INFO: renamed from: b */
    public final Matrix[] f884b = new Matrix[4];

    /* JADX INFO: renamed from: c */
    public final Matrix[] f885c = new Matrix[4];

    /* JADX INFO: renamed from: d */
    public final PointF f886d = new PointF();

    /* JADX INFO: renamed from: e */
    public final Path f887e = new Path();

    /* JADX INFO: renamed from: f */
    public final Path f888f = new Path();

    /* JADX INFO: renamed from: g */
    public final C0220n f889g = new C0220n();

    /* JADX INFO: renamed from: h */
    public final float[] f890h = new float[2];

    /* JADX INFO: renamed from: i */
    public final float[] f891i = new float[2];

    /* JADX INFO: renamed from: j */
    public final Path f892j = new Path();

    /* JADX INFO: renamed from: k */
    public final Path f893k = new Path();

    /* JADX INFO: renamed from: l */
    public boolean f894l = true;

    /* JADX INFO: renamed from: ag.m$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C0219m f895a = new C0219m();
    }

    /* JADX INFO: renamed from: ag.m$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo999a(C0220n c0220n, Matrix matrix, int i10);

        /* JADX INFO: renamed from: b */
        void mo1000b(C0220n c0220n, Matrix matrix, int i10);
    }

    /* JADX INFO: renamed from: ag.m$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final C0218l f896a;

        /* JADX INFO: renamed from: b */
        public final Path f897b;

        /* JADX INFO: renamed from: c */
        public final RectF f898c;

        /* JADX INFO: renamed from: d */
        public final b f899d;

        /* JADX INFO: renamed from: e */
        public final float f900e;

        public c(C0218l c0218l, float f10, RectF rectF, b bVar, Path path) {
            this.f899d = bVar;
            this.f896a = c0218l;
            this.f900e = f10;
            this.f898c = rectF;
            this.f897b = path;
        }
    }

    public C0219m() {
        for (int i10 = 0; i10 < 4; i10++) {
            this.f883a[i10] = new C0220n();
            this.f884b[i10] = new Matrix();
            this.f885c[i10] = new Matrix();
        }
    }

    /* JADX INFO: renamed from: k */
    public static C0219m m1066k() {
        return a.f895a;
    }

    /* JADX INFO: renamed from: a */
    public final float m1067a(int i10) {
        return ((i10 + 1) % 4) * 90;
    }

    /* JADX INFO: renamed from: b */
    public final void m1068b(c cVar, int i10) {
        this.f890h[0] = this.f883a[i10].m1090k();
        this.f890h[1] = this.f883a[i10].m1091l();
        this.f884b[i10].mapPoints(this.f890h);
        if (i10 == 0) {
            Path path = cVar.f897b;
            float[] fArr = this.f890h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.f897b;
            float[] fArr2 = this.f890h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f883a[i10].m1083d(this.f884b[i10], cVar.f897b);
        b bVar = cVar.f899d;
        if (bVar != null) {
            bVar.mo1000b(this.f883a[i10], this.f884b[i10], i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1069c(c cVar, int i10) {
        int i11 = (i10 + 1) % 4;
        this.f890h[0] = this.f883a[i10].m1088i();
        this.f890h[1] = this.f883a[i10].m1089j();
        this.f884b[i10].mapPoints(this.f890h);
        this.f891i[0] = this.f883a[i11].m1090k();
        this.f891i[1] = this.f883a[i11].m1091l();
        this.f884b[i11].mapPoints(this.f891i);
        float[] fArr = this.f890h;
        float f10 = fArr[0];
        float[] fArr2 = this.f891i;
        float fMax = Math.max(((float) Math.hypot(f10 - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, LlmConfig.TEMPERATURE_MIN);
        float fM1075i = m1075i(cVar.f898c, i10);
        this.f889g.m1093n(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        C0213g c0213gM1076j = m1076j(i10, cVar.f896a);
        c0213gM1076j.mo933b(fMax, fM1075i, cVar.f900e, this.f889g);
        this.f892j.reset();
        this.f889g.m1083d(this.f885c[i10], this.f892j);
        if (this.f894l && (c0213gM1076j.m932a() || m1077l(this.f892j, i10) || m1077l(this.f892j, i11))) {
            Path path = this.f892j;
            path.op(path, this.f888f, Path.Op.DIFFERENCE);
            this.f890h[0] = this.f889g.m1090k();
            this.f890h[1] = this.f889g.m1091l();
            this.f885c[i10].mapPoints(this.f890h);
            Path path2 = this.f887e;
            float[] fArr3 = this.f890h;
            path2.moveTo(fArr3[0], fArr3[1]);
            this.f889g.m1083d(this.f885c[i10], this.f887e);
        } else {
            this.f889g.m1083d(this.f885c[i10], cVar.f897b);
        }
        b bVar = cVar.f899d;
        if (bVar != null) {
            bVar.mo999a(this.f889g, this.f885c[i10], i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m1070d(C0218l c0218l, float f10, RectF rectF, b bVar, Path path) {
        path.rewind();
        this.f887e.rewind();
        this.f888f.rewind();
        this.f888f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(c0218l, f10, rectF, bVar, path);
        for (int i10 = 0; i10 < 4; i10++) {
            m1078m(cVar, i10);
            m1079n(i10);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            m1068b(cVar, i11);
            m1069c(cVar, i11);
        }
        path.close();
        this.f887e.close();
        if (this.f887e.isEmpty()) {
            return;
        }
        path.op(this.f887e, Path.Op.UNION);
    }

    /* JADX INFO: renamed from: e */
    public void m1071e(C0218l c0218l, float f10, RectF rectF, Path path) {
        m1070d(c0218l, f10, rectF, null, path);
    }

    /* JADX INFO: renamed from: f */
    public final void m1072f(int i10, RectF rectF, PointF pointF) {
        if (i10 == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i10 == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i10 != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC0210d m1073g(int i10, C0218l c0218l) {
        if (i10 == 1) {
            return c0218l.m1021l();
        }
        if (i10 != 2) {
            return i10 != 3 ? c0218l.m1028t() : c0218l.m1026r();
        }
        return c0218l.m1019j();
    }

    /* JADX INFO: renamed from: h */
    public final C0211e m1074h(int i10, C0218l c0218l) {
        if (i10 == 1) {
            return c0218l.m1020k();
        }
        if (i10 != 2) {
            return i10 != 3 ? c0218l.m1027s() : c0218l.m1025q();
        }
        return c0218l.m1018i();
    }

    /* JADX INFO: renamed from: i */
    public final float m1075i(RectF rectF, int i10) {
        float[] fArr = this.f890h;
        C0220n c0220n = this.f883a[i10];
        fArr[0] = c0220n.f903c;
        fArr[1] = c0220n.f904d;
        this.f884b[i10].mapPoints(fArr);
        return (i10 == 1 || i10 == 3) ? Math.abs(rectF.centerX() - this.f890h[0]) : Math.abs(rectF.centerY() - this.f890h[1]);
    }

    /* JADX INFO: renamed from: j */
    public final C0213g m1076j(int i10, C0218l c0218l) {
        if (i10 == 1) {
            return c0218l.m1017h();
        }
        if (i10 != 2) {
            return i10 != 3 ? c0218l.m1023o() : c0218l.m1024p();
        }
        return c0218l.m1022n();
    }

    /* JADX INFO: renamed from: l */
    public final boolean m1077l(Path path, int i10) {
        this.f893k.reset();
        this.f883a[i10].m1083d(this.f884b[i10], this.f893k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f893k.computeBounds(rectF, true);
        path.op(this.f893k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    /* JADX INFO: renamed from: m */
    public final void m1078m(c cVar, int i10) {
        m1074h(i10, cVar.f896a).m931b(this.f883a[i10], 90.0f, cVar.f900e, cVar.f898c, m1073g(i10, cVar.f896a));
        float fM1067a = m1067a(i10);
        this.f884b[i10].reset();
        m1072f(i10, cVar.f898c, this.f886d);
        Matrix matrix = this.f884b[i10];
        PointF pointF = this.f886d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f884b[i10].preRotate(fM1067a);
    }

    /* JADX INFO: renamed from: n */
    public final void m1079n(int i10) {
        this.f890h[0] = this.f883a[i10].m1088i();
        this.f890h[1] = this.f883a[i10].m1089j();
        this.f884b[i10].mapPoints(this.f890h);
        float fM1067a = m1067a(i10);
        this.f885c[i10].reset();
        Matrix matrix = this.f885c[i10];
        float[] fArr = this.f890h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f885c[i10].preRotate(fM1067a);
    }
}
