package com.google.android.material.carousel;

import ag.AbstractC0222p;
import ag.C0207a;
import ag.C0209c;
import ag.C0218l;
import ag.InterfaceC0210d;
import ag.InterfaceC0221o;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.google.android.material.carousel.MaskableFrameLayout;
import com.zijun.voicelib.llm.LlmConfig;
import p333ff.C13670a;
import p371hf.C14315a;
import p439kf.InterfaceC15339g;
import p439kf.InterfaceC15343k;
import p503o1.C16638a;

/* JADX INFO: loaded from: classes4.dex */
public class MaskableFrameLayout extends FrameLayout implements InterfaceC15339g, InterfaceC0221o {

    /* JADX INFO: renamed from: a */
    public float f62605a;

    /* JADX INFO: renamed from: b */
    public final RectF f62606b;

    /* JADX INFO: renamed from: c */
    public C0218l f62607c;

    /* JADX INFO: renamed from: d */
    public final AbstractC0222p f62608d;

    /* JADX INFO: renamed from: e */
    public Boolean f62609e;

    public MaskableFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f62605a = -1.0f;
        this.f62606b = new RectF();
        this.f62608d = AbstractC0222p.m1129a(this);
        this.f62609e = null;
        setShapeAppearanceModel(C0218l.m1014f(context, attributeSet, i10, 0, 0).m1053m());
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InterfaceC0210d m60039a(InterfaceC0210d interfaceC0210d) {
        return interfaceC0210d instanceof C0207a ? C0209c.m928b((C0207a) interfaceC0210d) : interfaceC0210d;
    }

    /* JADX INFO: renamed from: c */
    public final void m60041c() {
        this.f62608d.m1134f(this, this.f62606b);
    }

    /* JADX INFO: renamed from: d */
    public final void m60042d() {
        if (this.f62605a != -1.0f) {
            float fM72987b = C13670a.m72987b(LlmConfig.TEMPERATURE_MIN, getWidth() / 2.0f, LlmConfig.TEMPERATURE_MIN, 1.0f, this.f62605a);
            setMaskRectF(new RectF(fM72987b, LlmConfig.TEMPERATURE_MIN, getWidth() - fM72987b, getHeight()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.f62608d.m1133e(canvas, new C14315a.a() { // from class: kf.i
            @Override // p371hf.C14315a.a
            /* JADX INFO: renamed from: a */
            public final void mo60874a(Canvas canvas2) {
                super/*android.view.View*/.dispatchDraw(canvas2);
            }
        });
    }

    @Override // android.view.View
    public void getFocusedRect(Rect rect) {
        RectF rectF = this.f62606b;
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    public RectF getMaskRectF() {
        return this.f62606b;
    }

    @Deprecated
    public float getMaskXPercentage() {
        return this.f62605a;
    }

    public C0218l getShapeAppearanceModel() {
        return this.f62607c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Boolean bool = this.f62609e;
        if (bool != null) {
            this.f62608d.m1136h(this, bool.booleanValue());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.f62609e = Boolean.valueOf(this.f62608d.m1131c());
        this.f62608d.m1136h(this, true);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f62605a != -1.0f) {
            m60042d();
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f62606b.isEmpty() && motionEvent.getAction() == 0) {
            if (!this.f62606b.contains(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setForceCompatClipping(boolean z10) {
        this.f62608d.m1136h(this, z10);
    }

    @Override // p439kf.InterfaceC15339g
    public void setMaskRectF(RectF rectF) {
        this.f62606b.set(rectF);
        m60041c();
    }

    @Deprecated
    public void setMaskXPercentage(float f10) {
        float fM83413a = C16638a.m83413a(f10, LlmConfig.TEMPERATURE_MIN, 1.0f);
        if (this.f62605a != fM83413a) {
            this.f62605a = fM83413a;
            m60042d();
        }
    }

    public void setOnMaskChangedListener(InterfaceC15343k interfaceC15343k) {
    }

    @Override // ag.InterfaceC0221o
    public void setShapeAppearanceModel(C0218l c0218l) {
        C0218l c0218lM1033y = c0218l.m1033y(new C0218l.c() { // from class: kf.h
            @Override // ag.C0218l.c
            /* JADX INFO: renamed from: a */
            public final InterfaceC0210d mo1001a(InterfaceC0210d interfaceC0210d) {
                return MaskableFrameLayout.m60039a(interfaceC0210d);
            }
        });
        this.f62607c = c0218lM1033y;
        this.f62608d.m1135g(this, c0218lM1033y);
    }

    public MaskableFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaskableFrameLayout(Context context) {
        this(context, null);
    }
}
