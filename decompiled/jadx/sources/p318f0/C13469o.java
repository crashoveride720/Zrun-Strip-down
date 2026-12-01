package p318f0;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Rational;
import com.google.gson.C10590a;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;
import java.util.Map;
import p022b0.AbstractC1418s2;
import p401j0.C14711b;
import p630t1.C18595i;
import p742y.AbstractC20312j2;

/* JADX INFO: renamed from: f0.o */
/* JADX INFO: loaded from: classes.dex */
public class C13469o {
    /* JADX INFO: renamed from: a */
    public static Map<AbstractC20312j2, Rect> m72097a(Rect rect, boolean z10, Rational rational, int i10, int i11, int i12, Map<AbstractC20312j2, AbstractC1418s2> map) {
        C18595i.m90002b(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        HashMap map2 = new HashMap();
        RectF rectF2 = new RectF(rect);
        for (Map.Entry<AbstractC20312j2, AbstractC1418s2> entry : map.entrySet()) {
            Matrix matrix = new Matrix();
            RectF rectF3 = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, entry.getValue().mo7358e().getWidth(), entry.getValue().mo7358e().getHeight());
            matrix.setRectToRect(rectF3, rectF, Matrix.ScaleToFit.CENTER);
            map2.put(entry.getKey(), matrix);
            RectF rectF4 = new RectF();
            matrix.mapRect(rectF4, rectF3);
            rectF2.intersect(rectF4);
        }
        RectF rectFM72103g = m72103g(rectF2, C14711b.m76405g(i10, rational), i11, z10, i12, i10);
        HashMap map3 = new HashMap();
        RectF rectF5 = new RectF();
        Matrix matrix2 = new Matrix();
        for (Map.Entry entry2 : map2.entrySet()) {
            ((Matrix) entry2.getValue()).invert(matrix2);
            matrix2.mapRect(rectF5, rectFM72103g);
            Rect rect2 = new Rect();
            rectF5.round(rect2);
            map3.put((AbstractC20312j2) entry2.getKey(), rect2);
        }
        return map3;
    }

    /* JADX INFO: renamed from: b */
    public static RectF m72098b(boolean z10, int i10, RectF rectF, RectF rectF2) {
        boolean z11 = false;
        boolean z12 = i10 == 0 && !z10;
        boolean z13 = i10 == 90 && z10;
        if (z12 || z13) {
            return rectF2;
        }
        boolean z14 = i10 == 0 && z10;
        boolean z15 = i10 == 270 && !z10;
        if (z14 || z15) {
            return m72099c(rectF2, rectF.centerX());
        }
        boolean z16 = i10 == 90 && !z10;
        boolean z17 = i10 == 180 && z10;
        if (z16 || z17) {
            return m72100d(rectF2, rectF.centerY());
        }
        boolean z18 = i10 == 180 && !z10;
        if (i10 == 270 && z10) {
            z11 = true;
        }
        if (z18 || z11) {
            return m72099c(m72100d(rectF2, rectF.centerY()), rectF.centerX());
        }
        throw new IllegalArgumentException("Invalid argument: mirrored " + z10 + " rotation " + i10);
    }

    /* JADX INFO: renamed from: c */
    public static RectF m72099c(RectF rectF, float f10) {
        return new RectF(m72101e(rectF.right, f10), rectF.top, m72101e(rectF.left, f10), rectF.bottom);
    }

    /* JADX INFO: renamed from: d */
    public static RectF m72100d(RectF rectF, float f10) {
        return new RectF(rectF.left, m72102f(rectF.bottom, f10), rectF.right, m72102f(rectF.top, f10));
    }

    /* JADX INFO: renamed from: e */
    public static float m72101e(float f10, float f11) {
        return (f11 + f11) - f10;
    }

    /* JADX INFO: renamed from: f */
    public static float m72102f(float f10, float f11) {
        return (f11 + f11) - f10;
    }

    @SuppressLint({"SwitchIntDef"})
    /* JADX INFO: renamed from: g */
    public static RectF m72103g(RectF rectF, Rational rational, int i10, boolean z10, int i11, int i12) {
        if (i10 == 3) {
            return rectF;
        }
        Matrix matrix = new Matrix();
        RectF rectF2 = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, rational.getNumerator(), rational.getDenominator());
        if (i10 == 0) {
            matrix.setRectToRect(rectF2, rectF, Matrix.ScaleToFit.START);
        } else if (i10 == 1) {
            matrix.setRectToRect(rectF2, rectF, Matrix.ScaleToFit.CENTER);
        } else {
            if (i10 != 2) {
                C10590a.m61652a("Unexpected scale type: ", i10);
                return null;
            }
            matrix.setRectToRect(rectF2, rectF, Matrix.ScaleToFit.END);
        }
        RectF rectF3 = new RectF();
        matrix.mapRect(rectF3, rectF2);
        return m72098b(m72104h(z10, i11), i12, rectF, rectF3);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m72104h(boolean z10, int i10) {
        return z10 ^ (i10 == 1);
    }
}
