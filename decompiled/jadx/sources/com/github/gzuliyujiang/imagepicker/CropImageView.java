package com.github.gzuliyujiang.imagepicker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.util.UUID;
import p490n6.C16412h0;
import za.AnimationAnimationListenerC21122b;

/* JADX INFO: loaded from: classes3.dex */
public class CropImageView extends FrameLayout {

    /* JADX INFO: renamed from: A */
    public WeakReference<AsyncTaskC8513c> f41399A;

    /* JADX INFO: renamed from: B */
    public WeakReference<AsyncTaskC8512b> f41400B;

    /* JADX INFO: renamed from: a */
    public final ImageView f41401a;

    /* JADX INFO: renamed from: b */
    public final CropOverlayView f41402b;

    /* JADX INFO: renamed from: c */
    public final Matrix f41403c;

    /* JADX INFO: renamed from: d */
    public final Matrix f41404d;

    /* JADX INFO: renamed from: e */
    public final ProgressBar f41405e;

    /* JADX INFO: renamed from: f */
    public final float[] f41406f;

    /* JADX INFO: renamed from: g */
    public AnimationAnimationListenerC21122b f41407g;

    /* JADX INFO: renamed from: h */
    public Bitmap f41408h;

    /* JADX INFO: renamed from: i */
    public int f41409i;

    /* JADX INFO: renamed from: j */
    public int f41410j;

    /* JADX INFO: renamed from: k */
    public int f41411k;

    /* JADX INFO: renamed from: l */
    public int f41412l;

    /* JADX INFO: renamed from: m */
    public EnumC8507h f41413m;

    /* JADX INFO: renamed from: n */
    public boolean f41414n;

    /* JADX INFO: renamed from: o */
    public boolean f41415o;

    /* JADX INFO: renamed from: p */
    public boolean f41416p;

    /* JADX INFO: renamed from: q */
    public int f41417q;

    /* JADX INFO: renamed from: r */
    public InterfaceC8505f f41418r;

    /* JADX INFO: renamed from: s */
    public InterfaceC8504e f41419s;

    /* JADX INFO: renamed from: t */
    public Uri f41420t;

    /* JADX INFO: renamed from: u */
    public int f41421u;

    /* JADX INFO: renamed from: v */
    public float f41422v;

    /* JADX INFO: renamed from: w */
    public float f41423w;

    /* JADX INFO: renamed from: x */
    public float f41424x;

    /* JADX INFO: renamed from: y */
    public RectF f41425y;

    /* JADX INFO: renamed from: z */
    public boolean f41426z;

    /* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.CropImageView$a */
    public class C8500a implements CropOverlayView.InterfaceC8509b {
        public C8500a() {
        }

        @Override // com.github.gzuliyujiang.imagepicker.CropOverlayView.InterfaceC8509b
        /* JADX INFO: renamed from: a */
        public void mo44827a(boolean z10) {
            CropImageView.this.m44814g(z10, true);
        }
    }

    /* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.CropImageView$b */
    public static class C8501b {
        private final Bitmap mBitmap;
        private final float[] mCropPoints;
        private final Rect mCropRect;
        private final Exception mError;
        private final int mRotation;
        private final int mSampleSize;
        private final Uri mUri;

        public C8501b(Bitmap bitmap, Uri uri, Exception exc, float[] fArr, Rect rect, int i10, int i11) {
            this.mBitmap = bitmap;
            this.mUri = uri;
            this.mError = exc;
            this.mCropPoints = fArr;
            this.mCropRect = rect;
            this.mRotation = i10;
            this.mSampleSize = i11;
        }

        public Bitmap getBitmap() {
            return this.mBitmap;
        }

        public float[] getCropPoints() {
            return this.mCropPoints;
        }

        public Rect getCropRect() {
            return this.mCropRect;
        }

        public Exception getError() {
            return this.mError;
        }

        public int getRotation() {
            return this.mRotation;
        }

        public int getSampleSize() {
            return this.mSampleSize;
        }

        public Uri getUri() {
            return this.mUri;
        }

        public boolean isSuccessful() {
            return this.mError == null;
        }
    }

    /* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.CropImageView$c */
    public enum EnumC8502c {
        RECTANGLE,
        OVAL
    }

    /* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.CropImageView$d */
    public enum EnumC8503d {
        OFF,
        ON_TOUCH,
        ON
    }

    /* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.CropImageView$e */
    public interface InterfaceC8504e {
        /* JADX INFO: renamed from: m */
        void mo44802m(CropImageView cropImageView, C8501b c8501b);
    }

    /* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.CropImageView$f */
    public interface InterfaceC8505f {
        /* JADX INFO: renamed from: l */
        void mo44801l(CropImageView cropImageView, Uri uri, Exception exc);
    }

    /* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.CropImageView$g */
    public enum EnumC8506g {
        NONE,
        SAMPLING,
        RESIZE_INSIDE,
        RESIZE_FIT,
        RESIZE_EXACT
    }

