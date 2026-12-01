package com.baidu.navisdk.imageloader.target;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.request.target.C8229b;
import p327f9.InterfaceC13632f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ImageLoaderBitmapTarget extends C8229b {
    public ImageLoaderBitmapTarget(ImageView imageView) {
        super(imageView);
    }

    public void onImageLoaderLoadFailed(Drawable drawable) {
    }

    public abstract void onImageLoaderResourceReady(Bitmap bitmap);

    public void onImageLoaderStart() {
    }

    @Override // com.bumptech.glide.request.target.AbstractC8233f, com.bumptech.glide.request.target.AbstractC8228a, com.bumptech.glide.request.target.Target
    public void onLoadFailed(Drawable drawable) {
        super.onLoadFailed(drawable);
        onImageLoaderLoadFailed(drawable);
    }

    public void onResourceReady(Bitmap bitmap, InterfaceC13632f<? super Bitmap> interfaceC13632f) {
        super.onResourceReady(bitmap, interfaceC13632f);
        onImageLoaderResourceReady(bitmap);
    }

    @Override // com.bumptech.glide.request.target.AbstractC8233f, com.bumptech.glide.request.target.AbstractC8228a, p031b9.InterfaceC1562l
    public void onStart() {
        super.onStart();
        onImageLoaderStart();
    }

    @Override // com.bumptech.glide.request.target.AbstractC8233f, com.bumptech.glide.request.target.Target
    public /* bridge */ /* synthetic */ void onResourceReady(Object obj, InterfaceC13632f interfaceC13632f) {
        onResourceReady((Bitmap) obj, (InterfaceC13632f<? super Bitmap>) interfaceC13632f);
    }
}
