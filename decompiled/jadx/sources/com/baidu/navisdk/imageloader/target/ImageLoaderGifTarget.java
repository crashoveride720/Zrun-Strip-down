package com.baidu.navisdk.imageloader.target;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.vectordrawable.graphics.drawable.AbstractC1238b;
import com.bumptech.glide.request.target.AbstractC8231d;
import p327f9.InterfaceC13632f;
import p777z8.C21105c;

/* JADX INFO: loaded from: classes2.dex */
public class ImageLoaderGifTarget extends AbstractC8231d {
    public static final int LOOP_FOREVER = -1;
    public static final int LOOP_INTRINSIC = 0;
    AbstractC1238b animationCallback;
    private C21105c gifDrawable;
    private int maxLoopCount;
    private View view;

    public ImageLoaderGifTarget(View view, int i10) {
        super(view);
        this.animationCallback = new AbstractC1238b() { // from class: com.baidu.navisdk.imageloader.target.ImageLoaderGifTarget.1
            @Override // androidx.vectordrawable.graphics.drawable.AbstractC1238b
            public void onAnimationEnd(Drawable drawable) {
                super.onAnimationEnd(drawable);
                ImageLoaderGifTarget.this.onAnimationCallback();
            }
        };
        this.view = view;
        this.maxLoopCount = i10;
    }

    public void onAnimationCallback() {
    }

    public void onImageLoaderLoadFailed(Drawable drawable) {
    }

    public void onImageLoaderResourceReady(Object obj) {
    }

    public void onImageLoaderStart() {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onLoadFailed(Drawable drawable) {
        onImageLoaderLoadFailed(drawable);
    }

    @Override // com.bumptech.glide.request.target.AbstractC8231d
    public void onResourceCleared(Drawable drawable) {
        C21105c c21105c = this.gifDrawable;
        if (c21105c != null) {
            c21105c.m98601r(this.animationCallback);
        }
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onResourceReady(Object obj, InterfaceC13632f interfaceC13632f) {
        if (obj instanceof C21105c) {
            int i10 = this.maxLoopCount;
            if (i10 > 0 || i10 == -1 || i10 == 0) {
                C21105c c21105c = (C21105c) obj;
                this.gifDrawable = c21105c;
                c21105c.m98598o(i10);
                this.gifDrawable.m98595l(this.animationCallback);
                View view = this.view;
                boolean z10 = view instanceof ImageView;
                C21105c c21105c2 = this.gifDrawable;
                if (z10) {
                    ((ImageView) view).setImageDrawable(c21105c2);
                } else {
                    view.setBackground(c21105c2);
                }
                if (!this.gifDrawable.isRunning()) {
                    this.gifDrawable.start();
                }
                onImageLoaderResourceReady(this.gifDrawable);
            }
        }
    }

    @Override // com.bumptech.glide.request.target.AbstractC8231d, p031b9.InterfaceC1562l
    public void onStart() {
        super.onStart();
        onImageLoaderStart();
    }

    public ImageLoaderGifTarget(View view) {
        this(view, 0);
    }
}
