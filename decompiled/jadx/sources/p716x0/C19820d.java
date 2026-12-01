package p716x0;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: x0.d */
/* JADX INFO: loaded from: classes.dex */
public class C19820d extends Drawable {

    /* JADX INFO: renamed from: a */
    public float f98614a;

    /* JADX INFO: renamed from: c */
    public final RectF f98616c;

    /* JADX INFO: renamed from: d */
    public final Rect f98617d;

    /* JADX INFO: renamed from: e */
    public float f98618e;

    /* JADX INFO: renamed from: h */
    public ColorStateList f98621h;

    /* JADX INFO: renamed from: i */
    public PorterDuffColorFilter f98622i;

    /* JADX INFO: renamed from: j */
    public ColorStateList f98623j;

    /* JADX INFO: renamed from: f */
    public boolean f98619f = false;

    /* JADX INFO: renamed from: g */
    public boolean f98620g = true;

    /* JADX INFO: renamed from: k */
    public PorterDuff.Mode f98624k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b */
    public final Paint f98615b = new Paint(5);

    public C19820d(ColorStateList colorStateList, float f10) {
        this.f98614a = f10;
        m94483e(colorStateList);
        this.f98616c = new RectF();
        this.f98617d = new Rect();
    }

    /* JADX INFO: renamed from: a */
    public final PorterDuffColorFilter m94479a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* JADX INFO: renamed from: b */
    public ColorStateList m94480b() {
        return this.f98621h;
    }

    /* JADX INFO: renamed from: c */
    public float m94481c() {
        return this.f98618e;
    }

    /* JADX INFO: renamed from: d */
    public float m94482d() {
        return this.f98614a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f98615b;
        if (this.f98622i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f98622i);
            z10 = true;
        }
        RectF rectF = this.f98616c;
        float f10 = this.f98614a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z10) {
            paint.setColorFilter(null);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m94483e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f98621h = colorStateList;
        this.f98615b.setColor(colorStateList.getColorForState(getState(), this.f98621h.getDefaultColor()));
    }

    /* JADX INFO: renamed from: f */
    public void m94484f(ColorStateList colorStateList) {
        m94483e(colorStateList);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: g */
    public void m94485g(float f10, boolean z10, boolean z11) {
        if (f10 == this.f98618e && this.f98619f == z10 && this.f98620g == z11) {
            return;
        }
        this.f98618e = f10;
        this.f98619f = z10;
        this.f98620g = z11;
        m94487i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f98617d, this.f98614a);
    }

    /* JADX INFO: renamed from: h */
    public void m94486h(float f10) {
        if (f10 == this.f98614a) {
            return;
        }
        this.f98614a = f10;
        m94487i(null);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: i */
    public final void m94487i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f98616c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f98617d.set(rect);
        if (this.f98619f) {
            this.f98617d.inset((int) Math.ceil(C19821e.m94488a(this.f98618e, this.f98614a, this.f98620g)), (int) Math.ceil(C19821e.m94489b(this.f98618e, this.f98614a, this.f98620g)));
            this.f98616c.set(this.f98617d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f98623j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f98621h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m94487i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f98621h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z10 = colorForState != this.f98615b.getColor();
        if (z10) {
            this.f98615b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f98623j;
        if (colorStateList2 == null || (mode = this.f98624k) == null) {
            return z10;
        }
        this.f98622i = m94479a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f98615b.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f98615b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f98623j = colorStateList;
        this.f98622i = m94479a(colorStateList, this.f98624k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f98624k = mode;
        this.f98622i = m94479a(this.f98623j, mode);
        invalidateSelf();
    }
}
