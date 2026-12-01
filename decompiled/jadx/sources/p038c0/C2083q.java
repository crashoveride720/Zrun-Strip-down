package p038c0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import com.baidu.p055ar.C3091e0;
import com.zijun.voicelib.llm.LlmConfig;
import p630t1.C18595i;

/* JADX INFO: renamed from: c0.q */
/* JADX INFO: loaded from: classes.dex */
public class C2083q {

    /* JADX INFO: renamed from: a */
    public static final RectF f9556a = new RectF(-1.0f, -1.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: a */
    public static float m8937a(float f10, float f11, float f12, float f13) {
        float f14 = (f10 * f12) + (f11 * f13);
        float f15 = (f10 * f13) - (f11 * f12);
        double dSqrt = Math.sqrt((f10 * f10) + (f11 * f11)) * Math.sqrt((f12 * f12) + (f13 * f13));
        return (float) Math.toDegrees(Math.atan2(((double) f15) / dSqrt, ((double) f14) / dSqrt));
    }

    /* JADX INFO: renamed from: b */
    public static Matrix m8938b(Rect rect) {
        return m8939c(new RectF(rect));
    }

    /* JADX INFO: renamed from: c */
    public static Matrix m8939c(RectF rectF) {
        Matrix matrix = new Matrix();
        matrix.setRectToRect(f9556a, rectF, Matrix.ScaleToFit.FILL);
        return matrix;
    }

    /* JADX INFO: renamed from: d */
    public static Matrix m8940d(RectF rectF, RectF rectF2, int i10) {
        return m8941e(rectF, rectF2, i10, false);
    }

    /* JADX INFO: renamed from: e */
    public static Matrix m8941e(RectF rectF, RectF rectF2, int i10, boolean z10) {
        Matrix matrix = new Matrix();
        matrix.setRectToRect(rectF, f9556a, Matrix.ScaleToFit.FILL);
        matrix.postRotate(i10);
        if (z10) {
            matrix.postScale(-1.0f, 1.0f);
        }
        matrix.postConcat(m8939c(rectF2));
        return matrix;
    }

    /* JADX INFO: renamed from: f */
    public static Size m8942f(Rect rect, int i10) {
        return m8951o(m8949m(rect), i10);
    }

    /* JADX INFO: renamed from: g */
    public static int m8943g(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        return m8957u((int) Math.round(Math.atan2(fArr[3], fArr[0]) * 57.29577951308232d));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m8944h(Rect rect, Size size) {
        return (rect.left == 0 && rect.top == 0 && rect.width() == size.getWidth() && rect.height() == size.getHeight()) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m8945i(int i10) {
        if (i10 == 90 || i10 == 270) {
            return true;
        }
        if (i10 == 0 || i10 == 180) {
            return false;
        }
        C3091e0.m13616a("Invalid rotation degrees: ", i10);
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m8946j(Size size, Size size2) {
        return m8947k(size, false, size2, false);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m8947k(Size size, boolean z10, Size size2, boolean z11) {
        float width;
        float width2;
        float width3;
        float f10;
        if (z10) {
            width = size.getWidth() / size.getHeight();
            width2 = width;
        } else {
            width = (size.getWidth() + 1.0f) / (size.getHeight() - 1.0f);
            width2 = (size.getWidth() - 1.0f) / (size.getHeight() + 1.0f);
        }
        if (z11) {
            width3 = size2.getWidth() / size2.getHeight();
            f10 = width3;
        } else {
            float width4 = (size2.getWidth() + 1.0f) / (size2.getHeight() - 1.0f);
            width3 = (size2.getWidth() - 1.0f) / (size2.getHeight() + 1.0f);
            f10 = width4;
        }
        return width >= width3 && f10 >= width2;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m8948l(Matrix matrix) {
        float[] fArr = {LlmConfig.TEMPERATURE_MIN, 1.0f, 1.0f, LlmConfig.TEMPERATURE_MIN};
        matrix.mapVectors(fArr);
        return m8937a(fArr[0], fArr[1], fArr[2], fArr[3]) > LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: m */
    public static Size m8949m(Rect rect) {
        return new Size(rect.width(), rect.height());
    }

    /* JADX INFO: renamed from: n */
    public static Size m8950n(Size size) {
        return new Size(size.getHeight(), size.getWidth());
    }

    /* JADX INFO: renamed from: o */
    public static Size m8951o(Size size, int i10) {
        C18595i.m90002b(i10 % 90 == 0, "Invalid rotation degrees: " + i10);
        return m8945i(m8957u(i10)) ? m8950n(size) : size;
    }

    /* JADX INFO: renamed from: p */
    public static Rect m8952p(Size size) {
        return m8953q(size, 0, 0);
    }

    /* JADX INFO: renamed from: q */
    public static Rect m8953q(Size size, int i10, int i11) {
        return new Rect(i10, i11, size.getWidth() + i10, size.getHeight() + i11);
    }

    /* JADX INFO: renamed from: r */
    public static RectF m8954r(Size size) {
        return m8955s(size, 0, 0);
    }

    /* JADX INFO: renamed from: s */
    public static RectF m8955s(Size size, int i10, int i11) {
        return new RectF(i10, i11, i10 + size.getWidth(), i11 + size.getHeight());
    }

    /* JADX INFO: renamed from: t */
    public static Matrix m8956t(Matrix matrix, Rect rect) {
        Matrix matrix2 = new Matrix(matrix);
        matrix2.postTranslate(-rect.left, -rect.top);
        return matrix2;
    }

    /* JADX INFO: renamed from: u */
    public static int m8957u(int i10) {
        return ((i10 % 360) + 360) % 360;
    }
}
