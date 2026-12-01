package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: androidx.appcompat.widget.v0 */
/* JADX INFO: loaded from: classes.dex */
public class C0644v0 extends C0628n0 {

    /* JADX INFO: renamed from: b */
    public final WeakReference<Context> f2751b;

    public C0644v0(Context context, Resources resources) {
        super(resources);
        this.f2751b = new WeakReference<>(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i10) throws Resources.NotFoundException {
        Drawable drawableM2694a = m2694a(i10);
        Context context = this.f2751b.get();
        if (drawableM2694a != null && context != null) {
            C0626m0.m2669g().m2689w(context, i10, drawableM2694a);
        }
        return drawableM2694a;
    }
}
