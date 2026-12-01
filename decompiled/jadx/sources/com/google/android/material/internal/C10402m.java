package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.C0758b2;
import androidx.core.view.C0762c1;
import androidx.core.view.InterfaceC0795k0;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;

/* JADX INFO: renamed from: com.google.android.material.internal.m */
/* JADX INFO: loaded from: classes4.dex */
public class C10402m extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public Drawable f63184a;

    /* JADX INFO: renamed from: b */
    public Rect f63185b;

    /* JADX INFO: renamed from: c */
    public Rect f63186c;

    /* JADX INFO: renamed from: d */
    public boolean f63187d;

    /* JADX INFO: renamed from: e */
    public boolean f63188e;

    /* JADX INFO: renamed from: f */
    public boolean f63189f;

    /* JADX INFO: renamed from: g */
    public boolean f63190g;

    /* JADX INFO: renamed from: com.google.android.material.internal.m$a */
    public class a implements InterfaceC0795k0 {
        public a() {
        }

        @Override // androidx.core.view.InterfaceC0795k0
        public C0758b2 onApplyWindowInsets(View view, C0758b2 c0758b2) {
            C10402m c10402m = C10402m.this;
            if (c10402m.f63185b == null) {
                c10402m.f63185b = new Rect();
            }
            C10402m.this.f63185b.set(c0758b2.m3870j(), c0758b2.m3872l(), c0758b2.m3871k(), c0758b2.m3869i());
            C10402m.this.mo60734e(c0758b2);
            C10402m.this.setWillNotDraw(!c0758b2.m3873m() || C10402m.this.f63184a == null);
            C0762c1.m4001f0(C10402m.this);
            return c0758b2.m3863c();
        }
    }

    public C10402m(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f63186c = new Rect();
        this.f63187d = true;
        this.f63188e = true;
        this.f63189f = true;
        this.f63190g = true;
        TypedArray typedArrayM60772i = C10409t.m60772i(context, attributeSet, R$styleable.ScrimInsetsFrameLayout, i10, R$style.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        this.f63184a = typedArrayM60772i.getDrawable(R$styleable.ScrimInsetsFrameLayout_insetForeground);
        typedArrayM60772i.recycle();
        setWillNotDraw(true);
        C0762c1.m3955B0(this, new a());
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f63185b == null || this.f63184a == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.f63187d) {
            this.f63186c.set(0, 0, width, this.f63185b.top);
            this.f63184a.setBounds(this.f63186c);
            this.f63184a.draw(canvas);
        }
        if (this.f63188e) {
            this.f63186c.set(0, height - this.f63185b.bottom, width, height);
            this.f63184a.setBounds(this.f63186c);
            this.f63184a.draw(canvas);
        }
        if (this.f63189f) {
            Rect rect = this.f63186c;
            Rect rect2 = this.f63185b;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.f63184a.setBounds(this.f63186c);
            this.f63184a.draw(canvas);
        }
        if (this.f63190g) {
            Rect rect3 = this.f63186c;
            Rect rect4 = this.f63185b;
            rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
            this.f63184a.setBounds(this.f63186c);
            this.f63184a.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: e */
    public void mo60734e(C0758b2 c0758b2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f63184a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f63184a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z10) {
        this.f63188e = z10;
    }

    public void setDrawLeftInsetForeground(boolean z10) {
        this.f63189f = z10;
    }

    public void setDrawRightInsetForeground(boolean z10) {
        this.f63190g = z10;
    }

    public void setDrawTopInsetForeground(boolean z10) {
        this.f63187d = z10;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.f63184a = drawable;
    }
}
