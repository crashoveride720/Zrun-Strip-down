package p677v8;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.util.Log;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p365h9.C14196k;
import p555p8.InterfaceC17419d;

/* JADX INFO: renamed from: v8.c0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19245c0 {

    /* JADX INFO: renamed from: a */
    public static final Paint f97228a = new Paint(6);

    /* JADX INFO: renamed from: b */
    public static final Paint f97229b = new Paint(7);

    /* JADX INFO: renamed from: c */
    public static final Paint f97230c;

    /* JADX INFO: renamed from: d */
    public static final Set<String> f97231d;

    /* JADX INFO: renamed from: e */
    public static final Lock f97232e;

    /* JADX INFO: renamed from: v8.c0$a */
    public class a implements b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f97233a;

        public a(int i10) {
            this.f97233a = i10;
        }

        @Override // p677v8.C19245c0.b
        /* JADX INFO: renamed from: a */
        public void mo92909a(Canvas canvas, Paint paint, RectF rectF) {
            int i10 = this.f97233a;
            canvas.drawRoundRect(rectF, i10, i10, paint);
        }
    }

    /* JADX INFO: renamed from: v8.c0$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo92909a(Canvas canvas, Paint paint, RectF rectF);
    }

    /* JADX INFO: renamed from: v8.c0$c */
    public static final class c implements Lock {
        @Override // java.util.concurrent.locks.Lock
        public void lock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
        }

        @Override // java.util.concurrent.locks.Lock
        public Condition newCondition() {
            throw new UnsupportedOperationException("Should not be called");
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock() {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public void unlock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock(long j10, TimeUnit timeUnit) throws InterruptedException {
            return true;
        }
    }

    static {
        HashSet hashSet = new HashSet(Arrays.asList("XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079"));
        f97231d = hashSet;
        f97232e = hashSet.contains(Build.MODEL) ? new ReentrantLock() : new c();
        Paint paint = new Paint(7);
        f97230c = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    /* JADX INFO: renamed from: a */
    public static void m92893a(Bitmap bitmap, Bitmap bitmap2, Matrix matrix) {
        f97232e.lock();
        try {
            Canvas canvas = new Canvas(bitmap2);
            canvas.drawBitmap(bitmap, matrix, f97228a);
            m92896d(canvas);
        } finally {
            f97232e.unlock();
        }
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m92894b(InterfaceC17419d interfaceC17419d, Bitmap bitmap, int i10, int i11) {
        float width;
        float height;
        if (bitmap.getWidth() == i10 && bitmap.getHeight() == i11) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        int width2 = bitmap.getWidth() * i11;
        int height2 = bitmap.getHeight() * i10;
        float width3 = LlmConfig.TEMPERATURE_MIN;
        if (width2 > height2) {
            width = i11 / bitmap.getHeight();
            width3 = (i10 - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i10 / bitmap.getWidth();
            height = (i11 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width3 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapMo85183d = interfaceC17419d.mo85183d(i10, i11, m92902j(bitmap));
        m92908p(bitmap, bitmapMo85183d);
        m92893a(bitmap, bitmapMo85183d, matrix);
        return bitmapMo85183d;
    }

    /* JADX INFO: renamed from: c */
    public static Bitmap m92895c(InterfaceC17419d interfaceC17419d, Bitmap bitmap, int i10, int i11) {
        if (bitmap.getWidth() > i10 || bitmap.getHeight() > i11) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return m92897e(interfaceC17419d, bitmap, i10, i11);
        }
        if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: d */
    public static void m92896d(Canvas canvas) {
        canvas.setBitmap(null);
    }

    /* JADX INFO: renamed from: e */
    public static Bitmap m92897e(InterfaceC17419d interfaceC17419d, Bitmap bitmap, int i10, int i11) {
        if (bitmap.getWidth() != i10 || bitmap.getHeight() != i11) {
            float fMin = Math.min(i10 / bitmap.getWidth(), i11 / bitmap.getHeight());
            int iRound = Math.round(bitmap.getWidth() * fMin);
            int iRound2 = Math.round(bitmap.getHeight() * fMin);
            if (bitmap.getWidth() != iRound || bitmap.getHeight() != iRound2) {
                Bitmap bitmapMo85183d = interfaceC17419d.mo85183d((int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), m92902j(bitmap));
                m92908p(bitmap, bitmapMo85183d);
                if (Log.isLoggable("TransformationUtils", 2)) {
                    Log.v("TransformationUtils", "request: " + i10 + "x" + i11);
                    Log.v("TransformationUtils", "toFit:   " + bitmap.getWidth() + "x" + bitmap.getHeight());
                    Log.v("TransformationUtils", "toReuse: " + bitmapMo85183d.getWidth() + "x" + bitmapMo85183d.getHeight());
                    StringBuilder sb2 = new StringBuilder("minPct:   ");
                    sb2.append(fMin);
                    Log.v("TransformationUtils", sb2.toString());
                }
                Matrix matrix = new Matrix();
                matrix.setScale(fMin, fMin);
                m92893a(bitmap, bitmapMo85183d, matrix);
                return bitmapMo85183d;
            }
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "adjusted target size matches input, returning input");
            }
        } else if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "requested target size matches input, returning input");
            return bitmap;
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: f */
    public static Bitmap m92898f(InterfaceC17419d interfaceC17419d, Bitmap bitmap) {
        Bitmap.Config configM92899g = m92899g(bitmap);
        if (configM92899g.equals(bitmap.getConfig())) {
            return bitmap;
        }
        Bitmap bitmapMo85183d = interfaceC17419d.mo85183d(bitmap.getWidth(), bitmap.getHeight(), configM92899g);
        new Canvas(bitmapMo85183d).drawBitmap(bitmap, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, (Paint) null);
        return bitmapMo85183d;
    }

    /* JADX INFO: renamed from: g */
    public static Bitmap.Config m92899g(Bitmap bitmap) {
        Bitmap.Config config = Bitmap.Config.RGBA_F16;
        return config.equals(bitmap.getConfig()) ? config : Bitmap.Config.ARGB_8888;
    }

    /* JADX INFO: renamed from: h */
    public static Lock m92900h() {
        return f97232e;
    }

    /* JADX INFO: renamed from: i */
    public static int m92901i(int i10) {
        switch (i10) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: j */
    public static Bitmap.Config m92902j(Bitmap bitmap) {
        return bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888;
    }

    /* JADX INFO: renamed from: k */
    public static void m92903k(int i10, Matrix matrix) {
        switch (i10) {
            case 2:
                matrix.setScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.setRotate(180.0f);
                break;
            case 4:
                matrix.setRotate(180.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 5:
                matrix.setRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 6:
                matrix.setRotate(90.0f);
                break;
            case 7:
                matrix.setRotate(-90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 8:
                matrix.setRotate(-90.0f);
                break;
        }
    }

    /* JADX INFO: renamed from: l */
    public static boolean m92904l(int i10) {
        switch (i10) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: m */
    public static Bitmap m92905m(InterfaceC17419d interfaceC17419d, Bitmap bitmap, int i10) {
        if (!m92904l(i10)) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        m92903k(i10, matrix);
        RectF rectF = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, bitmap.getWidth(), bitmap.getHeight());
        matrix.mapRect(rectF);
        Bitmap bitmapMo85183d = interfaceC17419d.mo85183d(Math.round(rectF.width()), Math.round(rectF.height()), m92902j(bitmap));
        matrix.postTranslate(-rectF.left, -rectF.top);
        bitmapMo85183d.setHasAlpha(bitmap.hasAlpha());
        m92893a(bitmap, bitmapMo85183d, matrix);
        return bitmapMo85183d;
    }

    /* JADX INFO: renamed from: n */
    public static Bitmap m92906n(InterfaceC17419d interfaceC17419d, Bitmap bitmap, int i10) {
        C14196k.m74653a(i10 > 0, "roundingRadius must be greater than 0.");
        return m92907o(interfaceC17419d, bitmap, new a(i10));
    }

    /* JADX INFO: renamed from: o */
    public static Bitmap m92907o(InterfaceC17419d interfaceC17419d, Bitmap bitmap, b bVar) {
        Bitmap.Config configM92899g = m92899g(bitmap);
        Bitmap bitmapM92898f = m92898f(interfaceC17419d, bitmap);
        Bitmap bitmapMo85183d = interfaceC17419d.mo85183d(bitmapM92898f.getWidth(), bitmapM92898f.getHeight(), configM92899g);
        bitmapMo85183d.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapM92898f, tileMode, tileMode);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setShader(bitmapShader);
        RectF rectF = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, bitmapMo85183d.getWidth(), bitmapMo85183d.getHeight());
        Lock lock = f97232e;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapMo85183d);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            bVar.mo92909a(canvas, paint, rectF);
            m92896d(canvas);
            lock.unlock();
            if (!bitmapM92898f.equals(bitmap)) {
                interfaceC17419d.mo85182c(bitmapM92898f);
            }
            return bitmapMo85183d;
        } catch (Throwable th2) {
            f97232e.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m92908p(Bitmap bitmap, Bitmap bitmap2) {
        bitmap2.setHasAlpha(bitmap.hasAlpha());
    }
}
