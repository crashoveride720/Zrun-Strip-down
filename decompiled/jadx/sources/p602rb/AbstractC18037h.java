package p602rb;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import gb.C13929a;
import sb.AbstractC18453i;
import sb.C18454j;

/* JADX INFO: renamed from: rb.h */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC18037h extends AbstractC18038i {
    public AbstractC18037h(C13929a c13929a, C18454j c18454j) {
        super(c13929a, c18454j);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m87941k() {
        return AbstractC18453i.m89534s() >= 18;
    }

    /* JADX INFO: renamed from: l */
    public void m87942l(Canvas canvas, Path path, int i10, int i11) {
        int i12 = (i10 & 16777215) | (i11 << 24);
        if (m87941k()) {
            int iSave = canvas.save();
            canvas.clipPath(path);
            canvas.drawColor(i12);
            canvas.restoreToCount(iSave);
            return;
        }
        Paint.Style style = this.f92636c.getStyle();
        int color = this.f92636c.getColor();
        this.f92636c.setStyle(Paint.Style.FILL);
        this.f92636c.setColor(i12);
        canvas.drawPath(path, this.f92636c);
        this.f92636c.setColor(color);
        this.f92636c.setStyle(style);
    }

    /* JADX INFO: renamed from: m */
    public void m87943m(Canvas canvas, Path path, Drawable drawable) {
        if (!m87941k()) {
            throw new RuntimeException("Fill-drawables not (yet) supported below API level 18, this code was run on API level " + AbstractC18453i.m89534s() + ".");
        }
        int iSave = canvas.save();
        canvas.clipPath(path);
        drawable.setBounds((int) this.f92689a.m89567h(), (int) this.f92689a.m89569j(), (int) this.f92689a.m89568i(), (int) this.f92689a.m89565f());
        drawable.draw(canvas);
        canvas.restoreToCount(iSave);
    }
}
