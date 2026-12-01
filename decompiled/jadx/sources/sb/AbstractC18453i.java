package sb;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.p259uc.crashsdk.export.CrashStatKey;
import com.zijun.voicelib.llm.LlmConfig;
import lb.AbstractC15676e;
import lb.C15674c;
import okhttp3.internal.http2.Http2Connection;

/* JADX INFO: renamed from: sb.i */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC18453i {

    /* JADX INFO: renamed from: a */
    public static DisplayMetrics f94100a = null;

    /* JADX INFO: renamed from: b */
    public static int f94101b = 50;

    /* JADX INFO: renamed from: c */
    public static int f94102c = 8000;

    /* JADX INFO: renamed from: d */
    public static final double f94103d = Double.longBitsToDouble(1);

    /* JADX INFO: renamed from: e */
    public static final float f94104e = Float.intBitsToFloat(1);

    /* JADX INFO: renamed from: f */
    public static Rect f94105f = new Rect();

    /* JADX INFO: renamed from: g */
    public static Paint.FontMetrics f94106g = new Paint.FontMetrics();

    /* JADX INFO: renamed from: h */
    public static Rect f94107h = new Rect();

    /* JADX INFO: renamed from: i */
    public static final int[] f94108i = {1, 10, 100, 1000, 10000, ComplexPt.TEN_THOUSAND, CrashStatKey.STATS_REPORT_FINISHED, 10000000, 100000000, Http2Connection.DEGRADED_PONG_TIMEOUT_NS};

    /* JADX INFO: renamed from: j */
    public static AbstractC15676e f94109j = m89523h();

    /* JADX INFO: renamed from: k */
    public static Rect f94110k = new Rect();

    /* JADX INFO: renamed from: l */
    public static Rect f94111l = new Rect();

    /* JADX INFO: renamed from: m */
    public static Paint.FontMetrics f94112m = new Paint.FontMetrics();

    /* JADX INFO: renamed from: a */
    public static int m89516a(Paint paint, String str) {
        Rect rect = f94105f;
        rect.set(0, 0, 0, 0);
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.height();
    }

    /* JADX INFO: renamed from: b */
    public static C18446b m89517b(Paint paint, String str) {
        C18446b c18446bM89484b = C18446b.m89484b(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        m89518c(paint, str, c18446bM89484b);
        return c18446bM89484b;
    }

    /* JADX INFO: renamed from: c */
    public static void m89518c(Paint paint, String str, C18446b c18446b) {
        Rect rect = f94107h;
        rect.set(0, 0, 0, 0);
        paint.getTextBounds(str, 0, str.length(), rect);
        c18446b.f94071c = rect.width();
        c18446b.f94072d = rect.height();
    }

    /* JADX INFO: renamed from: d */
    public static int m89519d(Paint paint, String str) {
        return (int) paint.measureText(str);
    }

    /* JADX INFO: renamed from: e */
    public static float m89520e(float f10) {
        DisplayMetrics displayMetrics = f94100a;
        if (displayMetrics != null) {
            return f10 * displayMetrics.density;
        }
        Log.e("MPChartLib-Utils", "Utils NOT INITIALIZED. You need to call Utils.init(...) at least once before calling Utils.convertDpToPixel(...). Otherwise conversion does not take place.");
        return f10;
    }

    /* JADX INFO: renamed from: f */
    public static void m89521f(Canvas canvas, Drawable drawable, int i10, int i11, int i12, int i13) {
        C18449e c18449eM89489b = C18449e.m89489b();
        c18449eM89489b.f94078c = i10 - (i12 / 2);
        c18449eM89489b.f94079d = i11 - (i13 / 2);
        drawable.copyBounds(f94110k);
        Rect rect = f94110k;
        int i14 = rect.left;
        int i15 = rect.top;
        drawable.setBounds(i14, i15, i14 + i12, i12 + i15);
        int iSave = canvas.save();
        canvas.translate(c18449eM89489b.f94078c, c18449eM89489b.f94079d);
        drawable.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: g */
    public static void m89522g(Canvas canvas, String str, float f10, float f11, Paint paint, C18449e c18449e, float f12) {
        float fontMetrics = paint.getFontMetrics(f94112m);
        paint.getTextBounds(str, 0, str.length(), f94111l);
        float fWidth = LlmConfig.TEMPERATURE_MIN - f94111l.left;
        float f13 = (-f94112m.ascent) + LlmConfig.TEMPERATURE_MIN;
        Paint.Align textAlign = paint.getTextAlign();
        paint.setTextAlign(Paint.Align.LEFT);
        if (f12 != LlmConfig.TEMPERATURE_MIN) {
            float fWidth2 = fWidth - (f94111l.width() * 0.5f);
            float f14 = f13 - (fontMetrics * 0.5f);
            if (c18449e.f94078c != 0.5f || c18449e.f94079d != 0.5f) {
                C18446b c18446bM89535t = m89535t(f94111l.width(), fontMetrics, f12);
                f10 -= c18446bM89535t.f94071c * (c18449e.f94078c - 0.5f);
                f11 -= c18446bM89535t.f94072d * (c18449e.f94079d - 0.5f);
                C18446b.m89485c(c18446bM89535t);
            }
            canvas.save();
            canvas.translate(f10, f11);
            canvas.rotate(f12);
            canvas.drawText(str, fWidth2, f14, paint);
            canvas.restore();
        } else {
            if (c18449e.f94078c != LlmConfig.TEMPERATURE_MIN || c18449e.f94079d != LlmConfig.TEMPERATURE_MIN) {
                fWidth -= f94111l.width() * c18449e.f94078c;
                f13 -= fontMetrics * c18449e.f94079d;
            }
            canvas.drawText(str, fWidth + f10, f13 + f11, paint);
        }
        paint.setTextAlign(textAlign);
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC15676e m89523h() {
        return new C15674c(1);
    }

    /* JADX INFO: renamed from: i */
    public static int m89524i(float f10) {
        float fM89540y = m89540y(f10);
        if (Float.isInfinite(fM89540y)) {
            return 0;
        }
        return ((int) Math.ceil(-Math.log10(fM89540y))) + 2;
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC15676e m89525j() {
        return f94109j;
    }

    /* JADX INFO: renamed from: k */
    public static float m89526k(Paint paint) {
        return m89527l(paint, f94106g);
    }

    /* JADX INFO: renamed from: l */
    public static float m89527l(Paint paint, Paint.FontMetrics fontMetrics) {
        paint.getFontMetrics(fontMetrics);
        return fontMetrics.descent - fontMetrics.ascent;
    }

    /* JADX INFO: renamed from: m */
    public static float m89528m(Paint paint) {
        return m89529n(paint, f94106g);
    }

    /* JADX INFO: renamed from: n */
    public static float m89529n(Paint paint, Paint.FontMetrics fontMetrics) {
        paint.getFontMetrics(fontMetrics);
        return (fontMetrics.ascent - fontMetrics.top) + fontMetrics.bottom;
    }

    /* JADX INFO: renamed from: o */
    public static int m89530o() {
        return f94102c;
    }

    /* JADX INFO: renamed from: p */
    public static int m89531p() {
        return f94101b;
    }

    /* JADX INFO: renamed from: q */
    public static float m89532q(float f10) {
        while (f10 < LlmConfig.TEMPERATURE_MIN) {
            f10 += 360.0f;
        }
        return f10 % 360.0f;
    }

    /* JADX INFO: renamed from: r */
    public static void m89533r(C18449e c18449e, float f10, float f11, C18449e c18449e2) {
        double d10 = f10;
        double d11 = f11;
        c18449e2.f94078c = (float) (((double) c18449e.f94078c) + (Math.cos(Math.toRadians(d11)) * d10));
        c18449e2.f94079d = (float) (((double) c18449e.f94079d) + (d10 * Math.sin(Math.toRadians(d11))));
    }

    /* JADX INFO: renamed from: s */
    public static int m89534s() {
        return Build.VERSION.SDK_INT;
    }

    /* JADX INFO: renamed from: t */
    public static C18446b m89535t(float f10, float f11, float f12) {
        return m89536u(f10, f11, f12 * 0.017453292f);
    }

    /* JADX INFO: renamed from: u */
    public static C18446b m89536u(float f10, float f11, float f12) {
        double d10 = f12;
        return C18446b.m89484b(Math.abs(((float) Math.cos(d10)) * f10) + Math.abs(((float) Math.sin(d10)) * f11), Math.abs(f10 * ((float) Math.sin(d10))) + Math.abs(f11 * ((float) Math.cos(d10))));
    }

    /* JADX INFO: renamed from: v */
    public static void m89537v(Context context) {
        if (context == null) {
            f94101b = ViewConfiguration.getMinimumFlingVelocity();
            f94102c = ViewConfiguration.getMaximumFlingVelocity();
            Log.e("MPChartLib-Utils", "Utils.init(...) PROVIDED CONTEXT OBJECT IS NULL");
        } else {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            f94101b = viewConfiguration.getScaledMinimumFlingVelocity();
            f94102c = viewConfiguration.getScaledMaximumFlingVelocity();
            f94100a = context.getResources().getDisplayMetrics();
        }
    }

    /* JADX INFO: renamed from: w */
    public static double m89538w(double d10) {
        if (d10 == Double.POSITIVE_INFINITY) {
            return d10;
        }
        double d11 = d10 + 0.0d;
        return Double.longBitsToDouble(Double.doubleToRawLongBits(d11) + (d11 >= 0.0d ? 1L : -1L));
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: x */
    public static void m89539x(View view) {
        view.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: y */
    public static float m89540y(double d10) {
        if (Double.isInfinite(d10) || Double.isNaN(d10) || d10 == 0.0d) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        float fPow = (float) Math.pow(10.0d, 1 - ((int) Math.ceil((float) Math.log10(d10 < 0.0d ? -d10 : d10))));
        return Math.round(d10 * ((double) fPow)) / fPow;
    }

    /* JADX INFO: renamed from: z */
    public static void m89541z(MotionEvent motionEvent, VelocityTracker velocityTracker) {
        velocityTracker.computeCurrentVelocity(1000, f94102c);
        int actionIndex = motionEvent.getActionIndex();
        int pointerId = motionEvent.getPointerId(actionIndex);
        float xVelocity = velocityTracker.getXVelocity(pointerId);
        float yVelocity = velocityTracker.getYVelocity(pointerId);
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            if (i10 != actionIndex) {
                int pointerId2 = motionEvent.getPointerId(i10);
                if ((velocityTracker.getXVelocity(pointerId2) * xVelocity) + (velocityTracker.getYVelocity(pointerId2) * yVelocity) < LlmConfig.TEMPERATURE_MIN) {
                    velocityTracker.clear();
                    return;
                }
            }
        }
    }
}
