package p398ik;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: ik.d */
/* JADX INFO: loaded from: classes5.dex */
public class C14637d extends Drawable {

    /* JADX INFO: renamed from: b */
    public Bitmap f80110b;

    /* JADX INFO: renamed from: d */
    public int f80112d;

    /* JADX INFO: renamed from: e */
    public int f80113e;

    /* JADX INFO: renamed from: a */
    public final Paint f80109a = new Paint(2);

    /* JADX INFO: renamed from: c */
    public int f80111c = 255;

    public C14637d(Bitmap bitmap) {
        m76194b(bitmap);
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m76193a() {
        return this.f80110b;
    }

    /* JADX INFO: renamed from: b */
    public void m76194b(Bitmap bitmap) {
        this.f80110b = bitmap;
        if (bitmap != null) {
            this.f80112d = bitmap.getWidth();
            this.f80113e = this.f80110b.getHeight();
        } else {
            this.f80113e = 0;
            this.f80112d = 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f80110b;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.drawBitmap(this.f80110b, (Rect) null, getBounds(), this.f80109a);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f80111c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f80113e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f80112d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f80113e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f80112d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f80111c = i10;
        this.f80109a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f80109a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f80109a.setFilterBitmap(z10);
    }
}
