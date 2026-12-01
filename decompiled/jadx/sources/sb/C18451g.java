package sb;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import p513ob.InterfaceC16737e;

/* JADX INFO: renamed from: sb.g */
/* JADX INFO: loaded from: classes3.dex */
public class C18451g {

    /* JADX INFO: renamed from: c */
    public C18454j f94091c;

    /* JADX INFO: renamed from: a */
    public Matrix f94089a = new Matrix();

    /* JADX INFO: renamed from: b */
    public Matrix f94090b = new Matrix();

    /* JADX INFO: renamed from: d */
    public float[] f94092d = new float[1];

    /* JADX INFO: renamed from: e */
    public float[] f94093e = new float[1];

    /* JADX INFO: renamed from: f */
    public float[] f94094f = new float[1];

    /* JADX INFO: renamed from: g */
    public float[] f94095g = new float[1];

    /* JADX INFO: renamed from: h */
    public Matrix f94096h = new Matrix();

    /* JADX INFO: renamed from: i */
    public float[] f94097i = new float[2];

    /* JADX INFO: renamed from: j */
    public Matrix f94098j = new Matrix();

    /* JADX INFO: renamed from: k */
    public Matrix f94099k = new Matrix();

    public C18451g(C18454j c18454j) {
        this.f94091c = c18454j;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.github.mikephil.charting.data.Entry, kb.e] */
    /* JADX INFO: renamed from: a */
    public float[] m89503a(InterfaceC16737e interfaceC16737e, float f10, float f11, int i10, int i11) {
        int i12 = (((int) ((i11 - i10) * f10)) + 1) * 2;
        if (this.f94094f.length != i12) {
            this.f94094f = new float[i12];
        }
        float[] fArr = this.f94094f;
        for (int i13 = 0; i13 < i12; i13 += 2) {
            ?? Mo79100s = interfaceC16737e.mo79100s((i13 / 2) + i10);
            if (Mo79100s != 0) {
                fArr[i13] = Mo79100s.getX();
                fArr[i13 + 1] = Mo79100s.getY() * f11;
            } else {
                fArr[i13] = 0.0f;
                fArr[i13 + 1] = 0.0f;
            }
        }
        m89505c().mapPoints(fArr);
        return fArr;
    }

    /* JADX INFO: renamed from: b */
    public C18448d m89504b(float f10, float f11) {
        float[] fArr = this.f94097i;
        fArr[0] = f10;
        fArr[1] = f11;
        m89510h(fArr);
        float[] fArr2 = this.f94097i;
        return C18448d.m89487b(fArr2[0], fArr2[1]);
    }

    /* JADX INFO: renamed from: c */
    public Matrix m89505c() {
        this.f94098j.set(this.f94089a);
        this.f94098j.postConcat(this.f94091c.f94113a);
        this.f94098j.postConcat(this.f94090b);
        return this.f94098j;
    }

    /* JADX INFO: renamed from: d */
    public C18448d m89506d(float f10, float f11) {
        C18448d c18448dM89487b = C18448d.m89487b(0.0d, 0.0d);
        m89507e(f10, f11, c18448dM89487b);
        return c18448dM89487b;
    }

    /* JADX INFO: renamed from: e */
    public void m89507e(float f10, float f11, C18448d c18448d) {
        float[] fArr = this.f94097i;
        fArr[0] = f10;
        fArr[1] = f11;
        m89509g(fArr);
        float[] fArr2 = this.f94097i;
        c18448d.f94074c = fArr2[0];
        c18448d.f94075d = fArr2[1];
    }

    /* JADX INFO: renamed from: f */
    public void m89508f(Path path) {
        path.transform(this.f94089a);
        path.transform(this.f94091c.m89575p());
        path.transform(this.f94090b);
    }

    /* JADX INFO: renamed from: g */
    public void m89509g(float[] fArr) {
        Matrix matrix = this.f94096h;
        matrix.reset();
        this.f94090b.invert(matrix);
        matrix.mapPoints(fArr);
        this.f94091c.m89575p().invert(matrix);
        matrix.mapPoints(fArr);
        this.f94089a.invert(matrix);
        matrix.mapPoints(fArr);
    }

    /* JADX INFO: renamed from: h */
    public void m89510h(float[] fArr) {
        this.f94089a.mapPoints(fArr);
        this.f94091c.m89575p().mapPoints(fArr);
        this.f94090b.mapPoints(fArr);
    }

    /* JADX INFO: renamed from: i */
    public void mo89511i(boolean z10) {
        this.f94090b.reset();
        Matrix matrix = this.f94090b;
        if (!z10) {
            matrix.postTranslate(this.f94091c.m89547F(), this.f94091c.m89571l() - this.f94091c.m89546E());
        } else {
            matrix.setTranslate(this.f94091c.m89547F(), -this.f94091c.m89549H());
            this.f94090b.postScale(1.0f, -1.0f);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m89512j(float f10, float f11, float f12, float f13) {
        float fM89570k = this.f94091c.m89570k() / f11;
        float fM89566g = this.f94091c.m89566g() / f12;
        if (Float.isInfinite(fM89570k)) {
            fM89570k = 0.0f;
        }
        if (Float.isInfinite(fM89566g)) {
            fM89566g = 0.0f;
        }
        this.f94089a.reset();
        this.f94089a.postTranslate(-f10, -f13);
        this.f94089a.postScale(fM89570k, -fM89566g);
    }

    /* JADX INFO: renamed from: k */
    public void m89513k(RectF rectF, float f10) {
        rectF.top *= f10;
        rectF.bottom *= f10;
        this.f94089a.mapRect(rectF);
        this.f94091c.m89575p().mapRect(rectF);
        this.f94090b.mapRect(rectF);
    }

    /* JADX INFO: renamed from: l */
    public void m89514l(RectF rectF, float f10) {
        rectF.left *= f10;
        rectF.right *= f10;
        this.f94089a.mapRect(rectF);
        this.f94091c.m89575p().mapRect(rectF);
        this.f94090b.mapRect(rectF);
    }

    /* JADX INFO: renamed from: m */
    public void m89515m(RectF rectF) {
        this.f94089a.mapRect(rectF);
        this.f94091c.m89575p().mapRect(rectF);
        this.f94090b.mapRect(rectF);
    }
}
