package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import androidx.appcompat.R$attr;

/* JADX INFO: renamed from: androidx.appcompat.widget.n */
/* JADX INFO: loaded from: classes.dex */
public class C0627n extends ImageButton {

    /* JADX INFO: renamed from: a */
    public final C0605d f2662a;

    /* JADX INFO: renamed from: b */
    public final C0629o f2663b;

    /* JADX INFO: renamed from: c */
    public boolean f2664c;

    public C0627n(Context context, AttributeSet attributeSet, int i10) {
        super(C0640t0.m2761b(context), attributeSet, i10);
        this.f2664c = false;
        C0636r0.m2754a(this, getContext());
        C0605d c0605d = new C0605d(this);
        this.f2662a = c0605d;
        c0605d.m2525e(attributeSet, i10);
        C0629o c0629o = new C0629o(this);
        this.f2663b = c0629o;
        c0629o.m2701g(attributeSet, i10);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0605d c0605d = this.f2662a;
        if (c0605d != null) {
            c0605d.m2522b();
        }
        C0629o c0629o = this.f2663b;
        if (c0629o != null) {
            c0629o.m2697c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0605d c0605d = this.f2662a;
        if (c0605d != null) {
            return c0605d.m2523c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0605d c0605d = this.f2662a;
        if (c0605d != null) {
            return c0605d.m2524d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C0629o c0629o = this.f2663b;
        if (c0629o != null) {
            return c0629o.m2698d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C0629o c0629o = this.f2663b;
        if (c0629o != null) {
            return c0629o.m2699e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f2663b.m2700f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0605d c0605d = this.f2662a;
        if (c0605d != null) {
            c0605d.m2526f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C0605d c0605d = this.f2662a;
        if (c0605d != null) {
            c0605d.m2527g(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0629o c0629o = this.f2663b;
        if (c0629o != null) {
            c0629o.m2697c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C0629o c0629o = this.f2663b;
        if (c0629o != null && drawable != null && !this.f2664c) {
            c0629o.m2702h(drawable);
        }
        super.setImageDrawable(drawable);
        C0629o c0629o2 = this.f2663b;
        if (c0629o2 != null) {
            c0629o2.m2697c();
            if (this.f2664c) {
                return;
            }
            this.f2663b.m2696b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i10) {
        super.setImageLevel(i10);
        this.f2664c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        this.f2663b.m2703i(i10);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0629o c0629o = this.f2663b;
        if (c0629o != null) {
            c0629o.m2697c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0605d c0605d = this.f2662a;
        if (c0605d != null) {
            c0605d.m2529i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0605d c0605d = this.f2662a;
        if (c0605d != null) {
            c0605d.m2530j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0629o c0629o = this.f2663b;
        if (c0629o != null) {
            c0629o.m2704j(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0629o c0629o = this.f2663b;
        if (c0629o != null) {
            c0629o.m2705k(mode);
        }
    }

    public C0627n(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.imageButtonStyle);
    }
}