    /* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.CropImageView$h */
    public enum EnumC8507h {
        FIT_CENTER,
        CENTER,
        CENTER_CROP,
        CENTER_INSIDE
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41403c = new Matrix();
        this.f41404d = new Matrix();
        this.f41406f = new float[8];
        this.f41414n = true;
        this.f41415o = true;
        this.f41421u = 1;
        this.f41422v = 1.0f;
        CropImageOptions cropImageOptions = new CropImageOptions();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CropImageView, 0, 0);
            try {
                cropImageOptions.fixAspectRatio = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CropImageView_cropFixAspectRatio, cropImageOptions.fixAspectRatio);
                cropImageOptions.aspectRatioX = typedArrayObtainStyledAttributes.getInteger(R$styleable.CropImageView_cropAspectRatioX, cropImageOptions.aspectRatioX);
                cropImageOptions.aspectRatioY = typedArrayObtainStyledAttributes.getInteger(R$styleable.CropImageView_cropAspectRatioY, cropImageOptions.aspectRatioY);
                cropImageOptions.scaleType = EnumC8507h.values()[typedArrayObtainStyledAttributes.getInt(R$styleable.CropImageView_cropScaleType, cropImageOptions.scaleType.ordinal())];
                cropImageOptions.autoZoomEnabled = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CropImageView_cropAutoZoomEnabled, cropImageOptions.autoZoomEnabled);
                cropImageOptions.multiTouchEnabled = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CropImageView_cropMultiTouchEnabled, cropImageOptions.multiTouchEnabled);
                cropImageOptions.maxZoom = typedArrayObtainStyledAttributes.getInteger(R$styleable.CropImageView_cropMaxZoom, cropImageOptions.maxZoom);
                cropImageOptions.cropShape = EnumC8502c.values()[typedArrayObtainStyledAttributes.getInt(R$styleable.CropImageView_cropShape, cropImageOptions.cropShape.ordinal())];
                cropImageOptions.guidelines = EnumC8503d.values()[typedArrayObtainStyledAttributes.getInt(R$styleable.CropImageView_cropGuidelines, cropImageOptions.guidelines.ordinal())];
                cropImageOptions.snapRadius = typedArrayObtainStyledAttributes.getDimension(R$styleable.CropImageView_cropSnapRadius, cropImageOptions.snapRadius);
                cropImageOptions.touchRadius = typedArrayObtainStyledAttributes.getDimension(R$styleable.CropImageView_cropTouchRadius, cropImageOptions.touchRadius);
                cropImageOptions.initialCropWindowPaddingRatio = typedArrayObtainStyledAttributes.getFloat(R$styleable.CropImageView_cropInitialCropWindowPaddingRatio, cropImageOptions.initialCropWindowPaddingRatio);
                cropImageOptions.borderLineThickness = typedArrayObtainStyledAttributes.getDimension(R$styleable.CropImageView_cropBorderLineThickness, cropImageOptions.borderLineThickness);
                cropImageOptions.borderLineColor = typedArrayObtainStyledAttributes.getInteger(R$styleable.CropImageView_cropBorderLineColor, cropImageOptions.borderLineColor);
                cropImageOptions.borderCornerThickness = typedArrayObtainStyledAttributes.getDimension(R$styleable.CropImageView_cropBorderCornerThickness, cropImageOptions.borderCornerThickness);
                cropImageOptions.borderCornerOffset = typedArrayObtainStyledAttributes.getDimension(R$styleable.CropImageView_cropBorderCornerOffset, cropImageOptions.borderCornerOffset);
                cropImageOptions.borderCornerLength = typedArrayObtainStyledAttributes.getDimension(R$styleable.CropImageView_cropBorderCornerLength, cropImageOptions.borderCornerLength);
                cropImageOptions.borderCornerColor = typedArrayObtainStyledAttributes.getInteger(R$styleable.CropImageView_cropBorderCornerColor, cropImageOptions.borderCornerColor);
                cropImageOptions.guidelinesThickness = typedArrayObtainStyledAttributes.getDimension(R$styleable.CropImageView_cropGuidelinesThickness, cropImageOptions.guidelinesThickness);
                cropImageOptions.guidelinesColor = typedArrayObtainStyledAttributes.getInteger(R$styleable.CropImageView_cropGuidelinesColor, cropImageOptions.guidelinesColor);
                cropImageOptions.backgroundColor = typedArrayObtainStyledAttributes.getInteger(R$styleable.CropImageView_cropBackgroundColor, cropImageOptions.backgroundColor);
                cropImageOptions.showCropOverlay = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CropImageView_cropShowCropOverlay, this.f41414n);
                cropImageOptions.showProgressBar = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CropImageView_cropShowProgressBar, this.f41415o);
                cropImageOptions.borderCornerThickness = typedArrayObtainStyledAttributes.getDimension(R$styleable.CropImageView_cropBorderCornerThickness, cropImageOptions.borderCornerThickness);
                cropImageOptions.minCropWindowWidth = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.CropImageView_cropMinCropWindowWidth, cropImageOptions.minCropWindowWidth);
                cropImageOptions.minCropWindowHeight = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.CropImageView_cropMinCropWindowHeight, cropImageOptions.minCropWindowHeight);
                cropImageOptions.minCropResultWidth = (int) typedArrayObtainStyledAttributes.getFloat(R$styleable.CropImageView_cropMinCropResultWidthPX, cropImageOptions.minCropResultWidth);
                cropImageOptions.minCropResultHeight = (int) typedArrayObtainStyledAttributes.getFloat(R$styleable.CropImageView_cropMinCropResultHeightPX, cropImageOptions.minCropResultHeight);
                cropImageOptions.maxCropResultWidth = (int) typedArrayObtainStyledAttributes.getFloat(R$styleable.CropImageView_cropMaxCropResultWidthPX, cropImageOptions.maxCropResultWidth);
                cropImageOptions.maxCropResultHeight = (int) typedArrayObtainStyledAttributes.getFloat(R$styleable.CropImageView_cropMaxCropResultHeightPX, cropImageOptions.maxCropResultHeight);
                if (typedArrayObtainStyledAttributes.hasValue(R$styleable.CropImageView_cropAspectRatioX) && typedArrayObtainStyledAttributes.hasValue(R$styleable.CropImageView_cropAspectRatioX) && !typedArrayObtainStyledAttributes.hasValue(R$styleable.CropImageView_cropFixAspectRatio)) {
                    cropImageOptions.fixAspectRatio = true;
                }
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        cropImageOptions.validate();
        this.f41413m = cropImageOptions.scaleType;
        this.f41416p = cropImageOptions.autoZoomEnabled;
        this.f41417q = cropImageOptions.maxZoom;
        this.f41414n = cropImageOptions.showCropOverlay;
        this.f41415o = cropImageOptions.showProgressBar;
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.crop_image_view, (ViewGroup) this, true);
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.ImageView_image);
        this.f41401a = imageView;
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        CropOverlayView cropOverlayView = (CropOverlayView) viewInflate.findViewById(R$id.CropOverlayView);
        this.f41402b = cropOverlayView;
        cropOverlayView.setCropWindowChangeListener(new C8500a());
        cropOverlayView.setInitialAttributeValues(cropImageOptions);
        this.f41405e = (ProgressBar) viewInflate.findViewById(R$id.CropProgressBar);
        m44824q();
    }

    /* JADX INFO: renamed from: f */
    public static int m44809f(int i10, int i11, int i12) {
        if (i10 == 1073741824) {
            return i11;
        }
        return i10 == Integer.MIN_VALUE ? Math.min(i12, i11) : i12;
    }

    private void setBitmap(Bitmap bitmap) {
        m44821n(bitmap, 0, null, 1, 0);
    }

    /* JADX INFO: renamed from: b */
    public final void m44810b(float f10, float f11, boolean z10, boolean z11) {
        if (this.f41408h != null) {
            float fMax = LlmConfig.TEMPERATURE_MIN;
            if (f10 <= LlmConfig.TEMPERATURE_MIN || f11 <= LlmConfig.TEMPERATURE_MIN) {
                return;
            }
            this.f41403c.invert(this.f41404d);
            RectF cropWindowRect = this.f41402b.getCropWindowRect();
            this.f41404d.mapRect(cropWindowRect);
            this.f41403c.reset();
            this.f41403c.postTranslate((f10 - this.f41408h.getWidth()) / 2.0f, (f11 - this.f41408h.getHeight()) / 2.0f);
            m44815h();
            int i10 = this.f41409i;
            if (i10 > 0) {
                this.f41403c.postRotate(i10, C8514d.m44892r(this.f41406f), C8514d.m44893s(this.f41406f));
                m44815h();
            }
            float fMin = Math.min(f10 / C8514d.m44899y(this.f41406f), f11 / C8514d.m44895u(this.f41406f));
            EnumC8507h enumC8507h = this.f41413m;
            if (enumC8507h == EnumC8507h.FIT_CENTER || ((enumC8507h == EnumC8507h.CENTER_INSIDE && fMin < 1.0f) || (fMin > 1.0f && this.f41416p))) {
                this.f41403c.postScale(fMin, fMin, C8514d.m44892r(this.f41406f), C8514d.m44893s(this.f41406f));
                m44815h();
            }
            Matrix matrix = this.f41403c;
            float f12 = this.f41422v;
            matrix.postScale(f12, f12, C8514d.m44892r(this.f41406f), C8514d.m44893s(this.f41406f));
            m44815h();
            this.f41403c.mapRect(cropWindowRect);
            if (z10) {
                this.f41423w = f10 > C8514d.m44899y(this.f41406f) ? 0.0f : Math.max(Math.min((f10 / 2.0f) - cropWindowRect.centerX(), -C8514d.m44896v(this.f41406f)), getWidth() - C8514d.m44897w(this.f41406f)) / this.f41422v;
                if (f11 <= C8514d.m44895u(this.f41406f)) {
                    fMax = Math.max(Math.min((f11 / 2.0f) - cropWindowRect.centerY(), -C8514d.m44898x(this.f41406f)), getHeight() - C8514d.m44891q(this.f41406f)) / this.f41422v;
                }
                this.f41424x = fMax;
            } else {
                float fMin2 = Math.min(Math.max(this.f41423w * this.f41422v, -cropWindowRect.left), (-cropWindowRect.right) + f10);
                float f13 = this.f41422v;
                this.f41423w = fMin2 / f13;
                this.f41424x = Math.min(Math.max(this.f41424x * f13, -cropWindowRect.top), (-cropWindowRect.bottom) + f11) / this.f41422v;
            }
            Matrix matrix2 = this.f41403c;
            float f14 = this.f41423w;
            float f15 = this.f41422v;
            matrix2.postTranslate(f14 * f15, this.f41424x * f15);
            float f16 = this.f41423w;
            float f17 = this.f41422v;
            cropWindowRect.offset(f16 * f17, this.f41424x * f17);
            this.f41402b.setCropWindowRect(cropWindowRect);
            m44815h();
            if (z11) {
                this.f41407g.m98639a(this.f41406f, this.f41403c);
                this.f41401a.startAnimation(this.f41407g);
            } else {
                this.f41401a.setImageMatrix(this.f41403c);
            }
            m44826s(false);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m44811c() {
        Bitmap bitmap = this.f41408h;
        if (bitmap != null && (this.f41412l > 0 || this.f41420t != null)) {
            bitmap.recycle();
        }
        this.f41408h = null;
        this.f41412l = 0;
        this.f41420t = null;
        this.f41421u = 1;
        this.f41409i = 0;
        this.f41422v = 1.0f;
        this.f41423w = LlmConfig.TEMPERATURE_MIN;
        this.f41424x = LlmConfig.TEMPERATURE_MIN;
        this.f41403c.reset();
        this.f41401a.setImageBitmap(null);
        m44823p();
    }

    /* JADX INFO: renamed from: d */
    public Bitmap m44812d(int i10, int i11, EnumC8506g enumC8506g) {
        Bitmap bitmap;
        if (this.f41408h == null) {
            return null;
        }
        this.f41401a.clearAnimation();
        EnumC8506g enumC8506g2 = EnumC8506g.NONE;
        int i12 = enumC8506g != enumC8506g2 ? i10 : 0;
        int i13 = enumC8506g != enumC8506g2 ? i11 : 0;
        if (this.f41420t == null || (this.f41421u <= 1 && enumC8506g != EnumC8506g.SAMPLING)) {
            bitmap = C8514d.m44881g(this.f41408h, getCropPoints(), this.f41409i, this.f41402b.m44840m(), this.f41402b.getAspectRatioX(), this.f41402b.getAspectRatioY()).f41515a;
        } else {
            bitmap = C8514d.m44878d(getContext(), this.f41420t, getCropPoints(), this.f41409i, this.f41408h.getWidth() * this.f41421u, this.f41408h.getHeight() * this.f41421u, this.f41402b.m44840m(), this.f41402b.getAspectRatioX(), this.f41402b.getAspectRatioY(), i12, i13).f41515a;
        }
        return C8514d.m44900z(bitmap, i12, i13, enumC8506g);
    }

    /* JADX INFO: renamed from: e */
    public void m44813e(int i10, int i11, EnumC8506g enumC8506g) {
        if (this.f41419s != null) {
            m44825r(i10, i11, enumC8506g, null, null, 0);
        } else {
            C16412h0.m82600a("mOnCropImageCompleteListener is not set");
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0087  */
    /* JADX INFO: renamed from: g */
    public final void m44814g(boolean z10, boolean z11) {
        float fMax;
        int width = getWidth();
        int height = getHeight();
        if (this.f41408h == null || width <= 0 || height <= 0) {
            return;
        }
        RectF cropWindowRect = this.f41402b.getCropWindowRect();
        if (z10) {
            if (cropWindowRect.left < LlmConfig.TEMPERATURE_MIN || cropWindowRect.top < LlmConfig.TEMPERATURE_MIN || cropWindowRect.right > width || cropWindowRect.bottom > height) {
                m44810b(width, height, false, false);
                return;
            }
            return;
        }
        if (this.f41416p || this.f41422v > 1.0f) {
            if (this.f41422v < this.f41417q) {
                float f10 = width;
                if (cropWindowRect.width() < f10 * 0.5f) {
                    float f11 = height;
                    if (cropWindowRect.height() < 0.5f * f11) {
                        fMax = Math.min(this.f41417q, Math.min(f10 / ((cropWindowRect.width() / this.f41422v) / 0.64f), f11 / ((cropWindowRect.height() / this.f41422v) / 0.64f)));
                    } else {
                        fMax = 0.0f;
                    }
                } else {
                    fMax = 0.0f;
                }
            } else {
                fMax = 0.0f;
            }
            if (this.f41422v > 1.0f) {
                float f12 = width;
                if (cropWindowRect.width() > f12 * 0.65f || cropWindowRect.height() > height * 0.65f) {
                    fMax = Math.max(1.0f, Math.min(f12 / ((cropWindowRect.width() / this.f41422v) / 0.51f), height / ((cropWindowRect.height() / this.f41422v) / 0.51f)));
                }
            }
            float f13 = this.f41416p ? fMax : 1.0f;
            if (f13 <= LlmConfig.TEMPERATURE_MIN || f13 == this.f41422v) {
                return;
            }
            if (z11) {
                if (this.f41407g == null) {
                    this.f41407g = new AnimationAnimationListenerC21122b(this.f41401a, this.f41402b);
                }
                this.f41407g.m98640b(this.f41406f, this.f41403c);
            }
            this.f41422v = f13;
            m44810b(width, height, true, z11);
        }
    }

    public Pair<Integer, Integer> getAspectRatio() {
        return new Pair<>(Integer.valueOf(this.f41402b.getAspectRatioX()), Integer.valueOf(this.f41402b.getAspectRatioY()));
    }

    public float[] getCropPoints() {
        RectF cropWindowRect = this.f41402b.getCropWindowRect();
        float[] fArr = new float[8];
        float f10 = cropWindowRect.left;
        fArr[0] = f10;
        float f11 = cropWindowRect.top;
        fArr[1] = f11;
        float f12 = cropWindowRect.right;
        fArr[2] = f12;
        fArr[3] = f11;
        fArr[4] = f12;
        float f13 = cropWindowRect.bottom;
        fArr[5] = f13;
        fArr[6] = f10;
        fArr[7] = f13;
        this.f41403c.invert(this.f41404d);
        this.f41404d.mapPoints(fArr);
        for (int i10 = 0; i10 < 8; i10++) {
            fArr[i10] = fArr[i10] * this.f41421u;
        }
        return fArr;
    }

    public Rect getCropRect() {
        if (this.f41408h == null) {
            return null;
        }
        return C8514d.m44894t(getCropPoints(), this.f41421u * this.f41408h.getWidth(), this.f41421u * this.f41408h.getHeight(), this.f41402b.m44840m(), this.f41402b.getAspectRatioX(), this.f41402b.getAspectRatioY());
    }

    public EnumC8502c getCropShape() {
        return this.f41402b.getCropShape();
    }

    public Bitmap getCroppedImage() {
        return m44812d(0, 0, EnumC8506g.NONE);
    }

    public void getCroppedImageAsync() {
        m44813e(0, 0, EnumC8506g.NONE);
    }

    public EnumC8503d getGuidelines() {
        return this.f41402b.getGuidelines();
    }

    public int getImageResource() {
        return this.f41412l;
    }

    public Uri getImageUri() {
        return this.f41420t;
    }

    public int getMaxZoom() {
        return this.f41417q;
    }

    public int getRotatedDegrees() {
        return this.f41409i;
    }

    public EnumC8507h getScaleType() {
        return this.f41413m;
    }

    /* JADX INFO: renamed from: h */
    public final void m44815h() {
        float[] fArr = this.f41406f;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = this.f41408h.getWidth();
        float[] fArr2 = this.f41406f;
        fArr2[3] = 0.0f;
        fArr2[4] = this.f41408h.getWidth();
        this.f41406f[5] = this.f41408h.getHeight();
        float[] fArr3 = this.f41406f;
        fArr3[6] = 0.0f;
        fArr3[7] = this.f41408h.getHeight();
        this.f41403c.mapPoints(this.f41406f);
    }

    /* JADX INFO: renamed from: i */
    public void m44816i(AsyncTaskC8512b.a aVar) {
        this.f41400B = null;
        m44824q();
        InterfaceC8504e interfaceC8504e = this.f41419s;
        if (interfaceC8504e != null) {
            interfaceC8504e.mo44802m(this, new C8501b(aVar.f41494a, aVar.f41495b, aVar.f41496c, getCropPoints(), getCropRect(), getRotatedDegrees(), aVar.f41498e));
        }
    }

    /* JADX INFO: renamed from: j */
    public void m44817j(AsyncTaskC8513c.a aVar) {
        this.f41399A = null;
        m44824q();
        if (aVar.f41507e == null) {
            m44822o(aVar.f41504b, aVar.f41503a, aVar.f41505c, aVar.f41506d);
        }
        InterfaceC8505f interfaceC8505f = this.f41418r;
        if (interfaceC8505f != null) {
            interfaceC8505f.mo44801l(this, aVar.f41503a, aVar.f41507e);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m44818k(int i10) {
        if (this.f41408h != null) {
            int i11 = i10 < 0 ? (i10 % 360) + 360 : i10 % 360;
            boolean z10 = !this.f41402b.m44840m() && ((i11 > 45 && i11 < 135) || (i11 > 215 && i11 < 305));
            RectF rectF = C8514d.f41510c;
            rectF.set(this.f41402b.getCropWindowRect());
            float fHeight = (z10 ? rectF.height() : rectF.width()) / 2.0f;
            float fWidth = (z10 ? rectF.width() : rectF.height()) / 2.0f;
            this.f41403c.invert(this.f41404d);
            float[] fArr = C8514d.f41511d;
            fArr[0] = rectF.centerX();
            fArr[1] = rectF.centerY();
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 1.0f;
            fArr[5] = 0.0f;
            this.f41404d.mapPoints(fArr);
            this.f41409i = (this.f41409i + i11) % 360;
            m44810b(getWidth(), getHeight(), true, false);
            Matrix matrix = this.f41403c;
            float[] fArr2 = C8514d.f41512e;
            matrix.mapPoints(fArr2, fArr);
            float fSqrt = (float) (((double) this.f41422v) / Math.sqrt(Math.pow(fArr2[4] - fArr2[2], 2.0d) + Math.pow(fArr2[5] - fArr2[3], 2.0d)));
            this.f41422v = fSqrt;
            this.f41422v = Math.max(fSqrt, 1.0f);
            m44810b(getWidth(), getHeight(), true, false);
            this.f41403c.mapPoints(fArr2, fArr);
            double dSqrt = Math.sqrt(Math.pow(fArr2[4] - fArr2[2], 2.0d) + Math.pow(fArr2[5] - fArr2[3], 2.0d));
            float f10 = (float) (((double) fHeight) * dSqrt);
            float f11 = (float) (((double) fWidth) * dSqrt);
            float f12 = fArr2[0];
            float f13 = fArr2[1];
            rectF.set(f12 - f10, f13 - f11, f12 + f10, f13 + f11);
            this.f41402b.m44845r();
            this.f41402b.setCropWindowRect(rectF);
            m44810b(getWidth(), getHeight(), true, false);
            m44814g(false, false);
            this.f41402b.m44838i();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m44819l(Uri uri, Bitmap.CompressFormat compressFormat, int i10, int i11, int i12, EnumC8506g enumC8506g) {
        if (this.f41419s != null) {
            m44825r(i11, i12, enumC8506g, uri, compressFormat, i10);
        } else {
            C16412h0.m82600a("mOnCropImageCompleteListener is not set");
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m44820m(Bitmap bitmap, int i10) {
        m44821n(bitmap, i10, null, 1, 0);
    }

    /* JADX INFO: renamed from: n */
    public final void m44821n(Bitmap bitmap, int i10, Uri uri, int i11, int i12) {
        Bitmap bitmap2 = this.f41408h;
        if (bitmap2 == null || !bitmap2.equals(bitmap)) {
            this.f41401a.clearAnimation();
            m44811c();
            this.f41408h = bitmap;
            this.f41401a.setImageBitmap(bitmap);
            this.f41420t = uri;
            this.f41412l = i10;
            this.f41421u = i11;
            this.f41409i = i12;
            m44810b(getWidth(), getHeight(), true, false);
            CropOverlayView cropOverlayView = this.f41402b;
            if (cropOverlayView != null) {
                cropOverlayView.m44845r();
                m44823p();
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m44822o(Bitmap bitmap, Uri uri, int i10, int i11) {
        m44821n(bitmap, 0, uri, i10, i11);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f41410j <= 0 || this.f41411k <= 0) {
            m44826s(true);
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = this.f41410j;
        layoutParams.height = this.f41411k;
        setLayoutParams(layoutParams);
        if (this.f41408h == null) {
            m44826s(true);
            return;
        }
        m44810b(i12 - i10, i13 - i11, true, false);
        RectF rectF = this.f41425y;
        if (rectF == null) {
            if (this.f41426z) {
                this.f41426z = false;
                m44814g(false, false);
                return;
            }
            return;
        }
        this.f41403c.mapRect(rectF);
        this.f41402b.setCropWindowRect(this.f41425y);
        m44814g(false, false);
        this.f41402b.m44838i();
        this.f41425y = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int width;
        int height;
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        Bitmap bitmap = this.f41408h;
        if (bitmap == null) {
            setMeasuredDimension(size, size2);
            return;
        }
        if (size2 == 0) {
            size2 = bitmap.getHeight();
        }
        double width2 = size < this.f41408h.getWidth() ? ((double) size) / ((double) this.f41408h.getWidth()) : Double.POSITIVE_INFINITY;
        double height2 = size2 < this.f41408h.getHeight() ? ((double) size2) / ((double) this.f41408h.getHeight()) : Double.POSITIVE_INFINITY;
        if (width2 == Double.POSITIVE_INFINITY && height2 == Double.POSITIVE_INFINITY) {
            width = this.f41408h.getWidth();
            height = this.f41408h.getHeight();
        } else {
            Bitmap bitmap2 = this.f41408h;
            if (width2 <= height2) {
                height = (int) (((double) bitmap2.getHeight()) * width2);
                width = size;
            } else {
                width = (int) (((double) bitmap2.getWidth()) * height2);
                height = size2;
            }
        }
        int iM44809f = m44809f(mode, size, width);
        int iM44809f2 = m44809f(mode2, size2, height);
        this.f41410j = iM44809f;
        this.f41411k = iM44809f2;
        setMeasuredDimension(iM44809f, iM44809f2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        if (this.f41399A == null && this.f41420t == null && this.f41408h == null && this.f41412l == 0) {
            Uri uri = (Uri) bundle.getParcelable("LOADED_IMAGE_URI");
            if (uri != null) {
                String string = bundle.getString("LOADED_IMAGE_STATE_BITMAP_KEY");
                if (string != null) {
                    Pair<String, WeakReference<Bitmap>> pair = C8514d.f41514g;
                    Bitmap bitmap = (pair == null || !((String) pair.first).equals(string)) ? null : (Bitmap) ((WeakReference) C8514d.f41514g.second).get();
                    if (bitmap != null && !bitmap.isRecycled()) {
                        C8514d.f41514g = null;
                        m44822o(bitmap, uri, bundle.getInt("LOADED_SAMPLE_SIZE"), 0);
                    }
                }
                if (this.f41420t == null) {
                    setImageUriAsync(uri);
                }
            } else {
                int i10 = bundle.getInt("LOADED_IMAGE_RESOURCE");
                if (i10 > 0) {
                    setImageResource(i10);
                } else {
                    Bitmap bitmap2 = (Bitmap) bundle.getParcelable("SET_BITMAP");
                    if (bitmap2 != null) {
                        setBitmap(bitmap2);
                    } else {
                        Uri uri2 = (Uri) bundle.getParcelable("LOADING_IMAGE_URI");
                        if (uri2 != null) {
                            setImageUriAsync(uri2);
                        }
                    }
                }
            }
            this.f41409i = bundle.getInt("DEGREES_ROTATED");
            this.f41402b.setInitialCropWindowRect((Rect) bundle.getParcelable("INITIAL_CROP_RECT"));
            this.f41425y = (RectF) bundle.getParcelable("CROP_WINDOW_RECT");
            this.f41402b.setCropShape(EnumC8502c.valueOf(bundle.getString("CROP_SHAPE")));
            this.f41416p = bundle.getBoolean("CROP_AUTO_ZOOM_ENABLED");
            this.f41417q = bundle.getInt("CROP_MAX_ZOOM");
        }
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        AsyncTaskC8513c asyncTaskC8513c;
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putParcelable("LOADED_IMAGE_URI", this.f41420t);
        bundle.putInt("LOADED_IMAGE_RESOURCE", this.f41412l);
        if (this.f41420t == null && this.f41412l < 1) {
            bundle.putParcelable("SET_BITMAP", this.f41408h);
        }
        if (this.f41420t != null && this.f41408h != null) {
            String string = UUID.randomUUID().toString();
            C8514d.f41514g = new Pair<>(string, new WeakReference(this.f41408h));
            bundle.putString("LOADED_IMAGE_STATE_BITMAP_KEY", string);
        }
        WeakReference<AsyncTaskC8513c> weakReference = this.f41399A;
        if (weakReference != null && (asyncTaskC8513c = weakReference.get()) != null) {
            bundle.putParcelable("LOADING_IMAGE_URI", asyncTaskC8513c.m44869b());
        }
        bundle.putInt("LOADED_SAMPLE_SIZE", this.f41421u);
        bundle.putInt("DEGREES_ROTATED", this.f41409i);
        bundle.putParcelable("INITIAL_CROP_RECT", this.f41402b.getInitialCropWindowRect());
        RectF rectF = C8514d.f41510c;
        rectF.set(this.f41402b.getCropWindowRect());
        this.f41403c.invert(this.f41404d);
        this.f41404d.mapRect(rectF);
        bundle.putParcelable("CROP_WINDOW_RECT", rectF);
        bundle.putString("CROP_SHAPE", this.f41402b.getCropShape().name());
        bundle.putBoolean("CROP_AUTO_ZOOM_ENABLED", this.f41416p);
        bundle.putInt("CROP_MAX_ZOOM", this.f41417q);
        return bundle;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f41426z = i12 > 0 && i13 > 0;
    }

    /* JADX INFO: renamed from: p */
    public final void m44823p() {
        CropOverlayView cropOverlayView = this.f41402b;
        if (cropOverlayView != null) {
            cropOverlayView.setVisibility((!this.f41414n || this.f41408h == null) ? 4 : 0);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m44824q() {
        this.f41405e.setVisibility(this.f41415o && ((this.f41408h == null && this.f41399A != null) || this.f41400B != null) ? 0 : 4);
    }

    /* JADX INFO: renamed from: r */
    public void m44825r(int i10, int i11, EnumC8506g enumC8506g, Uri uri, Bitmap.CompressFormat compressFormat, int i12) {
        if (this.f41408h != null) {
            this.f41401a.clearAnimation();
            WeakReference<AsyncTaskC8512b> weakReference = this.f41400B;
            AsyncTaskC8512b asyncTaskC8512b = weakReference != null ? weakReference.get() : null;
            if (asyncTaskC8512b != null) {
                asyncTaskC8512b.cancel(true);
            }
            EnumC8506g enumC8506g2 = EnumC8506g.NONE;
            int i13 = enumC8506g != enumC8506g2 ? i10 : 0;
            int i14 = enumC8506g != enumC8506g2 ? i11 : 0;
            int width = this.f41408h.getWidth() * this.f41421u;
            int height = this.f41408h.getHeight();
            int i15 = this.f41421u;
            int i16 = height * i15;
            if (this.f41420t == null || (i15 <= 1 && enumC8506g != EnumC8506g.SAMPLING)) {
                this.f41400B = new WeakReference<>(new AsyncTaskC8512b(this, this.f41408h, getCropPoints(), this.f41409i, this.f41402b.m44840m(), this.f41402b.getAspectRatioX(), this.f41402b.getAspectRatioY(), i13, i14, enumC8506g, uri, compressFormat, i12));
            } else {
                this.f41400B = new WeakReference<>(new AsyncTaskC8512b(this, this.f41420t, getCropPoints(), this.f41409i, width, i16, this.f41402b.m44840m(), this.f41402b.getAspectRatioX(), this.f41402b.getAspectRatioY(), i13, i14, enumC8506g, uri, compressFormat, i12));
            }
            this.f41400B.get().execute(new Void[0]);
            m44824q();
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m44826s(boolean z10) {
        Bitmap bitmap = this.f41408h;
        if (bitmap != null && !z10) {
            this.f41402b.m44847t(getWidth(), getHeight(), (bitmap.getWidth() * this.f41421u) / C8514d.m44899y(this.f41406f), (this.f41408h.getHeight() * this.f41421u) / C8514d.m44895u(this.f41406f));
        }
        this.f41402b.m44846s(z10 ? null : this.f41406f, getWidth(), getHeight());
    }

    public void setAutoZoomEnabled(boolean z10) {
        if (this.f41416p != z10) {
            this.f41416p = z10;
            m44814g(false, false);
            this.f41402b.invalidate();
        }
    }

    public void setCropImageOptions(CropImageOptions cropImageOptions) {
        cropImageOptions.validate();
        this.f41413m = cropImageOptions.scaleType;
        this.f41416p = cropImageOptions.autoZoomEnabled;
        this.f41417q = cropImageOptions.maxZoom;
        this.f41414n = cropImageOptions.showCropOverlay;
        this.f41415o = cropImageOptions.showProgressBar;
        this.f41402b.setInitialAttributeValues(cropImageOptions);
    }

    public void setCropRect(Rect rect) {
        this.f41402b.setInitialCropWindowRect(rect);
    }

    public void setCropShape(EnumC8502c enumC8502c) {
        this.f41402b.setCropShape(enumC8502c);
    }

    public void setFixedAspectRatio(boolean z10) {
        this.f41402b.setFixedAspectRatio(z10);
    }

    public void setGuidelines(EnumC8503d enumC8503d) {
        this.f41402b.setGuidelines(enumC8503d);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.f41402b.setInitialCropWindowRect(null);
        setBitmap(bitmap);
    }

    public void setImageResource(int i10) {
        if (i10 != 0) {
            this.f41402b.setInitialCropWindowRect(null);
            m44820m(BitmapFactory.decodeResource(getResources(), i10), i10);
        }
    }

    public void setImageUriAsync(Uri uri) {
        if (uri != null) {
            WeakReference<AsyncTaskC8513c> weakReference = this.f41399A;
            AsyncTaskC8513c asyncTaskC8513c = weakReference != null ? weakReference.get() : null;
            if (asyncTaskC8513c != null) {
                asyncTaskC8513c.cancel(true);
            }
            m44811c();
            this.f41402b.setInitialCropWindowRect(null);
            WeakReference<AsyncTaskC8513c> weakReference2 = new WeakReference<>(new AsyncTaskC8513c(this, uri));
            this.f41399A = weakReference2;
            weakReference2.get().execute(new Void[0]);
            m44824q();
        }
    }

    public void setMaxZoom(int i10) {
        if (this.f41417q == i10 || i10 <= 0) {
            return;
        }
        this.f41417q = i10;
        m44814g(false, false);
        this.f41402b.invalidate();
    }

    public void setMultiTouchEnabled(boolean z10) {
        if (this.f41402b.m44848u(z10)) {
            m44814g(false, false);
            this.f41402b.invalidate();
        }
    }

    public void setOnCropImageCompleteListener(InterfaceC8504e interfaceC8504e) {
        this.f41419s = interfaceC8504e;
    }

    public void setOnSetImageUriCompleteListener(InterfaceC8505f interfaceC8505f) {
        this.f41418r = interfaceC8505f;
    }

    public void setRotatedDegrees(int i10) {
        int i11 = this.f41409i;
        if (i11 != i10) {
            m44818k(i10 - i11);
        }
    }

    public void setScaleType(EnumC8507h enumC8507h) {
        if (enumC8507h != this.f41413m) {
            this.f41413m = enumC8507h;
            this.f41422v = 1.0f;
            this.f41424x = LlmConfig.TEMPERATURE_MIN;
            this.f41423w = LlmConfig.TEMPERATURE_MIN;
            this.f41402b.m44845r();
            requestLayout();
        }
    }

    public void setShowCropOverlay(boolean z10) {
        if (this.f41414n != z10) {
            this.f41414n = z10;
            m44823p();
        }
    }

    public void setShowProgressBar(boolean z10) {
        if (this.f41415o != z10) {
            this.f41415o = z10;
            m44824q();
        }
    }

    public void setSnapRadius(float f10) {
        if (f10 >= LlmConfig.TEMPERATURE_MIN) {
            this.f41402b.setSnapRadius(f10);
        }
    }
}
