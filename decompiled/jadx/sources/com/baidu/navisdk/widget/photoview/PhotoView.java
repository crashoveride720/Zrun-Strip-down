package com.baidu.navisdk.widget.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes3.dex */
public class PhotoView extends AppCompatImageView {

    /* JADX INFO: renamed from: a */
    private ViewOnTouchListenerC7463k f35683a;

    /* JADX INFO: renamed from: b */
    private ImageView.ScaleType f35684b;

    public PhotoView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m39222a();
    }

    /* JADX INFO: renamed from: a */
    private void m39222a() {
        this.f35683a = new ViewOnTouchListenerC7463k(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f35684b;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f35684b = null;
        }
    }

    public ViewOnTouchListenerC7463k getAttacher() {
        return this.f35683a;
    }

    public RectF getDisplayRect() {
        return this.f35683a.m39278a();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f35683a.m39295b();
    }

    public float getMaximumScale() {
        return this.f35683a.m39298c();
    }

    public float getMediumScale() {
        return this.f35683a.m39300d();
    }

    public float getMinimumScale() {
        return this.f35683a.m39302e();
    }

    public float getScale() {
        return this.f35683a.m39304f();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f35683a.m39306g();
    }

    public void setAllowParentInterceptOnEdge(boolean z10) {
        this.f35683a.m39294a(z10);
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i10, int i11, int i12, int i13) {
        boolean frame = super.setFrame(i10, i11, i12, i13);
        if (frame) {
            this.f35683a.m39307h();
        }
        return frame;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        ViewOnTouchListenerC7463k viewOnTouchListenerC7463k = this.f35683a;
        if (viewOnTouchListenerC7463k != null) {
            viewOnTouchListenerC7463k.m39307h();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        super.setImageResource(i10);
        ViewOnTouchListenerC7463k viewOnTouchListenerC7463k = this.f35683a;
        if (viewOnTouchListenerC7463k != null) {
            viewOnTouchListenerC7463k.m39307h();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        ViewOnTouchListenerC7463k viewOnTouchListenerC7463k = this.f35683a;
        if (viewOnTouchListenerC7463k != null) {
            viewOnTouchListenerC7463k.m39307h();
        }
    }

    public void setMaximumScale(float f10) {
        this.f35683a.m39279a(f10);
    }

    public void setMediumScale(float f10) {
        this.f35683a.m39296b(f10);
    }

    public void setMinimumScale(float f10) {
        this.f35683a.m39299c(f10);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f35683a.m39284a(onClickListener);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f35683a.m39283a(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f35683a.m39285a(onLongClickListener);
    }

    public void setOnMatrixChangeListener(InterfaceC7456d interfaceC7456d) {
        this.f35683a.m39287a(interfaceC7456d);
    }

    public void setOnOutsidePhotoTapListener(InterfaceC7457e interfaceC7457e) {
        this.f35683a.m39288a(interfaceC7457e);
    }

    public void setOnPhotoTapListener(InterfaceC7458f interfaceC7458f) {
        this.f35683a.m39289a(interfaceC7458f);
    }

    public void setOnScaleChangeListener(InterfaceC7459g interfaceC7459g) {
        this.f35683a.m39290a(interfaceC7459g);
    }

    public void setOnSingleFlingListener(InterfaceC7460h interfaceC7460h) {
        this.f35683a.m39291a(interfaceC7460h);
    }

    public void setOnViewDragListener(InterfaceC7461i interfaceC7461i) {
        this.f35683a.m39292a(interfaceC7461i);
    }

    public void setOnViewTapListener(InterfaceC7462j interfaceC7462j) {
        this.f35683a.m39293a(interfaceC7462j);
    }

    public void setRotationBy(float f10) {
        this.f35683a.m39301d(f10);
    }

    public void setRotationTo(float f10) {
        this.f35683a.m39303e(f10);
    }

    public void setScale(float f10) {
        this.f35683a.m39305f(f10);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        ViewOnTouchListenerC7463k viewOnTouchListenerC7463k = this.f35683a;
        if (viewOnTouchListenerC7463k == null) {
            this.f35684b = scaleType;
        } else {
            viewOnTouchListenerC7463k.m39286a(scaleType);
        }
    }

    public void setZoomTransitionDuration(int i10) {
        this.f35683a.m39282a(i10);
    }

    public void setZoomable(boolean z10) {
        this.f35683a.m39297b(z10);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context) {
        this(context, null);
    }
}
