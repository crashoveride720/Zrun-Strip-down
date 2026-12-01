package com.luck.picture.lib.photoview;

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
import p014aj.InterfaceC0239d;
import p014aj.InterfaceC0240e;
import p014aj.InterfaceC0241f;
import p014aj.InterfaceC0242g;
import p014aj.InterfaceC0243h;
import p014aj.InterfaceC0244i;
import p014aj.InterfaceC0245j;
import p014aj.ViewOnTouchListenerC0246k;

/* JADX INFO: loaded from: classes2.dex */
public class PhotoView extends AppCompatImageView {

    /* JADX INFO: renamed from: c */
    public ViewOnTouchListenerC0246k f66057c;

    /* JADX INFO: renamed from: d */
    public ImageView.ScaleType f66058d;

    public PhotoView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m63517d();
    }

    /* JADX INFO: renamed from: d */
    private void m63517d() {
        this.f66057c = new ViewOnTouchListenerC0246k(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f66058d;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f66058d = null;
        }
    }

    public ViewOnTouchListenerC0246k getAttacher() {
        return this.f66057c;
    }

    public void getDisplayMatrix(Matrix matrix) {
        this.f66057c.m1192B(matrix);
    }

    public RectF getDisplayRect() {
        return this.f66057c.m1193C();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f66057c.m1196F();
    }

    public float getMaximumScale() {
        return this.f66057c.m1199I();
    }

    public float getMediumScale() {
        return this.f66057c.m1200J();
    }

    public float getMinimumScale() {
        return this.f66057c.m1201K();
    }

    public float getScale() {
        return this.f66057c.m1202M();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f66057c.m1203N();
    }

    public void getSuppMatrix(Matrix matrix) {
        this.f66057c.m1204O(matrix);
    }

    public void setAllowParentInterceptOnEdge(boolean z10) {
        this.f66057c.m1207R(z10);
    }

    public boolean setDisplayMatrix(Matrix matrix) {
        return this.f66057c.m1208S(matrix);
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i10, int i11, int i12, int i13) {
        boolean frame = super.setFrame(i10, i11, i12, i13);
        if (frame) {
            this.f66057c.m1231p0();
        }
        return frame;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        ViewOnTouchListenerC0246k viewOnTouchListenerC0246k = this.f66057c;
        if (viewOnTouchListenerC0246k != null) {
            viewOnTouchListenerC0246k.m1231p0();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        super.setImageResource(i10);
        ViewOnTouchListenerC0246k viewOnTouchListenerC0246k = this.f66057c;
        if (viewOnTouchListenerC0246k != null) {
            viewOnTouchListenerC0246k.m1231p0();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        ViewOnTouchListenerC0246k viewOnTouchListenerC0246k = this.f66057c;
        if (viewOnTouchListenerC0246k != null) {
            viewOnTouchListenerC0246k.m1231p0();
        }
    }

    public void setMaximumScale(float f10) {
        this.f66057c.m1210U(f10);
    }

    public void setMediumScale(float f10) {
        this.f66057c.m1211V(f10);
    }

    public void setMinimumScale(float f10) {
        this.f66057c.m1212W(f10);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f66057c.m1213X(onClickListener);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f66057c.m1214Y(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f66057c.m1215Z(onLongClickListener);
    }

    public void setOnMatrixChangeListener(InterfaceC0239d interfaceC0239d) {
        this.f66057c.m1216a0(interfaceC0239d);
    }

    public void setOnOutsidePhotoTapListener(InterfaceC0240e interfaceC0240e) {
        this.f66057c.m1217b0(interfaceC0240e);
    }

    public void setOnPhotoTapListener(InterfaceC0241f interfaceC0241f) {
        this.f66057c.m1218c0(interfaceC0241f);
    }

    public void setOnScaleChangeListener(InterfaceC0242g interfaceC0242g) {
        this.f66057c.m1219d0(interfaceC0242g);
    }

    public void setOnSingleFlingListener(InterfaceC0243h interfaceC0243h) {
        this.f66057c.m1220e0(interfaceC0243h);
    }

    public void setOnViewDragListener(InterfaceC0244i interfaceC0244i) {
        this.f66057c.m1221f0(interfaceC0244i);
    }

    public void setOnViewTapListener(InterfaceC0245j interfaceC0245j) {
        this.f66057c.m1222g0(interfaceC0245j);
    }

    public void setRotationBy(float f10) {
        this.f66057c.m1223h0(f10);
    }

    public void setRotationTo(float f10) {
        this.f66057c.m1224i0(f10);
    }

    public void setScale(float f10) {
        this.f66057c.m1225j0(f10);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        ViewOnTouchListenerC0246k viewOnTouchListenerC0246k = this.f66057c;
        if (viewOnTouchListenerC0246k == null) {
            this.f66058d = scaleType;
        } else {
            viewOnTouchListenerC0246k.m1228m0(scaleType);
        }
    }

    public boolean setSuppMatrix(Matrix matrix) {
        return this.f66057c.m1208S(matrix);
    }

    public void setZoomTransitionDuration(int i10) {
        this.f66057c.m1229n0(i10);
    }

    public void setZoomable(boolean z10) {
        this.f66057c.m1230o0(z10);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context) {
        this(context, null);
    }
}
