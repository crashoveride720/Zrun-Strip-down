package p375hj;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;

/* JADX INFO: renamed from: hj.b */
/* JADX INFO: loaded from: classes3.dex */
public class C14378b extends AbstractC14377a implements Animatable, ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: e */
    public ValueAnimator f79079e;

    /* JADX INFO: renamed from: b */
    public int f79076b = 0;

    /* JADX INFO: renamed from: c */
    public int f79077c = 0;

    /* JADX INFO: renamed from: d */
    public int f79078d = 0;

    /* JADX INFO: renamed from: f */
    public Path f79080f = new Path();

    public C14378b() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(30, 3600);
        this.f79079e = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(10000L);
        this.f79079e.setInterpolator(null);
        this.f79079e.setRepeatCount(-1);
        this.f79079e.setRepeatMode(1);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        float f10 = iWidth;
        float fMax = Math.max(1.0f, f10 / 22.0f);
        if (this.f79076b != iWidth || this.f79077c != iHeight) {
            this.f79080f.reset();
            Path path = this.f79080f;
            float f11 = f10 - fMax;
            float f12 = iHeight / 2.0f;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(f11, f12, fMax, direction);
            float f13 = f10 - (5.0f * fMax);
            this.f79080f.addRect(f13, f12 - fMax, f11, f12 + fMax, direction);
            this.f79080f.addCircle(f13, f12, fMax, direction);
            this.f79076b = iWidth;
            this.f79077c = iHeight;
        }
        canvas.save();
        float f14 = f10 / 2.0f;
        float f15 = iHeight / 2.0f;
        canvas.rotate(this.f79078d, f14, f15);
        for (int i10 = 0; i10 < 12; i10++) {
            this.f79075a.setAlpha((i10 + 5) * 17);
            canvas.rotate(30.0f, f14, f15);
            canvas.drawPath(this.f79080f, this.f79075a);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f79079e.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f79078d = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f79079e.isRunning()) {
            return;
        }
        this.f79079e.addUpdateListener(this);
        this.f79079e.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f79079e.isRunning()) {
            this.f79079e.removeAllListeners();
            this.f79079e.removeAllUpdateListeners();
            this.f79079e.cancel();
        }
    }
}
