package p557pb;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.github.mikephil.charting.charts.Chart;
import p479mb.C15943c;

/* JADX INFO: renamed from: pb.b */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractViewOnTouchListenerC17445b<T extends Chart<?>> extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public a f89014a = a.NONE;

    /* JADX INFO: renamed from: b */
    public int f89015b = 0;

    /* JADX INFO: renamed from: c */
    public C15943c f89016c;

    /* JADX INFO: renamed from: d */
    public GestureDetector f89017d;

    /* JADX INFO: renamed from: e */
    public T f89018e;

    /* JADX INFO: renamed from: pb.b$a */
    public enum a {
        NONE,
        DRAG,
        X_ZOOM,
        Y_ZOOM,
        PINCH_ZOOM,
        ROTATE,
        SINGLE_TAP,
        DOUBLE_TAP,
        LONG_PRESS,
        FLING
    }

    public AbstractViewOnTouchListenerC17445b(T t10) {
        this.f89018e = t10;
        this.f89017d = new GestureDetector(t10.getContext(), this);
    }

    /* JADX INFO: renamed from: a */
    public static float m85321a(float f10, float f11, float f12, float f13) {
        float f14 = f10 - f11;
        float f15 = f12 - f13;
        return (float) Math.sqrt((f14 * f14) + (f15 * f15));
    }

    /* JADX INFO: renamed from: b */
    public void m85322b(MotionEvent motionEvent) {
        this.f89018e.getOnChartGestureListener();
    }

    /* JADX INFO: renamed from: c */
    public void m85323c(C15943c c15943c, MotionEvent motionEvent) {
        if (c15943c == null || c15943c.m81448a(this.f89016c)) {
            this.f89018e.m45036l(null, true);
            this.f89016c = null;
        } else {
            this.f89018e.m45036l(c15943c, true);
            this.f89016c = c15943c;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m85324d(C15943c c15943c) {
        this.f89016c = c15943c;
    }

    /* JADX INFO: renamed from: e */
    public void m85325e(MotionEvent motionEvent) {
        this.f89018e.getOnChartGestureListener();
    }
}
