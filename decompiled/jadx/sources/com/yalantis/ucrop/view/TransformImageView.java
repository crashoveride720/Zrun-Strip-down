package com.yalantis.ucrop.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.zijun.voicelib.llm.LlmConfig;
import p310ek.InterfaceC13393b;
import p353gk.C14033b;
import p398ik.C14634a;
import p398ik.C14637d;
import p398ik.C14641h;

/* JADX INFO: loaded from: classes5.dex */
public class TransformImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: c */
    public final float[] f69325c;

    /* JADX INFO: renamed from: d */
    public final float[] f69326d;

    /* JADX INFO: renamed from: e */
    public final float[] f69327e;

    /* JADX INFO: renamed from: f */
    public Matrix f69328f;

    /* JADX INFO: renamed from: g */
    public int f69329g;

    /* JADX INFO: renamed from: h */
    public int f69330h;

    /* JADX INFO: renamed from: i */
    public InterfaceC12167b f69331i;

    /* JADX INFO: renamed from: j */
    public float[] f69332j;

    /* JADX INFO: renamed from: k */
    public float[] f69333k;

    /* JADX INFO: renamed from: l */
    public boolean f69334l;

    /* JADX INFO: renamed from: m */
    public boolean f69335m;

    /* JADX INFO: renamed from: n */
    public int f69336n;

    /* JADX INFO: renamed from: o */
    public String f69337o;

    /* JADX INFO: renamed from: p */
    public String f69338p;

    /* JADX INFO: renamed from: q */
    public C14033b f69339q;

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.TransformImageView$a */
    public class C12166a implements InterfaceC13393b {
        public C12166a() {
        }

        @Override // p310ek.InterfaceC13393b
        /* JADX INFO: renamed from: a */
        public void mo66678a(Exception exc) {
            Log.e("TransformImageView", "onFailure: setImageUri", exc);
            InterfaceC12167b interfaceC12167b = TransformImageView.this.f69331i;
            if (interfaceC12167b != null) {
                interfaceC12167b.mo66666b(exc);
            }
        }

        @Override // p310ek.InterfaceC13393b
        /* JADX INFO: renamed from: b */
        public void mo66679b(Bitmap bitmap, C14033b c14033b, String str, String str2) {
            TransformImageView.this.f69337o = str;
            TransformImageView.this.f69338p = str2;
            TransformImageView.this.f69339q = c14033b;
            TransformImageView transformImageView = TransformImageView.this;
            transformImageView.f69334l = true;
            transformImageView.setImageBitmap(bitmap);
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.TransformImageView$b */
    public interface InterfaceC12167b {
        /* JADX INFO: renamed from: a */
        void mo66665a();

        /* JADX INFO: renamed from: b */
        void mo66666b(Exception exc);

        /* JADX INFO: renamed from: c */
        void mo66667c(float f10);

        /* JADX INFO: renamed from: d */
        void mo66668d(float f10);
    }

    public TransformImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f69325c = new float[8];
        this.f69326d = new float[2];
        this.f69327e = new float[9];
        this.f69328f = new Matrix();
        this.f69334l = false;
        this.f69335m = false;
        this.f69336n = 0;
        mo66699g();
    }

    /* JADX INFO: renamed from: f */
    public float m66719f(Matrix matrix, int i10) {
        matrix.getValues(this.f69327e);
        return this.f69327e[i10];
    }

    /* JADX INFO: renamed from: g */
    public void mo66699g() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public float getCurrentAngle() {
        return getMatrixAngle(this.f69328f);
    }

    public float getCurrentScale() {
        return getMatrixScale(this.f69328f);
    }

    public C14033b getExifInfo() {
        return this.f69339q;
    }

    public String getImageInputPath() {
        return this.f69337o;
    }

    public String getImageOutputPath() {
        return this.f69338p;
    }

    public float getMatrixAngle(Matrix matrix) {
        return (float) (-(Math.atan2(m66719f(matrix, 1), m66719f(matrix, 0)) * 57.29577951308232d));
    }

    public float getMatrixScale(Matrix matrix) {
        return (float) Math.sqrt(Math.pow(m66719f(matrix, 0), 2.0d) + Math.pow(m66719f(matrix, 3), 2.0d));
    }

    public int getMaxBitmapSize() {
        if (this.f69336n <= 0) {
            this.f69336n = C14634a.m76182b(getContext());
        }
        return this.f69336n;
    }

    public Bitmap getViewBitmap() {
        if (getDrawable() == null || !(getDrawable() instanceof C14637d)) {
            return null;
        }
        return ((C14637d) getDrawable()).m76193a();
    }

    /* JADX INFO: renamed from: h */
    public void mo66720h() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        Log.d("TransformImageView", String.format("Image size: [%d:%d]", Integer.valueOf((int) intrinsicWidth), Integer.valueOf((int) intrinsicHeight)));
        RectF rectF = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, intrinsicWidth, intrinsicHeight);
        this.f69332j = C14641h.m76231b(rectF);
        this.f69333k = C14641h.m76230a(rectF);
        this.f69335m = true;
        InterfaceC12167b interfaceC12167b = this.f69331i;
        if (interfaceC12167b != null) {
            interfaceC12167b.mo66665a();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m66721i(float f10, float f11, float f12) {
        if (f10 != LlmConfig.TEMPERATURE_MIN) {
            this.f69328f.postRotate(f10, f11, f12);
            setImageMatrix(this.f69328f);
            InterfaceC12167b interfaceC12167b = this.f69331i;
            if (interfaceC12167b != null) {
                interfaceC12167b.mo66668d(getMatrixAngle(this.f69328f));
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void mo66722j(float f10, float f11, float f12) {
        if (f10 != LlmConfig.TEMPERATURE_MIN) {
            this.f69328f.postScale(f10, f10, f11, f12);
            setImageMatrix(this.f69328f);
            InterfaceC12167b interfaceC12167b = this.f69331i;
            if (interfaceC12167b != null) {
                interfaceC12167b.mo66667c(getMatrixScale(this.f69328f));
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m66723k(float f10, float f11) {
        if (f10 == LlmConfig.TEMPERATURE_MIN && f11 == LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        this.f69328f.postTranslate(f10, f11);
        setImageMatrix(this.f69328f);
    }

    /* JADX INFO: renamed from: l */
    public void m66724l(Uri uri, Uri uri2) throws Exception {
        int maxBitmapSize = getMaxBitmapSize();
        C14634a.m76184d(getContext(), uri, uri2, maxBitmapSize, maxBitmapSize, new C12166a());
    }

    /* JADX INFO: renamed from: m */
    public final void m66725m() {
        this.f69328f.mapPoints(this.f69325c, this.f69332j);
        this.f69328f.mapPoints(this.f69326d, this.f69333k);
    }

    @Override // android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10 || (this.f69334l && !this.f69335m)) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            this.f69329g = width - paddingLeft;
            this.f69330h = height - paddingTop;
            mo66720h();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageDrawable(new C14637d(bitmap));
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        super.setImageMatrix(matrix);
        this.f69328f.set(matrix);
        m66725m();
    }

    public void setMaxBitmapSize(int i10) {
        this.f69336n = i10;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        } else {
            Log.w("TransformImageView", "Invalid ScaleType. Only ScaleType.MATRIX can be used");
        }
    }

    public void setTransformImageListener(InterfaceC12167b interfaceC12167b) {
        this.f69331i = interfaceC12167b;
    }

    public TransformImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TransformImageView(Context context) {
        this(context, null);
    }
}
