package za;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.ImageView;
import com.github.gzuliyujiang.imagepicker.CropOverlayView;

/* JADX INFO: renamed from: za.b */
/* JADX INFO: loaded from: classes3.dex */
public final class AnimationAnimationListenerC21122b extends Animation implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a */
    public final ImageView f102628a;

    /* JADX INFO: renamed from: b */
    public final CropOverlayView f102629b;

    /* JADX INFO: renamed from: c */
    public final float[] f102630c = new float[8];

    /* JADX INFO: renamed from: d */
    public final float[] f102631d = new float[8];

    /* JADX INFO: renamed from: e */
    public final RectF f102632e = new RectF();

    /* JADX INFO: renamed from: f */
    public final RectF f102633f = new RectF();

    /* JADX INFO: renamed from: g */
    public final float[] f102634g = new float[9];

    /* JADX INFO: renamed from: h */
    public final float[] f102635h = new float[9];

    /* JADX INFO: renamed from: i */
    public final RectF f102636i = new RectF();

    /* JADX INFO: renamed from: j */
    public final float[] f102637j = new float[8];

    /* JADX INFO: renamed from: k */
    public final float[] f102638k = new float[9];

    public AnimationAnimationListenerC21122b(ImageView imageView, CropOverlayView cropOverlayView) {
        this.f102628a = imageView;
        this.f102629b = cropOverlayView;
        setDuration(300L);
        setFillAfter(true);
        setInterpolator(new AccelerateDecelerateInterpolator());
        setAnimationListener(this);
    }

    /* JADX INFO: renamed from: a */
    public void m98639a(float[] fArr, Matrix matrix) {
        System.arraycopy(fArr, 0, this.f102631d, 0, 8);
        this.f102633f.set(this.f102629b.getCropWindowRect());
        matrix.getValues(this.f102635h);
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f10, Transformation transformation) {
        float[] fArr;
        RectF rectF = this.f102636i;
        RectF rectF2 = this.f102632e;
        float f11 = rectF2.left;
        RectF rectF3 = this.f102633f;
        rectF.left = f11 + ((rectF3.left - f11) * f10);
        float f12 = rectF2.top;
        rectF.top = f12 + ((rectF3.top - f12) * f10);
        float f13 = rectF2.right;
        rectF.right = f13 + ((rectF3.right - f13) * f10);
        float f14 = rectF2.bottom;
        rectF.bottom = f14 + ((rectF3.bottom - f14) * f10);
        this.f102629b.setCropWindowRect(rectF);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            fArr = this.f102637j;
            if (i11 >= fArr.length) {
                break;
            }
            float f15 = this.f102630c[i11];
            fArr[i11] = f15 + ((this.f102631d[i11] - f15) * f10);
            i11++;
        }
        this.f102629b.m44846s(fArr, this.f102628a.getWidth(), this.f102628a.getHeight());
        while (true) {
            float[] fArr2 = this.f102638k;
            if (i10 >= fArr2.length) {
                Matrix imageMatrix = this.f102628a.getImageMatrix();
                imageMatrix.setValues(this.f102638k);
                this.f102628a.setImageMatrix(imageMatrix);
                this.f102628a.invalidate();
                this.f102629b.invalidate();
                return;
            }
            float f16 = this.f102634g[i10];
            fArr2[i10] = f16 + ((this.f102635h[i10] - f16) * f10);
            i10++;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m98640b(float[] fArr, Matrix matrix) {
        reset();
        System.arraycopy(fArr, 0, this.f102630c, 0, 8);
        this.f102632e.set(this.f102629b.getCropWindowRect());
        matrix.getValues(this.f102634g);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f102628a.clearAnimation();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
