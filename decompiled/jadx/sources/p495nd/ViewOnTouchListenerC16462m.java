package p495nd;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: nd.m */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewOnTouchListenerC16462m extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, C16453d.a {

    /* JADX INFO: renamed from: c */
    public final a f85937c;

    /* JADX INFO: renamed from: d */
    public final float f85938d;

    /* JADX INFO: renamed from: e */
    public final GestureDetector f85939e;

    /* JADX INFO: renamed from: a */
    public final PointF f85935a = new PointF();

    /* JADX INFO: renamed from: b */
    public final PointF f85936b = new PointF();

    /* JADX INFO: renamed from: f */
    public volatile float f85940f = 3.1415927f;

    /* JADX INFO: renamed from: nd.m$a */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo82759b(PointF pointF);

        default boolean onSingleTapUp(MotionEvent motionEvent) {
            return false;
        }
    }

    public ViewOnTouchListenerC16462m(Context context, a aVar, float f10) {
        this.f85937c = aVar;
        this.f85938d = f10;
        this.f85939e = new GestureDetector(context, this);
    }

    @Override // p495nd.C16453d.a
    /* JADX INFO: renamed from: a */
    public void mo82725a(float[] fArr, float f10) {
        this.f85940f = -f10;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f85935a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float x10 = (motionEvent2.getX() - this.f85935a.x) / this.f85938d;
        float y10 = motionEvent2.getY();
        PointF pointF = this.f85935a;
        float f12 = (y10 - pointF.y) / this.f85938d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d10 = this.f85940f;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        PointF pointF2 = this.f85936b;
        pointF2.x -= (fCos * x10) - (fSin * f12);
        float f13 = pointF2.y + (fSin * x10) + (fCos * f12);
        pointF2.y = f13;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f13));
        this.f85937c.mo82759b(this.f85936b);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f85937c.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f85939e.onTouchEvent(motionEvent);
    }
}
