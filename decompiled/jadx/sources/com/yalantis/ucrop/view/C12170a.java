package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.yalantis.ucrop.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;
import hk.AsyncTaskC14379a;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.concurrent.Executors;
import p310ek.InterfaceC13392a;
import p310ek.InterfaceC13394c;
import p353gk.C14032a;
import p353gk.C14034c;
import p398ik.C14635b;
import p398ik.C14641h;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.yalantis.ucrop.view.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12170a extends TransformImageView {

    /* JADX INFO: renamed from: A */
    public int f69345A;

    /* JADX INFO: renamed from: B */
    public int f69346B;

    /* JADX INFO: renamed from: C */
    public long f69347C;

    /* JADX INFO: renamed from: r */
    public final RectF f69348r;

    /* JADX INFO: renamed from: s */
    public final Matrix f69349s;

    /* JADX INFO: renamed from: t */
    public float f69350t;

    /* JADX INFO: renamed from: u */
    public float f69351u;

    /* JADX INFO: renamed from: v */
    public InterfaceC13394c f69352v;

    /* JADX INFO: renamed from: w */
    public Runnable f69353w;

    /* JADX INFO: renamed from: x */
    public Runnable f69354x;

    /* JADX INFO: renamed from: y */
    public float f69355y;

    /* JADX INFO: renamed from: z */
    public float f69356z;

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.a$a */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final WeakReference<C12170a> f69357a;

        /* JADX INFO: renamed from: b */
        public final long f69358b;

        /* JADX INFO: renamed from: c */
        public final long f69359c = System.currentTimeMillis();

        /* JADX INFO: renamed from: d */
        public final float f69360d;

        /* JADX INFO: renamed from: e */
        public final float f69361e;

        /* JADX INFO: renamed from: f */
        public final float f69362f;

        /* JADX INFO: renamed from: g */
        public final float f69363g;

        /* JADX INFO: renamed from: h */
        public final float f69364h;

        /* JADX INFO: renamed from: i */
        public final float f69365i;

        /* JADX INFO: renamed from: j */
        public final boolean f69366j;

        public a(C12170a c12170a, long j10, float f10, float f11, float f12, float f13, float f14, float f15, boolean z10) {
            this.f69357a = new WeakReference<>(c12170a);
            this.f69358b = j10;
            this.f69360d = f10;
            this.f69361e = f11;
            this.f69362f = f12;
            this.f69363g = f13;
            this.f69364h = f14;
            this.f69365i = f15;
            this.f69366j = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            C12170a c12170a = this.f69357a.get();
            if (c12170a == null) {
                return;
            }
            float fMin = Math.min(this.f69358b, System.currentTimeMillis() - this.f69359c);
            float fM76190b = C14635b.m76190b(fMin, LlmConfig.TEMPERATURE_MIN, this.f69362f, this.f69358b);
            float fM76190b2 = C14635b.m76190b(fMin, LlmConfig.TEMPERATURE_MIN, this.f69363g, this.f69358b);
            float fM76189a = C14635b.m76189a(fMin, LlmConfig.TEMPERATURE_MIN, this.f69365i, this.f69358b);
            if (fMin < this.f69358b) {
                float[] fArr = c12170a.f69326d;
                c12170a.m66723k(fM76190b - (fArr[0] - this.f69360d), fM76190b2 - (fArr[1] - this.f69361e));
                if (!this.f69366j) {
                    c12170a.m66734B(this.f69364h + fM76189a, c12170a.f69348r.centerX(), c12170a.f69348r.centerY());
                }
                if (c12170a.m66742t()) {
                    return;
                }
                c12170a.post(this);
            }
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.a$b */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final WeakReference<C12170a> f69367a;

        /* JADX INFO: renamed from: b */
        public final long f69368b;

        /* JADX INFO: renamed from: c */
        public final long f69369c = System.currentTimeMillis();

        /* JADX INFO: renamed from: d */
        public final float f69370d;

        /* JADX INFO: renamed from: e */
        public final float f69371e;

        /* JADX INFO: renamed from: f */
        public final float f69372f;

        /* JADX INFO: renamed from: g */
        public final float f69373g;

        public b(C12170a c12170a, long j10, float f10, float f11, float f12, float f13) {
            this.f69367a = new WeakReference<>(c12170a);
            this.f69368b = j10;
            this.f69370d = f10;
            this.f69371e = f11;
            this.f69372f = f12;
            this.f69373g = f13;
        }

        @Override // java.lang.Runnable
        public void run() {
            C12170a c12170a = this.f69367a.get();
            if (c12170a == null) {
                return;
            }
            float fMin = Math.min(this.f69368b, System.currentTimeMillis() - this.f69369c);
            float fM76189a = C14635b.m76189a(fMin, LlmConfig.TEMPERATURE_MIN, this.f69371e, this.f69368b);
            if (fMin >= this.f69368b) {
                c12170a.m66746x();
            } else {
                c12170a.m66734B(this.f69370d + fM76189a, this.f69372f, this.f69373g);
                c12170a.post(this);
            }
        }
    }

    public C12170a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f69348r = new RectF();
        this.f69349s = new Matrix();
        this.f69351u = 10.0f;
        this.f69354x = null;
        this.f69345A = 0;
        this.f69346B = 0;
        this.f69347C = 500L;
    }

    /* JADX INFO: renamed from: A */
    public void m66733A(float f10) {
        m66734B(f10, this.f69348r.centerX(), this.f69348r.centerY());
    }

    /* JADX INFO: renamed from: B */
    public void m66734B(float f10, float f11, float f12) {
        if (f10 <= getMaxScale()) {
            mo66722j(f10 / getCurrentScale(), f11, f12);
        }
    }

    /* JADX INFO: renamed from: C */
    public void m66735C(float f10) {
        m66736D(f10, this.f69348r.centerX(), this.f69348r.centerY());
    }

    /* JADX INFO: renamed from: D */
    public void m66736D(float f10, float f11, float f12) {
        if (f10 >= getMinScale()) {
            mo66722j(f10 / getCurrentScale(), f11, f12);
        }
    }

    public InterfaceC13394c getCropBoundsChangeListener() {
        return this.f69352v;
    }

    public float getMaxScale() {
        return this.f69355y;
    }

    public float getMinScale() {
        return this.f69356z;
    }

    public float getTargetAspectRatio() {
        return this.f69350t;
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    /* JADX INFO: renamed from: h */
    public void mo66720h() {
        super.mo66720h();
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        if (this.f69350t == LlmConfig.TEMPERATURE_MIN) {
            this.f69350t = intrinsicWidth / intrinsicHeight;
        }
        int i10 = this.f69329g;
        float f10 = this.f69350t;
        int i11 = (int) (i10 / f10);
        int i12 = this.f69330h;
        RectF rectF = this.f69348r;
        if (i11 > i12) {
            int i13 = (int) (i12 * f10);
            int i14 = (i10 - i13) / 2;
            rectF.set(i14, LlmConfig.TEMPERATURE_MIN, i13 + i14, i12);
        } else {
            int i15 = (i12 - i11) / 2;
            rectF.set(LlmConfig.TEMPERATURE_MIN, i15, i10, i11 + i15);
        }
        m66739q(intrinsicWidth, intrinsicHeight);
        m66747y(intrinsicWidth, intrinsicHeight);
        InterfaceC13394c interfaceC13394c = this.f69352v;
        if (interfaceC13394c != null) {
            interfaceC13394c.mo66729a(this.f69350t);
        }
        TransformImageView.InterfaceC12167b interfaceC12167b = this.f69331i;
        if (interfaceC12167b != null) {
            interfaceC12167b.mo66667c(getCurrentScale());
            this.f69331i.mo66668d(getCurrentAngle());
        }
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    /* JADX INFO: renamed from: j */
    public void mo66722j(float f10, float f11, float f12) {
        if (f10 > 1.0f && getCurrentScale() * f10 <= getMaxScale()) {
            super.mo66722j(f10, f11, f12);
        } else {
            if (f10 >= 1.0f || getCurrentScale() * f10 < getMinScale()) {
                return;
            }
            super.mo66722j(f10, f11, f12);
        }
    }

    /* JADX INFO: renamed from: o */
    public final float[] m66737o() {
        this.f69349s.reset();
        this.f69349s.setRotate(-getCurrentAngle());
        float[] fArr = this.f69325c;
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        float[] fArrM76231b = C14641h.m76231b(this.f69348r);
        this.f69349s.mapPoints(fArrCopyOf);
        this.f69349s.mapPoints(fArrM76231b);
        RectF rectFM76233d = C14641h.m76233d(fArrCopyOf);
        RectF rectFM76233d2 = C14641h.m76233d(fArrM76231b);
        float f10 = rectFM76233d.left - rectFM76233d2.left;
        float f11 = rectFM76233d.top - rectFM76233d2.top;
        float f12 = rectFM76233d.right - rectFM76233d2.right;
        float f13 = rectFM76233d.bottom - rectFM76233d2.bottom;
        if (f10 <= LlmConfig.TEMPERATURE_MIN) {
            f10 = 0.0f;
        }
        if (f11 <= LlmConfig.TEMPERATURE_MIN) {
            f11 = 0.0f;
        }
        if (f12 >= LlmConfig.TEMPERATURE_MIN) {
            f12 = 0.0f;
        }
        if (f13 >= LlmConfig.TEMPERATURE_MIN) {
            f13 = 0.0f;
        }
        float[] fArr2 = {f10, f11, f12, f13};
        this.f69349s.reset();
        this.f69349s.setRotate(getCurrentAngle());
        this.f69349s.mapPoints(fArr2);
        return fArr2;
    }

    /* JADX INFO: renamed from: p */
    public final void m66738p() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        m66739q(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    /* JADX INFO: renamed from: q */
    public final void m66739q(float f10, float f11) {
        float fMin = Math.min(Math.min(this.f69348r.width() / f10, this.f69348r.width() / f11), Math.min(this.f69348r.height() / f11, this.f69348r.height() / f10));
        this.f69356z = fMin;
        this.f69355y = fMin * this.f69351u;
    }

    /* JADX INFO: renamed from: r */
    public void m66740r() {
        removeCallbacks(this.f69353w);
        removeCallbacks(this.f69354x);
    }

    /* JADX INFO: renamed from: s */
    public void m66741s(Bitmap.CompressFormat compressFormat, int i10, InterfaceC13392a interfaceC13392a) {
        m66740r();
        setImageToWrapCropBounds(false);
        new AsyncTaskC14379a(getContext(), getViewBitmap(), new C14034c(this.f69348r, C14641h.m76233d(this.f69325c), getCurrentScale(), getCurrentAngle()), new C14032a(this.f69345A, this.f69346B, compressFormat, i10, getImageInputPath(), getImageOutputPath(), getExifInfo()), interfaceC13392a).executeOnExecutor(Executors.newCachedThreadPool(), new Void[0]);
    }

    public void setCropBoundsChangeListener(InterfaceC13394c interfaceC13394c) {
        this.f69352v = interfaceC13394c;
    }

    public void setCropRect(RectF rectF) {
        this.f69350t = rectF.width() / rectF.height();
        this.f69348r.set(rectF.left - getPaddingLeft(), rectF.top - getPaddingTop(), rectF.right - getPaddingRight(), rectF.bottom - getPaddingBottom());
        m66738p();
        m66746x();
    }

    public void setImageToWrapCropBounds(boolean z10) {
        float f10;
        float fMax;
        if (!this.f69335m || m66742t()) {
            return;
        }
        float[] fArr = this.f69326d;
        float f11 = fArr[0];
        float f12 = fArr[1];
        float currentScale = getCurrentScale();
        float fCenterX = this.f69348r.centerX() - f11;
        float fCenterY = this.f69348r.centerY() - f12;
        this.f69349s.reset();
        this.f69349s.setTranslate(fCenterX, fCenterY);
        float[] fArr2 = this.f69325c;
        float[] fArrCopyOf = Arrays.copyOf(fArr2, fArr2.length);
        this.f69349s.mapPoints(fArrCopyOf);
        boolean zM66743u = m66743u(fArrCopyOf);
        if (zM66743u) {
            float[] fArrM66737o = m66737o();
            float f13 = -(fArrM66737o[0] + fArrM66737o[2]);
            fCenterY = -(fArrM66737o[1] + fArrM66737o[3]);
            fMax = 0.0f;
            f10 = f13;
        } else {
            RectF rectF = new RectF(this.f69348r);
            this.f69349s.reset();
            this.f69349s.setRotate(getCurrentAngle());
            this.f69349s.mapRect(rectF);
            float[] fArrM76232c = C14641h.m76232c(this.f69325c);
            f10 = fCenterX;
            fMax = (Math.max(rectF.width() / fArrM76232c[0], rectF.height() / fArrM76232c[1]) * currentScale) - currentScale;
        }
        float f14 = fCenterY;
        if (z10) {
            a aVar = new a(this, this.f69347C, f11, f12, f10, f14, currentScale, fMax, zM66743u);
            this.f69353w = aVar;
            post(aVar);
        } else {
            m66723k(f10, f14);
            if (zM66743u) {
                return;
            }
            m66734B(currentScale + fMax, this.f69348r.centerX(), this.f69348r.centerY());
        }
    }

    public void setImageToWrapCropBoundsAnimDuration(long j10) {
        if (j10 > 0) {
            this.f69347C = j10;
        } else {
            C16412h0.m82600a("Animation duration cannot be negative value.");
        }
    }

    public void setMaxResultImageSizeX(int i10) {
        this.f69345A = i10;
    }

    public void setMaxResultImageSizeY(int i10) {
        this.f69346B = i10;
    }

    public void setMaxScaleMultiplier(float f10) {
        this.f69351u = f10;
    }

    public void setTargetAspectRatio(float f10) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            this.f69350t = f10;
            return;
        }
        if (f10 == LlmConfig.TEMPERATURE_MIN) {
            this.f69350t = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
        } else {
            this.f69350t = f10;
        }
        InterfaceC13394c interfaceC13394c = this.f69352v;
        if (interfaceC13394c != null) {
            interfaceC13394c.mo66729a(this.f69350t);
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m66742t() {
        return m66743u(this.f69325c);
    }

    /* JADX INFO: renamed from: u */
    public boolean m66743u(float[] fArr) {
        this.f69349s.reset();
        this.f69349s.setRotate(-getCurrentAngle());
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        this.f69349s.mapPoints(fArrCopyOf);
        float[] fArrM76231b = C14641h.m76231b(this.f69348r);
        this.f69349s.mapPoints(fArrM76231b);
        return C14641h.m76233d(fArrCopyOf).contains(C14641h.m76233d(fArrM76231b));
    }

    /* JADX INFO: renamed from: v */
    public void m66744v(float f10) {
        m66721i(f10, this.f69348r.centerX(), this.f69348r.centerY());
    }

    /* JADX INFO: renamed from: w */
    public void m66745w(TypedArray typedArray) {
        float fAbs = Math.abs(typedArray.getFloat(R$styleable.ucrop_UCropView_ucrop_aspect_ratio_x, LlmConfig.TEMPERATURE_MIN));
        float fAbs2 = Math.abs(typedArray.getFloat(R$styleable.ucrop_UCropView_ucrop_aspect_ratio_y, LlmConfig.TEMPERATURE_MIN));
        if (fAbs == LlmConfig.TEMPERATURE_MIN || fAbs2 == LlmConfig.TEMPERATURE_MIN) {
            this.f69350t = LlmConfig.TEMPERATURE_MIN;
        } else {
            this.f69350t = fAbs / fAbs2;
        }
    }

    /* JADX INFO: renamed from: x */
    public void m66746x() {
        setImageToWrapCropBounds(true);
    }

    /* JADX INFO: renamed from: y */
    public final void m66747y(float f10, float f11) {
        float fWidth = this.f69348r.width();
        float fHeight = this.f69348r.height();
        float fMax = Math.max(this.f69348r.width() / f10, this.f69348r.height() / f11);
        RectF rectF = this.f69348r;
        float f12 = ((fWidth - (f10 * fMax)) / 2.0f) + rectF.left;
        float f13 = ((fHeight - (f11 * fMax)) / 2.0f) + rectF.top;
        this.f69328f.reset();
        this.f69328f.postScale(fMax, fMax);
        this.f69328f.postTranslate(f12, f13);
        setImageMatrix(this.f69328f);
    }

    /* JADX INFO: renamed from: z */
    public void m66748z(float f10, float f11, float f12, long j10) {
        if (f10 > getMaxScale()) {
            f10 = getMaxScale();
        }
        float currentScale = getCurrentScale();
        b bVar = new b(this, j10, currentScale, f10 - currentScale, f11, f12);
        this.f69354x = bVar;
        post(bVar);
    }

    public C12170a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
