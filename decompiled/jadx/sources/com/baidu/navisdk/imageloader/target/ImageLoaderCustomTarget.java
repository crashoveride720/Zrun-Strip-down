package com.baidu.navisdk.imageloader.target;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.target.AbstractC8230c;
import p327f9.InterfaceC13632f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ImageLoaderCustomTarget<Z> extends AbstractC8230c<Z> {
    public ImageLoaderCustomTarget() {
    }

    public void onImageLoaderLoadFailed(Drawable drawable) {
    }

    public abstract void onImageLoaderResourceReady(Z z10);

    public void onImageLoaderStart() {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onLoadCleared(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.AbstractC8230c, com.bumptech.glide.request.target.Target
    public void onLoadFailed(Drawable drawable) {
        super.onLoadFailed(drawable);
        onImageLoaderLoadFailed(drawable);
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onResourceReady(Z z10, InterfaceC13632f<? super Z> interfaceC13632f) {
        onImageLoaderResourceReady(z10);
    }

    @Override // com.bumptech.glide.request.target.AbstractC8230c, p031b9.InterfaceC1562l
    public void onStart() {
        super.onStart();
        onImageLoaderStart();
    }

    public ImageLoaderCustomTarget(int i10, int i11) {
        super(i10, i11);
    }
}
