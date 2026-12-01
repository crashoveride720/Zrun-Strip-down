package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;
import p038c0.C2069c;
import p038c0.C2083q;
import p630t1.C18595i;
import p742y.C20303h1;
import p742y.C20308i2;

/* JADX INFO: renamed from: androidx.camera.view.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0694b {

    /* JADX INFO: renamed from: i */
    public static final PreviewView.EnumC0691d f2987i = PreviewView.EnumC0691d.FILL_CENTER;

    /* JADX INFO: renamed from: a */
    public Size f2988a;

    /* JADX INFO: renamed from: b */
    public Rect f2989b;

    /* JADX INFO: renamed from: c */
    public int f2990c;

    /* JADX INFO: renamed from: d */
    public Matrix f2991d;

    /* JADX INFO: renamed from: e */
    public int f2992e;

    /* JADX INFO: renamed from: f */
    public boolean f2993f;

    /* JADX INFO: renamed from: g */
    public boolean f2994g;

    /* JADX INFO: renamed from: h */
    public PreviewView.EnumC0691d f2995h = f2987i;

    /* JADX INFO: renamed from: androidx.camera.view.b$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2996a;

        static {
            int[] iArr = new int[PreviewView.EnumC0691d.values().length];
            f2996a = iArr;
            try {
                iArr[PreviewView.EnumC0691d.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2996a[PreviewView.EnumC0691d.FILL_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2996a[PreviewView.EnumC0691d.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2996a[PreviewView.EnumC0691d.FILL_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2996a[PreviewView.EnumC0691d.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2996a[PreviewView.EnumC0691d.FILL_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static RectF m3205b(RectF rectF, float f10) {
        float f11 = f10 + f10;
        return new RectF(f11 - rectF.right, rectF.top, f11 - rectF.left, rectF.bottom);
    }

    /* JADX INFO: renamed from: p */
    public static void m3206p(Matrix matrix, RectF rectF, RectF rectF2, PreviewView.EnumC0691d enumC0691d) {
        Matrix.ScaleToFit scaleToFit;
        switch (a.f2996a[enumC0691d.ordinal()]) {
            case 1:
            case 2:
                scaleToFit = Matrix.ScaleToFit.CENTER;
                break;
            case 3:
            case 4:
                scaleToFit = Matrix.ScaleToFit.END;
                break;
            case 5:
            case 6:
                scaleToFit = Matrix.ScaleToFit.START;
                break;
            default:
                C20303h1.m95786c("PreviewTransform", "Unexpected crop rect: " + enumC0691d);
                scaleToFit = Matrix.ScaleToFit.FILL;
                break;
        }
        if (enumC0691d == PreviewView.EnumC0691d.FIT_CENTER || enumC0691d == PreviewView.EnumC0691d.FIT_START || enumC0691d == PreviewView.EnumC0691d.FIT_END) {
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
        } else {
            matrix.setRectToRect(rectF2, rectF, scaleToFit);
            matrix.invert(matrix);
        }
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m3207a(Bitmap bitmap, Size size, int i10) {
        if (!m3218m()) {
            return bitmap;
        }
        Matrix matrixM3216k = m3216k();
        RectF rectFM3217l = m3217l(size, i10);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixM3216k);
        matrix.postScale(rectFM3217l.width() / this.f2988a.getWidth(), rectFM3217l.height() / this.f2988a.getHeight());
        matrix.postTranslate(rectFM3217l.left, rectFM3217l.top);
        canvas.drawBitmap(bitmap, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: c */
    public Matrix m3208c(Size size, int i10, Rect rect) {
        if (!m3218m()) {
            return null;
        }
        Matrix matrix = new Matrix();
        m3213h(size, i10).invert(matrix);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, rect.width(), rect.height()), new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, 1.0f), Matrix.ScaleToFit.FILL);
        matrix.postConcat(matrix2);
        return matrix;
    }

    /* JADX INFO: renamed from: d */
    public RectF m3209d(Size size, int i10) {
        RectF rectF = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, size.getWidth(), size.getHeight());
        Size sizeM3211f = m3211f();
        RectF rectF2 = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, sizeM3211f.getWidth(), sizeM3211f.getHeight());
        Matrix matrix = new Matrix();
        m3206p(matrix, rectF2, rectF, this.f2995h);
        matrix.mapRect(rectF2);
        return i10 == 1 ? m3205b(rectF2, size.getWidth() / 2.0f) : rectF2;
    }

    /* JADX INFO: renamed from: e */
    public final int m3210e() {
        return !this.f2994g ? this.f2990c : -C2069c.m8847b(this.f2992e);
    }

    /* JADX INFO: renamed from: f */
    public final Size m3211f() {
        return C2083q.m8945i(this.f2990c) ? new Size(this.f2989b.height(), this.f2989b.width()) : new Size(this.f2989b.width(), this.f2989b.height());
    }

    /* JADX INFO: renamed from: g */
    public PreviewView.EnumC0691d m3212g() {
        return this.f2995h;
    }

    /* JADX INFO: renamed from: h */
    public Matrix m3213h(Size size, int i10) {
        if (!m3218m()) {
            return null;
        }
        Matrix matrix = new Matrix(this.f2991d);
        matrix.postConcat(m3215j(size, i10));
        return matrix;
    }

    /* JADX INFO: renamed from: i */
    public Rect m3214i() {
        return this.f2989b;
    }

    /* JADX INFO: renamed from: j */
    public Matrix m3215j(Size size, int i10) {
        C18595i.m90009i(m3218m());
        Matrix matrixM8940d = C2083q.m8940d(new RectF(this.f2989b), m3219n(size) ? new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, size.getWidth(), size.getHeight()) : m3209d(size, i10), this.f2990c);
        if (this.f2993f && this.f2994g) {
            boolean zM8945i = C2083q.m8945i(this.f2990c);
            Rect rect = this.f2989b;
            if (zM8945i) {
                matrixM8940d.preScale(1.0f, -1.0f, rect.centerX(), this.f2989b.centerY());
                return matrixM8940d;
            }
            matrixM8940d.preScale(-1.0f, 1.0f, rect.centerX(), this.f2989b.centerY());
        }
        return matrixM8940d;
    }

    /* JADX INFO: renamed from: k */
    public Matrix m3216k() {
        C18595i.m90009i(m3218m());
        RectF rectF = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.f2988a.getWidth(), this.f2988a.getHeight());
        return C2083q.m8940d(rectF, rectF, m3210e());
    }

    /* JADX INFO: renamed from: l */
    public final RectF m3217l(Size size, int i10) {
        C18595i.m90009i(m3218m());
        Matrix matrixM3215j = m3215j(size, i10);
        RectF rectF = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.f2988a.getWidth(), this.f2988a.getHeight());
        matrixM3215j.mapRect(rectF);
        return rectF;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m3218m() {
        return (this.f2989b == null || this.f2988a == null || !(!this.f2994g || this.f2992e != -1)) ? false : true;
    }

    /* JADX INFO: renamed from: n */
    public boolean m3219n(Size size) {
        return C2083q.m8947k(size, true, m3211f(), false);
    }

    /* JADX INFO: renamed from: o */
    public void m3220o(int i10, int i11) {
        if (this.f2994g) {
            this.f2990c = i10;
            this.f2992e = i11;
        }
    }

    /* JADX INFO: renamed from: q */
    public void m3221q(PreviewView.EnumC0691d enumC0691d) {
        this.f2995h = enumC0691d;
    }

    /* JADX INFO: renamed from: r */
    public void m3222r(C20308i2.h hVar, Size size, boolean z10) {
        C20303h1.m95784a("PreviewTransform", "Transformation info set: " + hVar + " " + size + " " + z10);
        this.f2989b = hVar.mo95829a();
        this.f2990c = hVar.mo95830b();
        this.f2992e = hVar.mo95832d();
        this.f2988a = size;
        this.f2993f = z10;
        this.f2994g = hVar.mo95833e();
        this.f2991d = hVar.mo95831c();
    }

    /* JADX INFO: renamed from: s */
    public void m3223s(Size size, int i10, View view) {
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            C20303h1.m95795l("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
            return;
        }
        if (m3218m()) {
            if (view instanceof TextureView) {
                ((TextureView) view).setTransform(m3216k());
            } else {
                Display display = view.getDisplay();
                boolean z10 = false;
                boolean z11 = (!this.f2994g || display == null || display.getRotation() == this.f2992e) ? false : true;
                if (!this.f2994g && m3210e() != 0) {
                    z10 = true;
                }
                if (z11 || z10) {
                    C20303h1.m95786c("PreviewTransform", "Custom rotation not supported with SurfaceView/PERFORMANCE mode.");
                }
            }
            RectF rectFM3217l = m3217l(size, i10);
            view.setPivotX(LlmConfig.TEMPERATURE_MIN);
            view.setPivotY(LlmConfig.TEMPERATURE_MIN);
            view.setScaleX(rectFM3217l.width() / this.f2988a.getWidth());
            view.setScaleY(rectFM3217l.height() / this.f2988a.getHeight());
            view.setTranslationX(rectFM3217l.left - view.getLeft());
            view.setTranslationY(rectFM3217l.top - view.getTop());
        }
    }
}
