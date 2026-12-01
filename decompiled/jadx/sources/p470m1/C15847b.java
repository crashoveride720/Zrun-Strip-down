package p470m1;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.Gravity;

/* JADX INFO: renamed from: m1.b */
/* JADX INFO: loaded from: classes.dex */
public class C15847b extends AbstractC15848c {
    public C15847b(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
    }

    @Override // p470m1.AbstractC15848c
    /* JADX INFO: renamed from: c */
    public void mo81074c(int i10, int i11, int i12, Rect rect, Rect rect2) {
        Gravity.apply(i10, i11, i12, rect, rect2, 0);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        m81080g();
        outline.setRoundRect(this.f84121h, m81077b());
    }
}
