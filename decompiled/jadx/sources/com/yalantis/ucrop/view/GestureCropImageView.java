package com.yalantis.ucrop.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import p398ik.C14642i;

/* JADX INFO: loaded from: classes5.dex */
public class GestureCropImageView extends C12170a {

    /* JADX INFO: renamed from: D */
    public ScaleGestureDetector f69276D;

    /* JADX INFO: renamed from: E */
    public C14642i f69277E;

    /* JADX INFO: renamed from: F */
    public GestureDetector f69278F;

    /* JADX INFO: renamed from: G */
    public float f69279G;

    /* JADX INFO: renamed from: H */
    public float f69280H;

    /* JADX INFO: renamed from: I */
    public boolean f69281I;

    /* JADX INFO: renamed from: J */
    public boolean f69282J;

    /* JADX INFO: renamed from: K */
    public int f69283K;

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.GestureCropImageView$a */
    public class C12161a extends GestureDetector.SimpleOnGestureListener {
        public C12161a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            GestureCropImageView gestureCropImageView = GestureCropImageView.this;
            gestureCropImageView.m66748z(gestureCropImageView.getDoubleTapTargetScale(), motionEvent.getX(), motionEvent.getY(), 200L);
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            GestureCropImageView.this.m66723k(-f10, -f11);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.GestureCropImageView$b */
    public class C12162b extends C14642i.b {
        public C12162b() {
        }

        @Override // p398ik.C14642i.a
        /* JADX INFO: renamed from: a */
        public boolean mo66700a(C14642i c14642i) {
            GestureCropImageView.this.m66721i(c14642i.m76236c(), GestureCropImageView.this.f69279G, GestureCropImageView.this.f69280H);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.GestureCropImageView$c */
    public class C12163c extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public C12163c() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            GestureCropImageView.this.mo66722j(scaleGestureDetector.getScaleFactor(), GestureCropImageView.this.f69279G, GestureCropImageView.this.f69280H);
            return true;
        }
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f69281I = true;
        this.f69282J = true;
        this.f69283K = 5;
    }

    /* JADX INFO: renamed from: G */
    public final void m66698G() {
        this.f69278F = new GestureDetector(getContext(), new C12161a(), null, true);
        this.f69276D = new ScaleGestureDetector(getContext(), new C12163c());
        this.f69277E = new C14642i(new C12162b());
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    /* JADX INFO: renamed from: g */
    public void mo66699g() {
        super.mo66699g();
        m66698G();
    }

    public int getDoubleTapScaleSteps() {
        return this.f69283K;
    }

    public float getDoubleTapTargetScale() {
        return getCurrentScale() * ((float) Math.pow(getMaxScale() / getMinScale(), 1.0f / this.f69283K));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & 255) == 0) {
            m66740r();
        }
        if (motionEvent.getPointerCount() > 1) {
            this.f69279G = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
            this.f69280H = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
        }
        this.f69278F.onTouchEvent(motionEvent);
        if (this.f69282J) {
            this.f69276D.onTouchEvent(motionEvent);
        }
        if (this.f69281I) {
            this.f69277E.m76237d(motionEvent);
        }
        if ((motionEvent.getAction() & 255) == 1) {
            m66746x();
        }
        return true;
    }

    public void setDoubleTapScaleSteps(int i10) {
        this.f69283K = i10;
    }

    public void setRotateEnabled(boolean z10) {
        this.f69281I = z10;
    }

    public void setScaleEnabled(boolean z10) {
        this.f69282J = z10;
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
