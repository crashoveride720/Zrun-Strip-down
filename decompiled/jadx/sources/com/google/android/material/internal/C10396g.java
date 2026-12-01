package com.google.android.material.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.google.android.material.R$styleable;

/* JADX INFO: renamed from: com.google.android.material.internal.g */
/* JADX INFO: loaded from: classes4.dex */
public class C10396g extends LinearLayoutCompat {

    /* JADX INFO: renamed from: p */
    public Drawable f63135p;

    /* JADX INFO: renamed from: q */
    public final Rect f63136q;

    /* JADX INFO: renamed from: r */
    public final Rect f63137r;

    /* JADX INFO: renamed from: s */
    public int f63138s;

    /* JADX INFO: renamed from: t */
    public boolean f63139t;

    /* JADX INFO: renamed from: u */
    public boolean f63140u;

    public C10396g(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f63136q = new Rect();
        this.f63137r = new Rect();
        this.f63138s = 119;
        this.f63139t = true;
        this.f63140u = false;
        TypedArray typedArrayM60772i = C10409t.m60772i(context, attributeSet, R$styleable.ForegroundLinearLayout, i10, 0, new int[0]);
        this.f63138s = typedArrayM60772i.getInt(R$styleable.ForegroundLinearLayout_android_foregroundGravity, this.f63138s);
        Drawable drawable = typedArrayM60772i.getDrawable(R$styleable.ForegroundLinearLayout_android_foreground);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f63139t = typedArrayM60772i.getBoolean(R$styleable.ForegroundLinearLayout_foregroundInsidePadding, true);
        typedArrayM60772i.recycle();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f63135p;
        if (drawable != null) {
            if (this.f63140u) {
                this.f63140u = false;
                Rect rect = this.f63136q;
                Rect rect2 = this.f63137r;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f63139t) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f63138s, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    @TargetApi(21)
    public void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.f63135p;
        if (drawable != null) {
            drawable.setHotspot(f10, f11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f63135p;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f63135p.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f63135p;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f63138s;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f63135p;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f63140u = z10 | this.f63140u;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f63140u = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f63135p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f63135p);
            }
            this.f63135p = drawable;
            this.f63140u = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f63138s == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i10) {
        if (this.f63138s != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & 112) == 0) {
                i10 |= 48;
            }
            this.f63138s = i10;
            if (i10 == 119 && this.f63135p != null) {
                this.f63135p.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f63135p;
    }

    public C10396g(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
