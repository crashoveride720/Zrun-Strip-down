package p045c7;

import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import com.zijun.voicelib.llm.LlmConfig;
import p508o6.C16668i;
import p562po.C17519b;

/* JADX INFO: renamed from: c7.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2143h extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: a */
    public final Drawable f9778a;

    /* JADX INFO: renamed from: b */
    public final EnumC2141f f9779b;

    /* JADX INFO: renamed from: c */
    public float f9780c;

    /* JADX INFO: renamed from: d */
    public float f9781d;

    /* JADX INFO: renamed from: e */
    public float f9782e = 1.0f;

    public C2143h(Drawable drawable, EnumC2141f enumC2141f) {
        this.f9778a = drawable;
        this.f9779b = enumC2141f;
        drawable.setCallback(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iSave = canvas.save();
        try {
            canvas.translate(this.f9780c, this.f9781d);
            float f10 = this.f9782e;
            canvas.scale(f10, f10);
            this.f9778a.draw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f9778a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f9778a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f9778a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f9778a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f9778a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Object obj = this.f9778a;
        return (obj instanceof Animatable) && ((Animatable) obj).isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f9778a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        int intrinsicWidth = this.f9778a.getIntrinsicWidth();
        int intrinsicHeight = this.f9778a.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            this.f9778a.setBounds(rect);
            this.f9780c = LlmConfig.TEMPERATURE_MIN;
            this.f9781d = LlmConfig.TEMPERATURE_MIN;
            this.f9782e = 1.0f;
            return;
        }
        int iWidth = rect.width();
        int iHeight = rect.height();
        double dM83509d = C16668i.m83509d(intrinsicWidth, intrinsicHeight, iWidth, iHeight, this.f9779b);
        double d10 = 2;
        int iM85530a = C17519b.m85530a((((double) iWidth) - (((double) intrinsicWidth) * dM83509d)) / d10);
        int iM85530a2 = C17519b.m85530a((((double) iHeight) - (((double) intrinsicHeight) * dM83509d)) / d10);
        this.f9778a.setBounds(iM85530a, iM85530a2, intrinsicWidth + iM85530a, intrinsicHeight + iM85530a2);
        this.f9780c = rect.left;
        this.f9781d = rect.top;
        this.f9782e = (float) dM83509d;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i10) {
        return this.f9778a.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        return this.f9778a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        scheduleSelf(runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f9778a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f9778a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        this.f9778a.setTint(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintBlendMode(BlendMode blendMode) {
        this.f9778a.setTintBlendMode(blendMode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f9778a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f9778a.setTintMode(mode);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Object obj = this.f9778a;
        if (obj instanceof Animatable) {
            ((Animatable) obj).start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Object obj = this.f9778a;
        if (obj instanceof Animatable) {
            ((Animatable) obj).stop();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
