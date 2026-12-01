package p676v7;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.provider.Settings;
import com.airbnb.lottie.C2537e;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;
import p432k7.C15265u;
import p453l7.C15640d;

/* JADX INFO: renamed from: v7.x */
/* JADX INFO: loaded from: classes.dex */
public final class C19239x {

    /* JADX INFO: renamed from: a */
    public static final Matrix f97209a = new Matrix();

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal<PathMeasure> f97210b = new a();

    /* JADX INFO: renamed from: c */
    public static final ThreadLocal<Path> f97211c = new b();

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal<Path> f97212d = new c();

    /* JADX INFO: renamed from: e */
    public static final ThreadLocal<float[]> f97213e = new d();

    /* JADX INFO: renamed from: f */
    public static final float f97214f = (float) (Math.sqrt(2.0d) / 2.0d);

    /* JADX INFO: renamed from: v7.x$a */
    public class a extends ThreadLocal<PathMeasure> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    }

    /* JADX INFO: renamed from: v7.x$b */
    public class b extends ThreadLocal<Path> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* JADX INFO: renamed from: v7.x$c */
    public class c extends ThreadLocal<Path> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* JADX INFO: renamed from: v7.x$d */
    public class d extends ThreadLocal<float[]> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public float[] initialValue() {
            return new float[4];
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m92867a(Path path, float f10, float f11, float f12) {
        if (C2537e.m10728h()) {
            C2537e.m10722b("applyTrimPathIfNeeded");
        }
        PathMeasure pathMeasure = f97210b.get();
        Path path2 = f97211c.get();
        Path path3 = f97212d.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f10 == 1.0f && f11 == LlmConfig.TEMPERATURE_MIN) {
            if (C2537e.m10728h()) {
                C2537e.m10723c("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        if (length < 1.0f || Math.abs((f11 - f10) - 1.0f) < 0.01d) {
            if (C2537e.m10728h()) {
                C2537e.m10723c("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        float f13 = f10 * length;
        float f14 = f11 * length;
        float f15 = f12 * length;
        float fMin = Math.min(f13, f14) + f15;
        float fMax = Math.max(f13, f14) + f15;
        if (fMin >= length && fMax >= length) {
            fMin = C19226k.m92834f(fMin, length);
            fMax = C19226k.m92834f(fMax, length);
        }
        if (fMin < LlmConfig.TEMPERATURE_MIN) {
            fMin = C19226k.m92834f(fMin, length);
        }
        if (fMax < LlmConfig.TEMPERATURE_MIN) {
            fMax = C19226k.m92834f(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            if (C2537e.m10728h()) {
                C2537e.m10723c("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        if (fMin >= fMax) {
            fMin -= length;
        }
        path2.reset();
        pathMeasure.getSegment(fMin, fMax, path2, true);
        if (fMax > length) {
            path3.reset();
            pathMeasure.getSegment(LlmConfig.TEMPERATURE_MIN, fMax % length, path3, true);
            path2.addPath(path3);
        } else if (fMin < LlmConfig.TEMPERATURE_MIN) {
            path3.reset();
            pathMeasure.getSegment(fMin + length, length, path3, true);
            path2.addPath(path3);
        }
        path.set(path2);
        if (C2537e.m10728h()) {
            C2537e.m10723c("applyTrimPathIfNeeded");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m92868b(Path path, C15265u c15265u) {
        if (c15265u == null || c15265u.m78939l()) {
            return;
        }
        m92867a(path, ((C15640d) c15265u.m78937j()).m80283r() / 100.0f, ((C15640d) c15265u.m78935h()).m80283r() / 100.0f, ((C15640d) c15265u.m78936i()).m80283r() / 360.0f);
    }

    /* JADX INFO: renamed from: c */
    public static void m92869c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static Path m92870d(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == LlmConfig.TEMPERATURE_MIN && pointF4.length() == LlmConfig.TEMPERATURE_MIN)) {
            path.lineTo(pointF2.x, pointF2.y);
            return path;
        }
        float f10 = pointF.x + pointF3.x;
        float f11 = pointF.y + pointF3.y;
        float f12 = pointF2.x;
        float f13 = f12 + pointF4.x;
        float f14 = pointF2.y;
        path.cubicTo(f10, f11, f13, f14 + pointF4.y, f12, f14);
        return path;
    }

    /* JADX INFO: renamed from: e */
    public static float m92871e() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: f */
    public static float m92872f(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    /* JADX INFO: renamed from: g */
    public static float m92873g(Matrix matrix) {
        float[] fArr = f97213e.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f10 = f97214f;
        fArr[2] = f10;
        fArr[3] = f10;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m92874h(Matrix matrix) {
        float[] fArr = f97213e.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    /* JADX INFO: renamed from: i */
    public static int m92875i(float f10, float f11, float f12, float f13) {
        int i10 = f10 != LlmConfig.TEMPERATURE_MIN ? (int) (527 * f10) : 17;
        if (f11 != LlmConfig.TEMPERATURE_MIN) {
            i10 = (int) (i10 * 31 * f11);
        }
        if (f12 != LlmConfig.TEMPERATURE_MIN) {
            i10 = (int) (i10 * 31 * f12);
        }
        return f13 != LlmConfig.TEMPERATURE_MIN ? (int) (i10 * 31 * f13) : i10;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m92876j(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (i10 < i13) {
            return false;
        }
        if (i10 > i13) {
            return true;
        }
        if (i11 < i14) {
            return false;
        }
        return i11 > i14 || i12 >= i15;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m92877k(Throwable th2) {
        return (th2 instanceof SocketException) || (th2 instanceof ClosedChannelException) || (th2 instanceof InterruptedIOException) || (th2 instanceof ProtocolException) || (th2 instanceof SSLException) || (th2 instanceof UnknownHostException) || (th2 instanceof UnknownServiceException);
    }

    /* JADX INFO: renamed from: l */
    public static int m92878l(int i10, int i11) {
        return (int) ((((i10 / 255.0f) * i11) / 255.0f) * 255.0f);
    }

    /* JADX INFO: renamed from: m */
    public static Bitmap m92879m(Bitmap bitmap, int i10, int i11) {
        if (bitmap.getWidth() == i10 && bitmap.getHeight() == i11) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i10, i11, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    /* JADX INFO: renamed from: n */
    public static void m92880n(Canvas canvas, RectF rectF, Paint paint) {
        m92881o(canvas, rectF, paint, 31);
    }

    /* JADX INFO: renamed from: o */
    public static void m92881o(Canvas canvas, RectF rectF, Paint paint, int i10) {
        if (C2537e.m10728h()) {
            C2537e.m10722b("Utils#saveLayer");
        }
        canvas.saveLayer(rectF, paint);
        if (C2537e.m10728h()) {
            C2537e.m10723c("Utils#saveLayer");
        }
    }
}
