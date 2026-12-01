package p470m1;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: m1.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC15848c extends Drawable {

    /* JADX INFO: renamed from: a */
    public final Bitmap f84114a;

    /* JADX INFO: renamed from: b */
    public int f84115b;

    /* JADX INFO: renamed from: e */
    public final BitmapShader f84118e;

    /* JADX INFO: renamed from: g */
    public float f84120g;

    /* JADX INFO: renamed from: k */
    public boolean f84124k;

    /* JADX INFO: renamed from: l */
    public int f84125l;

    /* JADX INFO: renamed from: m */
    public int f84126m;

    /* JADX INFO: renamed from: c */
    public int f84116c = 119;

    /* JADX INFO: renamed from: d */
    public final Paint f84117d = new Paint(3);

    /* JADX INFO: renamed from: f */
    public final Matrix f84119f = new Matrix();

    /* JADX INFO: renamed from: h */
    public final Rect f84121h = new Rect();

    /* JADX INFO: renamed from: i */
    public final RectF f84122i = new RectF();

    /* JADX INFO: renamed from: j */
    public boolean f84123j = true;

    public AbstractC15848c(Resources resources, Bitmap bitmap) {
        this.f84115b = 160;
        if (resources != null) {
            this.f84115b = resources.getDisplayMetrics().densityDpi;
        }
        this.f84114a = bitmap;
        if (bitmap != null) {
            m81076a();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f84118e = new BitmapShader(bitmap, tileMode, tileMode);
        } else {
            this.f84126m = -1;
            this.f84125l = -1;
            this.f84118e = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m81075d(float f10) {
        return f10 > 0.05f;
    }

    /* JADX INFO: renamed from: a */
    public final void m81076a() {
        this.f84125l = this.f84114a.getScaledWidth(this.f84115b);
        this.f84126m = this.f84114a.getScaledHeight(this.f84115b);
    }

    /* JADX INFO: renamed from: b */
    public float m81077b() {
        return this.f84120g;
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo81074c(int i10, int i11, int i12, Rect rect, Rect rect2);

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f84114a;
        if (bitmap == null) {
            return;
        }
        m81080g();
        if (this.f84117d.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f84121h, this.f84117d);
            return;
        }
        RectF rectF = this.f84122i;
        float f10 = this.f84120g;
        canvas.drawRoundRect(rectF, f10, f10, this.f84117d);
    }

    /* JADX INFO: renamed from: e */
    public void m81078e(float f10) {
        if (this.f84120g == f10) {
            return;
        }
        this.f84124k = false;
        boolean zM81075d = m81075d(f10);
        Paint paint = this.f84117d;
        if (zM81075d) {
            paint.setShader(this.f84118e);
        } else {
            paint.setShader(null);
        }
        this.f84120g = f10;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: f */
    public final void m81079f() {
        this.f84120g = Math.min(this.f84126m, this.f84125l) / 2;
    }

    /* JADX INFO: renamed from: g */
    public void m81080g() {
        AbstractC15848c abstractC15848c;
        if (this.f84123j) {
            if (this.f84124k) {
                int iMin = Math.min(this.f84125l, this.f84126m);
                abstractC15848c = this;
                abstractC15848c.mo81074c(this.f84116c, iMin, iMin, getBounds(), this.f84121h);
                int iMin2 = Math.min(abstractC15848c.f84121h.width(), abstractC15848c.f84121h.height());
                abstractC15848c.f84121h.inset(Math.max(0, (abstractC15848c.f84121h.width() - iMin2) / 2), Math.max(0, (abstractC15848c.f84121h.height() - iMin2) / 2));
                abstractC15848c.f84120g = iMin2 * 0.5f;
            } else {
                abstractC15848c = this;
                abstractC15848c.mo81074c(abstractC15848c.f84116c, abstractC15848c.f84125l, abstractC15848c.f84126m, getBounds(), abstractC15848c.f84121h);
            }
            abstractC15848c.f84122i.set(abstractC15848c.f84121h);
            if (abstractC15848c.f84118e != null) {
                Matrix matrix = abstractC15848c.f84119f;
                RectF rectF = abstractC15848c.f84122i;
                matrix.setTranslate(rectF.left, rectF.top);
                abstractC15848c.f84119f.preScale(abstractC15848c.f84122i.width() / abstractC15848c.f84114a.getWidth(), abstractC15848c.f84122i.height() / abstractC15848c.f84114a.getHeight());
                abstractC15848c.f84118e.setLocalMatrix(abstractC15848c.f84119f);
                abstractC15848c.f84117d.setShader(abstractC15848c.f84118e);
            }
            abstractC15848c.f84123j = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f84117d.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f84117d.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f84126m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f84125l;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.f84116c != 119 || this.f84124k || (bitmap = this.f84114a) == null || bitmap.hasAlpha() || this.f84117d.getAlpha() < 255 || m81075d(this.f84120g)) ? -3 : -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.f84124k) {
            m81079f();
        }
        this.f84123j = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.f84117d.getAlpha()) {
            this.f84117d.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f84117d.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.f84117d.setDither(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f84117d.setFilterBitmap(z10);
        invalidateSelf();
    }
}
