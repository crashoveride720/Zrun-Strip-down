package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import androidx.appcompat.R$attr;

/* JADX INFO: renamed from: androidx.appcompat.widget.t */
/* JADX INFO: loaded from: classes.dex */
public class C0639t extends RatingBar {

    /* JADX INFO: renamed from: a */
    public final C0635r f2741a;

    public C0639t(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C0636r0.m2754a(this, getContext());
        C0635r c0635r = new C0635r(this);
        this.f2741a = c0635r;
        c0635r.mo2750c(attributeSet, i10);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        Bitmap bitmapM2749b = this.f2741a.m2749b();
        if (bitmapM2749b != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmapM2749b.getWidth() * getNumStars(), i10, 0), getMeasuredHeight());
        }
    }

    public C0639t(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.ratingBarStyle);
    }
}
