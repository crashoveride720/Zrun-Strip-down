package com.bumptech.glide.request.target;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import p327f9.InterfaceC13632f;

/* JADX INFO: renamed from: com.bumptech.glide.request.target.f */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8233f<Z> extends AbstractC8238k<ImageView, Z> implements InterfaceC13632f.a {
    private Animatable animatable;

    public AbstractC8233f(ImageView imageView) {
        super(imageView);
    }

    private void maybeUpdateAnimatable(Z z10) {
        if (!(z10 instanceof Animatable)) {
            this.animatable = null;
            return;
        }
        Animatable animatable = (Animatable) z10;
        this.animatable = animatable;
        animatable.start();
    }

    private void setResourceInternal(Z z10) {
        setResource(z10);
        maybeUpdateAnimatable(z10);
    }

    @Override // p327f9.InterfaceC13632f.a
    public Drawable getCurrentDrawable() {
        return ((ImageView) this.view).getDrawable();
    }

    @Override // com.bumptech.glide.request.target.AbstractC8238k, com.bumptech.glide.request.target.AbstractC8228a, com.bumptech.glide.request.target.Target
    public void onLoadCleared(Drawable drawable) {
        super.onLoadCleared(drawable);
        Animatable animatable = this.animatable;
        if (animatable != null) {
            animatable.stop();
        }
        setResourceInternal(null);
        setDrawable(drawable);
    }

    @Override // com.bumptech.glide.request.target.AbstractC8228a, com.bumptech.glide.request.target.Target
    public void onLoadFailed(Drawable drawable) {
        super.onLoadFailed(drawable);
        setResourceInternal(null);
        setDrawable(drawable);
    }

    @Override // com.bumptech.glide.request.target.AbstractC8238k, com.bumptech.glide.request.target.AbstractC8228a, com.bumptech.glide.request.target.Target
    public void onLoadStarted(Drawable drawable) {
        super.onLoadStarted(drawable);
        setResourceInternal(null);
        setDrawable(drawable);
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onResourceReady(Z z10, InterfaceC13632f<? super Z> interfaceC13632f) {
        if (interfaceC13632f == null || !interfaceC13632f.mo72700a(z10, this)) {
            setResourceInternal(z10);
        } else {
            maybeUpdateAnimatable(z10);
        }
    }

    @Override // com.bumptech.glide.request.target.AbstractC8228a, p031b9.InterfaceC1562l
    public void onStart() {
        Animatable animatable = this.animatable;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // com.bumptech.glide.request.target.AbstractC8228a, p031b9.InterfaceC1562l
    public void onStop() {
        Animatable animatable = this.animatable;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // p327f9.InterfaceC13632f.a
    public void setDrawable(Drawable drawable) {
        ((ImageView) this.view).setImageDrawable(drawable);
    }

    public abstract void setResource(Z z10);

    @Deprecated
    public AbstractC8233f(ImageView imageView, boolean z10) {
        super(imageView, z10);
    }
}
