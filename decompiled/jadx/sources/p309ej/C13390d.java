package p309ej;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.Scroller;

/* JADX INFO: renamed from: ej.d */
/* JADX INFO: loaded from: classes2.dex */
public class C13390d extends Scroller {

    /* JADX INFO: renamed from: b */
    public static final Interpolator f75295b = new Interpolator() { // from class: ej.c
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            return C13390d.m71917a(f10);
        }
    };

    /* JADX INFO: renamed from: a */
    public boolean f75296a;

    public C13390d(Context context) {
        this(context, f75295b);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ float m71917a(float f10) {
        float f11 = f10 - 1.0f;
        return (f11 * f11 * f11 * f11 * f11) + 1.0f;
    }

    /* JADX INFO: renamed from: b */
    public void m71918b(boolean z10) {
        this.f75296a = z10;
    }

    @Override // android.widget.Scroller
    public void startScroll(int i10, int i11, int i12, int i13, int i14) {
        if (this.f75296a) {
            super.startScroll(i10, i11, i12, i13, 0);
        } else {
            super.startScroll(i10, i11, i12, i13, i14);
        }
    }

    public C13390d(Context context, Interpolator interpolator) {
        super(context, interpolator);
    }
}
