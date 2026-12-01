package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;
import p355h.C14083a;

/* JADX INFO: loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {

    /* JADX INFO: renamed from: c */
    public C0716c f3296c;

    /* JADX INFO: renamed from: d */
    public boolean f3297d;

    /* JADX INFO: renamed from: e */
    public Drawable f3298e;

    /* JADX INFO: renamed from: f */
    public Drawable f3299f;

    /* JADX INFO: renamed from: g */
    public float f3300g;

    /* JADX INFO: renamed from: h */
    public float f3301h;

    /* JADX INFO: renamed from: i */
    public float f3302i;

    /* JADX INFO: renamed from: j */
    public Path f3303j;

    /* JADX INFO: renamed from: k */
    public ViewOutlineProvider f3304k;

    /* JADX INFO: renamed from: l */
    public RectF f3305l;

    /* JADX INFO: renamed from: m */
    public Drawable[] f3306m;

    /* JADX INFO: renamed from: n */
    public LayerDrawable f3307n;

    /* JADX INFO: renamed from: o */
    public float f3308o;

    /* JADX INFO: renamed from: p */
    public float f3309p;

    /* JADX INFO: renamed from: q */
    public float f3310q;

    /* JADX INFO: renamed from: r */
    public float f3311r;

    /* JADX INFO: renamed from: androidx.constraintlayout.utils.widget.ImageFilterView$a */
    public class C0714a extends ViewOutlineProvider {
        public C0714a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int width = ImageFilterView.this.getWidth();
            int height = ImageFilterView.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * ImageFilterView.this.f3301h) / 2.0f);
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.utils.widget.ImageFilterView$b */
    public class C0715b extends ViewOutlineProvider {
        public C0715b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), ImageFilterView.this.f3302i);
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.utils.widget.ImageFilterView$c */
    public static class C0716c {

        /* JADX INFO: renamed from: a */
        public float[] f3314a = new float[20];

        /* JADX INFO: renamed from: b */
        public ColorMatrix f3315b = new ColorMatrix();

        /* JADX INFO: renamed from: c */
        public ColorMatrix f3316c = new ColorMatrix();

        /* JADX INFO: renamed from: d */
        public float f3317d = 1.0f;

        /* JADX INFO: renamed from: e */
        public float f3318e = 1.0f;

        /* JADX INFO: renamed from: f */
        public float f3319f = 1.0f;

        /* JADX INFO: renamed from: g */
        public float f3320g = 1.0f;

        /* JADX INFO: renamed from: a */
        public final void m3523a(float f10) {
            float[] fArr = this.f3314a;
            fArr[0] = f10;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f10;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = f10;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        /* JADX INFO: renamed from: b */
        public final void m3524b(float f10) {
            float f11 = 1.0f - f10;
            float f12 = 0.2999f * f11;
            float f13 = 0.587f * f11;
            float f14 = f11 * 0.114f;
            float[] fArr = this.f3314a;
            fArr[0] = f12 + f10;
            fArr[1] = f13;
            fArr[2] = f14;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f12;
            fArr[6] = f13 + f10;
            fArr[7] = f14;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f12;
            fArr[11] = f13;
            fArr[12] = f14 + f10;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        /* JADX INFO: renamed from: c */
        public void m3525c(ImageView imageView) {
            boolean z10;
            this.f3315b.reset();
            float f10 = this.f3318e;
            boolean z11 = true;
            if (f10 != 1.0f) {
                m3524b(f10);
                this.f3315b.set(this.f3314a);
                z10 = true;
            } else {
                z10 = false;
            }
            float f11 = this.f3319f;
            if (f11 != 1.0f) {
                this.f3316c.setScale(f11, f11, f11, 1.0f);
                this.f3315b.postConcat(this.f3316c);
                z10 = true;
            }
            float f12 = this.f3320g;
            if (f12 != 1.0f) {
                m3526d(f12);
                this.f3316c.set(this.f3314a);
                this.f3315b.postConcat(this.f3316c);
                z10 = true;
            }
            float f13 = this.f3317d;
            if (f13 != 1.0f) {
                m3523a(f13);
                this.f3316c.set(this.f3314a);
                this.f3315b.postConcat(this.f3316c);
            } else {
                z11 = z10;
            }
            if (z11) {
                imageView.setColorFilter(new ColorMatrixColorFilter(this.f3315b));
            } else {
                imageView.clearColorFilter();
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m3526d(float f10) {
            float fLog;
            float fPow;
            float fLog2;
            if (f10 <= LlmConfig.TEMPERATURE_MIN) {
                f10 = 0.01f;
            }
            float f11 = (5000.0f / f10) / 100.0f;
            if (f11 > 66.0f) {
                double d10 = f11 - 60.0f;
                fPow = ((float) Math.pow(d10, -0.13320475816726685d)) * 329.69873f;
                fLog = ((float) Math.pow(d10, 0.07551485300064087d)) * 288.12216f;
            } else {
                fLog = (((float) Math.log(f11)) * 99.4708f) - 161.11957f;
                fPow = 255.0f;
            }
            if (f11 < 66.0f) {
                fLog2 = f11 > 19.0f ? (((float) Math.log(f11 - 10.0f)) * 138.51773f) - 305.0448f : 0.0f;
            } else {
                fLog2 = 255.0f;
            }
            float fMin = Math.min(255.0f, Math.max(fPow, LlmConfig.TEMPERATURE_MIN));
            float fMin2 = Math.min(255.0f, Math.max(fLog, LlmConfig.TEMPERATURE_MIN));
            float fMin3 = Math.min(255.0f, Math.max(fLog2, LlmConfig.TEMPERATURE_MIN));
            float fLog3 = (((float) Math.log(50.0f)) * 99.4708f) - 161.11957f;
            float fLog4 = (((float) Math.log(40.0f)) * 138.51773f) - 305.0448f;
            float fMin4 = Math.min(255.0f, Math.max(255.0f, LlmConfig.TEMPERATURE_MIN));
            float fMin5 = Math.min(255.0f, Math.max(fLog3, LlmConfig.TEMPERATURE_MIN));
            float fMin6 = fMin3 / Math.min(255.0f, Math.max(fLog4, LlmConfig.TEMPERATURE_MIN));
            float[] fArr = this.f3314a;
            fArr[0] = fMin / fMin4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = fMin2 / fMin5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = fMin6;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3296c = new C0716c();
        this.f3297d = true;
        this.f3298e = null;
        this.f3299f = null;
        this.f3300g = LlmConfig.TEMPERATURE_MIN;
        this.f3301h = LlmConfig.TEMPERATURE_MIN;
        this.f3302i = Float.NaN;
        this.f3306m = new Drawable[2];
        this.f3308o = Float.NaN;
        this.f3309p = Float.NaN;
        this.f3310q = Float.NaN;
        this.f3311r = Float.NaN;
        init(context, attributeSet);
    }

    private void setOverlay(boolean z10) {
        this.f3297d = z10;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    /* JADX INFO: renamed from: e */
    public final void m3521e() {
        if (Float.isNaN(this.f3308o) && Float.isNaN(this.f3309p) && Float.isNaN(this.f3310q) && Float.isNaN(this.f3311r)) {
            return;
        }
        boolean zIsNaN = Float.isNaN(this.f3308o);
        float f10 = LlmConfig.TEMPERATURE_MIN;
        float f11 = zIsNaN ? 0.0f : this.f3308o;
        float f12 = Float.isNaN(this.f3309p) ? 0.0f : this.f3309p;
        float f13 = Float.isNaN(this.f3310q) ? 1.0f : this.f3310q;
        if (!Float.isNaN(this.f3311r)) {
            f10 = this.f3311r;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth();
        float height = getHeight();
        float f14 = f13 * (intrinsicWidth * height < intrinsicHeight * width ? width / intrinsicWidth : height / intrinsicHeight);
        matrix.postScale(f14, f14);
        float f15 = intrinsicWidth * f14;
        float f16 = f14 * intrinsicHeight;
        matrix.postTranslate((((f11 * (width - f15)) + width) - f15) * 0.5f, (((f12 * (height - f16)) + height) - f16) * 0.5f);
        matrix.postRotate(f10, width / 2.0f, height / 2.0f);
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* JADX INFO: renamed from: f */
    public final void m3522f() {
        if (Float.isNaN(this.f3308o) && Float.isNaN(this.f3309p) && Float.isNaN(this.f3310q) && Float.isNaN(this.f3311r)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            m3521e();
        }
    }

    public float getBrightness() {
        return this.f3296c.f3317d;
    }

    public float getContrast() {
        return this.f3296c.f3319f;
    }

    public float getCrossfade() {
        return this.f3300g;
    }

    public float getImagePanX() {
        return this.f3308o;
    }

    public float getImagePanY() {
        return this.f3309p;
    }

    public float getImageRotate() {
        return this.f3311r;
    }

    public float getImageZoom() {
        return this.f3310q;
    }

    public float getRound() {
        return this.f3302i;
    }

    public float getRoundPercent() {
        return this.f3301h;
    }

    public float getSaturation() {
        return this.f3296c.f3318e;
    }

    public float getWarmth() {
        return this.f3296c.f3320g;
    }

    public final void init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ImageFilterView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            this.f3298e = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ImageFilterView_altSrc);
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ImageFilterView_crossfade) {
                    this.f3300g = typedArrayObtainStyledAttributes.getFloat(index, LlmConfig.TEMPERATURE_MIN);
                } else if (index == R$styleable.ImageFilterView_warmth) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, LlmConfig.TEMPERATURE_MIN));
                } else if (index == R$styleable.ImageFilterView_saturation) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, LlmConfig.TEMPERATURE_MIN));
                } else if (index == R$styleable.ImageFilterView_contrast) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, LlmConfig.TEMPERATURE_MIN));
                } else if (index == R$styleable.ImageFilterView_brightness) {
                    setBrightness(typedArrayObtainStyledAttributes.getFloat(index, LlmConfig.TEMPERATURE_MIN));
                } else if (index == R$styleable.ImageFilterView_round) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, LlmConfig.TEMPERATURE_MIN));
                } else if (index == R$styleable.ImageFilterView_roundPercent) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, LlmConfig.TEMPERATURE_MIN));
                } else if (index == R$styleable.ImageFilterView_overlay) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.f3297d));
                } else if (index == R$styleable.ImageFilterView_imagePanX) {
                    setImagePanX(typedArrayObtainStyledAttributes.getFloat(index, this.f3308o));
                } else if (index == R$styleable.ImageFilterView_imagePanY) {
                    setImagePanY(typedArrayObtainStyledAttributes.getFloat(index, this.f3309p));
                } else if (index == R$styleable.ImageFilterView_imageRotate) {
                    setImageRotate(typedArrayObtainStyledAttributes.getFloat(index, this.f3311r));
                } else if (index == R$styleable.ImageFilterView_imageZoom) {
                    setImageZoom(typedArrayObtainStyledAttributes.getFloat(index, this.f3310q));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f3299f = drawable;
            if (this.f3298e == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.f3299f = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.f3306m;
                    Drawable drawableMutate = drawable2.mutate();
                    this.f3299f = drawableMutate;
                    drawableArr[0] = drawableMutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.f3306m;
            Drawable drawableMutate2 = getDrawable().mutate();
            this.f3299f = drawableMutate2;
            drawableArr2[0] = drawableMutate2;
            this.f3306m[1] = this.f3298e.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.f3306m);
            this.f3307n = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f3300g * 255.0f));
            if (!this.f3297d) {
                this.f3307n.getDrawable(0).setAlpha((int) ((1.0f - this.f3300g) * 255.0f));
            }
            super.setImageDrawable(this.f3307n);
        }
    }

    @Override // android.view.View
    public void layout(int i10, int i11, int i12, int i13) {
        super.layout(i10, i11, i12, i13);
        m3521e();
    }

    public void setAltImageDrawable(Drawable drawable) {
        Drawable drawableMutate = drawable.mutate();
        this.f3298e = drawableMutate;
        Drawable[] drawableArr = this.f3306m;
        drawableArr[0] = this.f3299f;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.f3306m);
        this.f3307n = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f3300g);
    }

    public void setAltImageResource(int i10) {
        Drawable drawableM74069b = C14083a.m74069b(getContext(), i10);
        this.f3298e = drawableM74069b;
        setAltImageDrawable(drawableM74069b);
    }

    public void setBrightness(float f10) {
        C0716c c0716c = this.f3296c;
        c0716c.f3317d = f10;
        c0716c.m3525c(this);
    }

    public void setContrast(float f10) {
        C0716c c0716c = this.f3296c;
        c0716c.f3319f = f10;
        c0716c.m3525c(this);
    }

    public void setCrossfade(float f10) {
        this.f3300g = f10;
        if (this.f3306m != null) {
            if (!this.f3297d) {
                this.f3307n.getDrawable(0).setAlpha((int) ((1.0f - this.f3300g) * 255.0f));
            }
            this.f3307n.getDrawable(1).setAlpha((int) (this.f3300g * 255.0f));
            super.setImageDrawable(this.f3307n);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f3298e == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f3299f = drawableMutate;
        Drawable[] drawableArr = this.f3306m;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f3298e;
        LayerDrawable layerDrawable = new LayerDrawable(this.f3306m);
        this.f3307n = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f3300g);
    }

    public void setImagePanX(float f10) {
        this.f3308o = f10;
        m3522f();
    }

    public void setImagePanY(float f10) {
        this.f3309p = f10;
        m3522f();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        if (this.f3298e == null) {
            super.setImageResource(i10);
            return;
        }
        Drawable drawableMutate = C14083a.m74069b(getContext(), i10).mutate();
        this.f3299f = drawableMutate;
        Drawable[] drawableArr = this.f3306m;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f3298e;
        LayerDrawable layerDrawable = new LayerDrawable(this.f3306m);
        this.f3307n = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f3300g);
    }

    public void setImageRotate(float f10) {
        this.f3311r = f10;
        m3522f();
    }

    public void setImageZoom(float f10) {
        this.f3310q = f10;
        m3522f();
    }

    public void setRound(float f10) {
        if (Float.isNaN(f10)) {
            this.f3302i = f10;
            float f11 = this.f3301h;
            this.f3301h = -1.0f;
            setRoundPercent(f11);
            return;
        }
        boolean z10 = this.f3302i != f10;
        this.f3302i = f10;
        if (f10 != LlmConfig.TEMPERATURE_MIN) {
            if (this.f3303j == null) {
                this.f3303j = new Path();
            }
            if (this.f3305l == null) {
                this.f3305l = new RectF();
            }
            if (this.f3304k == null) {
                C0715b c0715b = new C0715b();
                this.f3304k = c0715b;
                setOutlineProvider(c0715b);
            }
            setClipToOutline(true);
            this.f3305l.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, getWidth(), getHeight());
            this.f3303j.reset();
            Path path = this.f3303j;
            RectF rectF = this.f3305l;
            float f12 = this.f3302i;
            path.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f10) {
        boolean z10 = this.f3301h != f10;
        this.f3301h = f10;
        if (f10 != LlmConfig.TEMPERATURE_MIN) {
            if (this.f3303j == null) {
                this.f3303j = new Path();
            }
            if (this.f3305l == null) {
                this.f3305l = new RectF();
            }
            if (this.f3304k == null) {
                C0714a c0714a = new C0714a();
                this.f3304k = c0714a;
                setOutlineProvider(c0714a);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f3301h) / 2.0f;
            this.f3305l.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, width, height);
            this.f3303j.reset();
            this.f3303j.addRoundRect(this.f3305l, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f10) {
        C0716c c0716c = this.f3296c;
        c0716c.f3318e = f10;
        c0716c.m3525c(this);
    }

    public void setWarmth(float f10) {
        C0716c c0716c = this.f3296c;
        c0716c.f3320g = f10;
        c0716c.m3525c(this);
    }
}
