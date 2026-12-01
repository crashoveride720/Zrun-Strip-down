package p375hj;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: hj.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC14377a extends Drawable {

    /* JADX INFO: renamed from: a */
    public Paint f79075a;

    public AbstractC14377a() {
        Paint paint = new Paint();
        this.f79075a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f79075a.setAntiAlias(true);
        this.f79075a.setColor(-5592406);
    }

    /* JADX INFO: renamed from: a */
    public void m75155a(int i10) {
        this.f79075a.setColor(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f79075a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f79075a.setColorFilter(colorFilter);
    }
}
