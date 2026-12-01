package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yalantis.ucrop.R$id;
import com.yalantis.ucrop.R$layout;
import com.yalantis.ucrop.R$styleable;
import p310ek.InterfaceC13394c;
import p310ek.InterfaceC13395d;

/* JADX INFO: loaded from: classes5.dex */
public class UCropView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public GestureCropImageView f69341a;

    /* JADX INFO: renamed from: b */
    public final OverlayView f69342b;

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.UCropView$a */
    public class C12168a implements InterfaceC13394c {
        public C12168a() {
        }

        @Override // p310ek.InterfaceC13394c
        /* JADX INFO: renamed from: a */
        public void mo66729a(float f10) {
            UCropView.this.f69342b.setTargetAspectRatio(f10);
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.UCropView$b */
    public class C12169b implements InterfaceC13395d {
        public C12169b() {
        }

        @Override // p310ek.InterfaceC13395d
        /* JADX INFO: renamed from: a */
        public void mo66730a(float f10, float f11) {
            UCropView.this.f69341a.m66723k(f10, f11);
        }

        @Override // p310ek.InterfaceC13395d
        /* JADX INFO: renamed from: b */
        public void mo66731b(RectF rectF) {
            UCropView.this.f69341a.setCropRect(rectF);
        }
    }

    public UCropView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(R$layout.ucrop_view, (ViewGroup) this, true);
        this.f69341a = (GestureCropImageView) findViewById(R$id.image_view_crop);
        OverlayView overlayView = (OverlayView) findViewById(R$id.view_overlay);
        this.f69342b = overlayView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ucrop_UCropView);
        overlayView.m66711k(typedArrayObtainStyledAttributes);
        this.f69341a.m66745w(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        m66728c();
    }

    /* JADX INFO: renamed from: c */
    public final void m66728c() {
        this.f69341a.setCropBoundsChangeListener(new C12168a());
        this.f69342b.setOverlayViewChangeListener(new C12169b());
    }

    public GestureCropImageView getCropImageView() {
        return this.f69341a;
    }

    public OverlayView getOverlayView() {
        return this.f69342b;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public UCropView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
