package com.baidu.navisdk.imageloader.target;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.bumptech.glide.request.target.AbstractC8231d;
import p327f9.InterfaceC13632f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ImageLoaderCustomViewTarget<Z> extends AbstractC8231d {
    public ImageLoaderCustomViewTarget(View view) {
        super(view);
    }

    public void onImageLoaderLoadFailed(Drawable drawable) {
    }

    public abstract void onImageLoaderResourceReady(Z z10);

    public void onImageLoaderStart() {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onLoadFailed(Drawable drawable) {
        onImageLoaderLoadFailed(drawable);
    }

    @Override // com.bumptech.glide.request.target.AbstractC8231d
    public void onResourceCleared(Drawable drawable) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.request.target.Target
    public void onResourceReady(Object obj, InterfaceC13632f interfaceC13632f) {
        if (obj != 0) {
            onImageLoaderResourceReady(obj);
        }
    }

    @Override // com.bumptech.glide.request.target.AbstractC8231d, p031b9.InterfaceC1562l
    public void onStart() {
        super.onStart();
        onImageLoaderStart();
    }
}
