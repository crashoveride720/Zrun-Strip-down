package com.baidu.navisdk.imageloader.target;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.request.target.C8232e;
import p327f9.InterfaceC13632f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ImageLoaderDrawableTarget extends C8232e {
    public ImageLoaderDrawableTarget(ImageView imageView) {
        super(imageView);
    }

    public void onImageLoaderLoadFailed(Drawable drawable) {
    }

    public abstract void onImageLoaderResourceReady(Drawable drawable);

    public void onImageLoaderStart() {
    }

    @Override // com.bumptech.glide.request.target.AbstractC8233f, com.bumptech.glide.request.target.AbstractC8228a, com.bumptech.glide.request.target.Target
    public void onLoadFailed(Drawable drawable) {
        super.onLoadFailed(drawable);
        onImageLoaderLoadFailed(drawable);
    }

    public void onResourceReady(Drawable drawable, InterfaceC13632f<? super Drawable> interfaceC13632f) {
        super.onResourceReady(drawable, interfaceC13632f);
        onImageLoaderResourceReady(drawable);
    }

    @Override // com.bumptech.glide.request.target.AbstractC8233f, com.bumptech.glide.request.target.AbstractC8228a, p031b9.InterfaceC1562l
    public void onStart() {
        super.onStart();
        onImageLoaderStart();
    }

    @Override // com.bumptech.glide.request.target.AbstractC8233f, com.bumptech.glide.request.target.Target
    public /* bridge */ /* synthetic */ void onResourceReady(Object obj, InterfaceC13632f interfaceC13632f) {
        onResourceReady((Drawable) obj, (InterfaceC13632f<? super Drawable>) interfaceC13632f);
    }
}
