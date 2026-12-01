package p325f7;

import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import androidx.vectordrawable.graphics.drawable.AbstractC1238b;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import p045c7.EnumC2141f;
import p490n6.C16412h0;
import p508o6.C16668i;
import p562po.C17519b;
import p614rp.C18211b1;
import to.C18912h;

/* JADX INFO: renamed from: f7.a */
/* JADX INFO: loaded from: classes.dex */
public final class C13583a extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: m */
    public static final a f76077m = new a(null);

    /* JADX INFO: renamed from: a */
    public final EnumC2141f f76078a;

    /* JADX INFO: renamed from: b */
    public final int f76079b;

    /* JADX INFO: renamed from: c */
    public final boolean f76080c;

    /* JADX INFO: renamed from: d */
    public final boolean f76081d;

    /* JADX INFO: renamed from: e */
    public final List<AbstractC1238b> f76082e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final int f76083f;

    /* JADX INFO: renamed from: g */
    public final int f76084g;

    /* JADX INFO: renamed from: h */
    public long f76085h;

    /* JADX INFO: renamed from: i */
    public int f76086i;

    /* JADX INFO: renamed from: j */
    public int f76087j;

    /* JADX INFO: renamed from: k */
    public Drawable f76088k;

    /* JADX INFO: renamed from: l */
    public final Drawable f76089l;

    public C13583a(Drawable drawable, Drawable drawable2, EnumC2141f enumC2141f, int i10, boolean z10, boolean z11) {
        this.f76078a = enumC2141f;
        this.f76079b = i10;
        this.f76080c = z10;
        this.f76081d = z11;
        this.f76083f = m72693a(drawable != null ? Integer.valueOf(drawable.getIntrinsicWidth()) : null, drawable2 != null ? Integer.valueOf(drawable2.getIntrinsicWidth()) : null);
        this.f76084g = m72693a(drawable != null ? Integer.valueOf(drawable.getIntrinsicHeight()) : null, drawable2 != null ? Integer.valueOf(drawable2.getIntrinsicHeight()) : null);
        this.f76086i = 255;
        this.f76088k = drawable != null ? drawable.mutate() : null;
        Drawable drawableMutate = drawable2 != null ? drawable2.mutate() : null;
        this.f76089l = drawableMutate;
        if (i10 <= 0) {
            C16412h0.m82600a("durationMillis must be > 0.");
            throw null;
        }
        Drawable drawable3 = this.f76088k;
        if (drawable3 != null) {
            drawable3.setCallback(this);
        }
        if (drawableMutate != null) {
            drawableMutate.setCallback(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m72693a(Integer num, Integer num2) {
        if (this.f76081d || ((num == null || num.intValue() != -1) && (num2 == null || num2.intValue() != -1))) {
            return Math.max(num != null ? num.intValue() : -1, num2 != null ? num2.intValue() : -1);
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public final void m72694b() {
        this.f76087j = 2;
        this.f76088k = null;
        List<AbstractC1238b> list = this.f76082e;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            list.get(i10).onAnimationEnd(this);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m72695c(Drawable drawable, Rect rect) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            drawable.setBounds(rect);
            return;
        }
        int iWidth = rect.width();
        int iHeight = rect.height();
        double dM83509d = C16668i.m83509d(intrinsicWidth, intrinsicHeight, iWidth, iHeight, this.f76078a);
        double d10 = 2;
        int iM85530a = C17519b.m85530a((((double) iWidth) - (((double) intrinsicWidth) * dM83509d)) / d10);
        int iM85530a2 = C17519b.m85530a((((double) iHeight) - (dM83509d * ((double) intrinsicHeight))) / d10);
        drawable.setBounds(rect.left + iM85530a, rect.top + iM85530a2, rect.right - iM85530a, rect.bottom - iM85530a2);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable;
        int i10 = this.f76087j;
        if (i10 == 0) {
            Drawable drawable2 = this.f76088k;
            if (drawable2 != null) {
                drawable2.setAlpha(this.f76086i);
                int iSave = canvas.save();
                try {
                    drawable2.draw(canvas);
                    return;
                } finally {
                    canvas.restoreToCount(iSave);
                }
            }
            return;
        }
        if (i10 == 2) {
            Drawable drawable3 = this.f76089l;
            if (drawable3 != null) {
                drawable3.setAlpha(this.f76086i);
                int iSave2 = canvas.save();
                try {
                    drawable3.draw(canvas);
                    return;
                } finally {
                    canvas.restoreToCount(iSave2);
                }
            }
            return;
        }
        double dUptimeMillis = (SystemClock.uptimeMillis() - this.f76085h) / ((double) this.f76079b);
        double dM91898j = C18912h.m91898j(dUptimeMillis, 0.0d, 1.0d);
        int i11 = this.f76086i;
        int i12 = (int) (dM91898j * ((double) i11));
        if (this.f76080c) {
            i11 -= i12;
        }
        boolean z10 = dUptimeMillis >= 1.0d;
        if (!z10 && (drawable = this.f76088k) != null) {
            drawable.setAlpha(i11);
            int iSave3 = canvas.save();
            try {
                drawable.draw(canvas);
                canvas.restoreToCount(iSave3);
            } catch (Throwable th2) {
                canvas.restoreToCount(iSave3);
                throw th2;
            }
        }
        Drawable drawable4 = this.f76089l;
        if (drawable4 != null) {
            drawable4.setAlpha(i12);
            int iSave4 = canvas.save();
            try {
                drawable4.draw(canvas);
                canvas.restoreToCount(iSave4);
            } catch (Throwable th3) {
                canvas.restoreToCount(iSave4);
                throw th3;
            }
        }
        if (z10) {
            m72694b();
        } else {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f76086i;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        ColorFilter colorFilter;
        Drawable drawable;
        int i10 = this.f76087j;
        if (i10 == 0) {
            Drawable drawable2 = this.f76088k;
            if (drawable2 != null) {
                return drawable2.getColorFilter();
            }
            return null;
        }
        if (i10 != 1) {
            if (i10 == 2 && (drawable = this.f76089l) != null) {
                return drawable.getColorFilter();
            }
            return null;
        }
        Drawable drawable3 = this.f76089l;
        if (drawable3 != null && (colorFilter = drawable3.getColorFilter()) != null) {
            return colorFilter;
        }
        Drawable drawable4 = this.f76088k;
        if (drawable4 != null) {
            return drawable4.getColorFilter();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f76084g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f76083f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f76088k;
        Drawable drawable2 = this.f76089l;
        int i10 = this.f76087j;
        if (i10 == 0) {
            if (drawable != null) {
                return drawable.getOpacity();
            }
            return -2;
        }
        if (i10 == 2) {
            if (drawable2 != null) {
                return drawable2.getOpacity();
            }
            return -2;
        }
        if (drawable != null && drawable2 != null) {
            return Drawable.resolveOpacity(drawable.getOpacity(), drawable2.getOpacity());
        }
        if (drawable != null) {
            return drawable.getOpacity();
        }
        if (drawable2 != null) {
            return drawable2.getOpacity();
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f76087j == 1;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f76088k;
        if (drawable != null ? drawable.isStateful() : false) {
            return true;
        }
        Drawable drawable2 = this.f76089l;
        return drawable2 != null ? drawable2.isStateful() : false;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f76088k;
        if (drawable != null) {
            m72695c(drawable, rect);
        }
        Drawable drawable2 = this.f76089l;
        if (drawable2 != null) {
            m72695c(drawable2, rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i10) {
        Drawable drawable = this.f76088k;
        boolean level = drawable != null ? drawable.setLevel(i10) : false;
        Drawable drawable2 = this.f76089l;
        return level || (drawable2 != null ? drawable2.setLevel(i10) : false);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f76088k;
        boolean state = drawable != null ? drawable.setState(iArr) : false;
        Drawable drawable2 = this.f76089l;
        return state || (drawable2 != null ? drawable2.setState(iArr) : false);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        scheduleSelf(runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 < 0 || i10 >= 256) {
            C18211b1.m88531a("Invalid alpha: ", i10);
        } else {
            this.f76086i = i10;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f76088k;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
        Drawable drawable2 = this.f76089l;
        if (drawable2 != null) {
            drawable2.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.f76088k;
        if (drawable != null) {
            drawable.setTint(i10);
        }
        Drawable drawable2 = this.f76089l;
        if (drawable2 != null) {
            drawable2.setTint(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintBlendMode(BlendMode blendMode) {
        Drawable drawable = this.f76088k;
        if (drawable != null) {
            drawable.setTintBlendMode(blendMode);
        }
        Drawable drawable2 = this.f76089l;
        if (drawable2 != null) {
            drawable2.setTintBlendMode(blendMode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f76088k;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
        Drawable drawable2 = this.f76089l;
        if (drawable2 != null) {
            drawable2.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f76088k;
        if (drawable != null) {
            drawable.setTintMode(mode);
        }
        Drawable drawable2 = this.f76089l;
        if (drawable2 != null) {
            drawable2.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Object obj = this.f76088k;
        Animatable animatable = obj instanceof Animatable ? (Animatable) obj : null;
        if (animatable != null) {
            animatable.start();
        }
        Object obj2 = this.f76089l;
        Animatable animatable2 = obj2 instanceof Animatable ? (Animatable) obj2 : null;
        if (animatable2 != null) {
            animatable2.start();
        }
        if (this.f76087j != 0) {
            return;
        }
        this.f76087j = 1;
        this.f76085h = SystemClock.uptimeMillis();
        List<AbstractC1238b> list = this.f76082e;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            list.get(i10).onAnimationStart(this);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Object obj = this.f76088k;
        Animatable animatable = obj instanceof Animatable ? (Animatable) obj : null;
        if (animatable != null) {
            animatable.stop();
        }
        Object obj2 = this.f76089l;
        Animatable animatable2 = obj2 instanceof Animatable ? (Animatable) obj2 : null;
        if (animatable2 != null) {
            animatable2.stop();
        }
        if (this.f76087j != 2) {
            m72694b();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    /* JADX INFO: renamed from: f7.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
